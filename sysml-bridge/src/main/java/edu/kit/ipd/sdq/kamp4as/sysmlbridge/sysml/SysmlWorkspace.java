package edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.syson.sysml.linker.AdditionalMemberCompletionService;
import org.eclipse.syson.sysml.linker.MapBasedReferenceSetChecker;
import org.eclipse.syson.sysml.linker.QualifiedName;
import org.eclipse.syson.sysml.linker.SysMLLinker;
import org.eclipse.syson.sysml.parser.internal.StructuralModelCompletionService;
import org.omg.sysml.lang.sysml.Definition;
import org.omg.sysml.lang.sysml.Element;
import org.omg.sysml.lang.sysml.Membership;
import org.omg.sysml.lang.sysml.Type;
import org.omg.sysml.lang.sysml.SysMLPackage;
import org.omg.sysml.logic.SysMLLogicStandaloneSetup;
import org.omg.sysml.logic.implicit.specialization.ImplicitSpecializationCacheUtil;
import org.omg.sysml.logic.implicit.specialization.ImplicitSpecializationService;
import org.omg.sysml.logic.implicit.specialization.ImplicitSpecializationServices;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.BridgeException;

/**
 * Parses and links SysML v2 texts against the standard library and the libraries of the bridge.
 *
 * <p>Loading the library takes a few seconds, so one workspace should be reused. It is not thread-safe,
 * and a model is only valid until the next call of {@link #open}.</p>
 */
public final class SysmlWorkspace {

    private static final String CORE = "/sysml-library/core.zip";
    private static final String DOMAIN = "/sysml-library/domain.zip";
    /** The path segment {@code sysml.library} makes the SysML implementation treat the content as library. */
    private static final String LIBRARY_URI = "bridge:/sysml.library/";

    private final ResourceSet resources = new ResourceSetImpl();
    private final List<Resource> opened = new ArrayList<>();
    private final Map<String, String> ownLibraries = new LinkedHashMap<>();
    private Set<String> domainPackages;
    private Set<String> namesInLibraries;

    public SysmlWorkspace() {
        SysMLLogicStandaloneSetup.doSetup();
        SysMLPackage.eINSTANCE.eClass();
        ImplicitSpecializationServices.install(resources, new ImplicitSpecializationService());
        resources.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
        try {
            for (final String name : Library.PACKAGES) {
                try (InputStream in = SysmlWorkspace.class.getResourceAsStream("/libraries/" + name + ".sysml")) {
                    ownLibraries.put(name + ".sysml", new String(in.readAllBytes(), StandardCharsets.UTF_8));
                }
            }
            loadLibrary(CORE);
            domainPackages = packagesIn(DOMAIN);
        } catch (IOException e) {
            throw new IllegalStateException("The bundled SysML library cannot be read", e);
        }
    }

    /**
     * Parses and links a model.
     *
     * @param name      file name for messages
     * @param libraries further SysML texts the model refers to, by file name
     */
    public SysmlFile open(String name, String text, Map<String, String> libraries) throws BridgeException {
        resources.getResources().removeAll(opened);
        opened.clear();
        final List<SysmlFile> files = new ArrayList<>();
        ownLibraries.forEach((n, t) -> files.add(SysmlFile.parse(n, t)));
        libraries.forEach((n, t) -> files.add(SysmlFile.parse(n, t)));
        final SysmlFile model = SysmlFile.parse(name, text);
        files.add(model);

        final List<String> syntaxErrors = files.stream().flatMap(f -> f.syntaxErrors.stream()).toList();
        if (!syntaxErrors.isEmpty()) {
            throw new BridgeException(name + " is not valid SysML v2", syntaxErrors);
        }
        loadDomainLibraryIfNeeded(files);
        link(files);
        return model;
    }

    /**
     * Names that have a meaning inside elements typed by the libraries of the bridge, e.g. {@code start}
     * or {@code path}. There they hide elements of the same name outside.
     */
    public Set<String> namesInLibraries() {
        if (namesInLibraries == null) {
            namesInLibraries = opened.subList(0, ownLibraries.size()).stream()
                    .flatMap(resource -> elements((Element) resource.getContents().get(0)).stream())
                    .filter(Definition.class::isInstance).flatMap(e -> Stream.concat(((Type) e).getOwnedMembership().stream(),
                            ((Type) e).getInheritedMembership().stream()))
                    .map(Membership::getMemberName).filter(Objects::nonNull).collect(Collectors.toSet());
        }
        return namesInLibraries;
    }

