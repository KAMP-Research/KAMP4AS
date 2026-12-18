package edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.ETypedElement;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.UnresolvedReferenceException;
import org.eclipse.emf.ecore.xmi.impl.EcoreResourceFactoryImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

/**
 * The metamodels of PCM 5.2 and KAMP4AS, loaded dynamically from their {@code .ecore} files. That needs
 * neither an Eclipse nor the plug-ins and still tells whether Palladio and KAMP4AS can load a file.
 */
public final class Metamodels {

    private static final Map<String, String> FILES = Map.of(
            "pcm.ecore", "platform:/plugin/org.palladiosimulator.pcm/model/pcm.ecore",
            "as.ecore", "platform:/resource/edu.kit.ipd.sdq.kamp4as.model.hardware/model/as.ecore",
            "asdeployment.ecore", "platform:/resource/edu.kit.ipd.sdq.kamp4as.model.deployment/model/asdeployment.ecore",
            "identifier.ecore", "platform:/plugin/de.uka.ipd.sdq.identifier/model/identifier.ecore",
            "stoex.ecore", "platform:/plugin/de.uka.ipd.sdq.stoex/model/stoex.ecore",
            "Units.ecore", "platform:/plugin/de.uka.ipd.sdq.units/model/Units.ecore",
            "ProbabilityFunction.ecore",
            "platform:/plugin/de.uka.ipd.sdq.probfunction/model/ProbabilityFunction.ecore");

    private static Metamodels instance;

    private final List<EPackage> packages = new ArrayList<>();

    private Metamodels() {
        final ResourceSet set = new ResourceSetImpl();
        set.getResourceFactoryRegistry().getExtensionToFactoryMap().put("ecore", new EcoreResourceFactoryImpl());
        try {
            for (final Map.Entry<String, String> file : FILES.entrySet()) {
                final Resource resource = set.createResource(URI.createURI(file.getValue()));
                try (InputStream in = Metamodels.class.getResourceAsStream("/metamodels/" + file.getKey())) {
                    resource.load(in, null);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("The bundled metamodels cannot be read", e);
        }
        EcoreUtil.resolveAll(set);
        set.getResources().forEach(r -> r.getContents().forEach(p -> collect((EPackage) p)));
    }

    public static synchronized Metamodels get() {
        if (instance == null) {
            instance = new Metamodels();
        }
        return instance;
    }

    private void collect(EPackage ePackage) {
        packages.add(ePackage);
        ePackage.getESubpackages().forEach(this::collect);
    }

    /** Usual prefix of a namespace of these metamodels, or {@code null}. */
    public String prefixOf(String namespace) {
        return packages.stream().filter(p -> p.getNsURI().equals(namespace)).map(EPackage::getNsPrefix).findFirst()
                .orElse(null);
    }

    /** Whether a feature holds several values. The names are unique enough to look them up without the class. */
    boolean isList(String featureName) {
        return packages.stream().flatMap(p -> p.getEClassifiers().stream()).filter(EClass.class::isInstance)
                .map(c -> ((EClass) c).getEStructuralFeature(featureName)).filter(Objects::nonNull)
                .anyMatch(ETypedElement::isMany);
    }

    /** Loads a model with the dynamic metamodels. */
    public Resource load(String xmi, String fileName) throws IOException {
        final Resource resource = create(fileName);
        load(resource, xmi);
        return resource;
    }

    private Resource create(String fileName) {
        final ResourceSet set = new ResourceSetImpl();
        packages.forEach(p -> set.getPackageRegistry().put(p.getNsURI(), p));
        set.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
        return set.createResource(URI.createURI("memory:/" + fileName));
    }

    private static void load(Resource resource, String xmi) throws IOException {
        resource.load(new ByteArrayInputStream(xmi.getBytes(StandardCharsets.UTF_8)), null);
    }

    /** Problems that would keep Eclipse from loading the file. References to other files are not checked. */
    public List<String> problems(String xmi, String fileName) {
        final Set<String> problems = new TreeSet<>();
        final Resource resource = create(fileName);
        try {
            load(resource, xmi);
        } catch (IOException | RuntimeException e) {
            if (resource.getErrors().isEmpty()) {
                problems.add(String.valueOf(e.getMessage()).lines().findFirst().orElse(e.toString()));
            }
        }
        for (final Resource.Diagnostic error : resource.getErrors()) {
            problems.add(error instanceof UnresolvedReferenceException e
                    ? describe(e.getObject()) + " refers to the missing element " + e.getReference() + " ("
                            + e.getFeature().getName() + ")"
                    : error.getMessage());
        }
        final URI self = resource.getURI();
        EcoreUtil.ProxyCrossReferencer.find(resource).forEach((proxy, settings) -> {
            final URI uri = ((InternalEObject) proxy).eProxyURI();
            if (uri.trimFragment().equals(self) || uri.trimFragment().isEmpty()) {
                settings.forEach(s -> problems.add(describe(s.getEObject()) + " refers to the missing element "
                        + uri.fragment() + " (" + s.getEStructuralFeature().getName() + ")"));
            }
        });
        return List.copyOf(problems);
    }

    private static String describe(EObject object) {
        final StringBuilder text = new StringBuilder();
        for (EObject o = object; o != null && o.eContainer() != null; o = o.eContainer()) {
            final var feature = o.eClass().getEStructuralFeature("entityName");
            final Object name = feature == null ? null : o.eGet(feature);
            text.insert(0, (text.isEmpty() ? "" : " > ")).insert(0, o.eClass().getName() + (name == null ? "" : " '" + name + "'"));
        }
        return text.toString();
    }
}