    private void loadDomainLibraryIfNeeded(List<SysmlFile> files) {
        if (!domainPackages.isEmpty()
                && files.stream().anyMatch(f -> f.referencedNames().stream().anyMatch(domainPackages::contains))) {
            try {
                loadLibrary(DOMAIN);
            } catch (IOException e) {
                throw new IllegalStateException("The bundled SysML library cannot be read", e);
            }
            domainPackages = Set.of();
        }
    }

    private void link(List<SysmlFile> files) throws BridgeException {
        final Map<EObject, Map<EReference, Set<QualifiedName>>> open = new LinkedHashMap<>();
        final StructuralModelCompletionService structure =
                new StructuralModelCompletionService(new MapBasedReferenceSetChecker(open));
        for (final SysmlFile file : files) {
            final Resource resource = resources.createResource(URI.createURI("bridge:/model/" + opened.size() + ".sysml"));
            resource.getContents().add(file.root);
            opened.add(resource);
            for (final SysmlFile.Reference reference : file.references) {
                final Set<QualifiedName> names = open.computeIfAbsent(reference.context(), k -> new LinkedHashMap<>())
                        .computeIfAbsent(reference.feature(), k -> new LinkedHashSet<>());
                reference.names().forEach(n -> names.add(new QualifiedName(n)));
            }
            elements(file.root).forEach(structure::complete);
        }
        final SysMLLinker linker = new SysMLLinker(resources, open);
        linker.resolveAll();
        files.forEach(f -> elements(f.root).forEach(new AdditionalMemberCompletionService()::complete));

        final List<String> unresolved = new ArrayList<>();
        linker.getNotResolved().forEach((context, features) -> {
            final SysmlFile file = files.stream().filter(f -> f.root == rootOf(context)).findFirst().orElseThrow();
            features.values().forEach(names -> names.forEach(n ->
                    unresolved.add(file.name + ":" + file.lineOf(context) + ": " + n + " is not defined")));
        });
        if (!unresolved.isEmpty()) {
            throw new BridgeException(files.get(files.size() - 1).name + " refers to unknown elements", unresolved);
        }
    }

    private static EObject rootOf(EObject object) {
        EObject root = object;
        while (root.eContainer() != null) {
            root = root.eContainer();
        }
        return root;
    }

    /** An element and everything below it, as a copy that may be changed while iterating. */
    static List<Element> elements(Element root) {
        final List<Element> result = new ArrayList<>();
        result.add(root);
        root.eAllContents().forEachRemaining(o -> {
            if (o instanceof Element element) {
                result.add(element);
            }
        });
        return result;
    }

    private void loadLibrary(String archive) throws IOException {
        final Map<Resource, byte[]> contents = new LinkedHashMap<>();
        for (final Map.Entry<String, byte[]> file : unzip(archive).entrySet()) {
            contents.put(resources.createResource(URI.createURI(LIBRARY_URI + URI.encodeFragment(file.getKey(), false))),
                    file.getValue());
        }
        for (final Map.Entry<Resource, byte[]> content : contents.entrySet()) {
            content.getKey().load(new ByteArrayInputStream(content.getValue()), null);
        }
        contents.keySet().forEach(ImplicitSpecializationCacheUtil::installCaches);
    }

    private static Set<String> packagesIn(String archive) throws IOException {
        return unzip(archive, false).keySet().stream()
                .map(n -> n.substring(n.lastIndexOf('/') + 1, n.lastIndexOf('.'))).collect(Collectors.toSet());
    }

    private static Map<String, byte[]> unzip(String archive) throws IOException {
        return unzip(archive, true);
    }

    private static Map<String, byte[]> unzip(String archive, boolean withContent) throws IOException {
        final Map<String, byte[]> result = new LinkedHashMap<>();
        try (ZipInputStream zip = new ZipInputStream(SysmlWorkspace.class.getResourceAsStream(archive))) {
            for (ZipEntry entry = zip.getNextEntry(); entry != null; entry = zip.getNextEntry()) {
                if (!entry.isDirectory()) {
                    result.put(entry.getName(), withContent ? zip.readAllBytes() : new byte[0]);
                }
            }
        }
        return result;
    }
}
