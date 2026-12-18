package edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import org.eclipse.emf.ecore.EObject;
import org.omg.sysml.lang.sysml.Definition;
import org.omg.sysml.lang.sysml.Element;
import org.omg.sysml.lang.sysml.Namespace;
import org.omg.sysml.lang.sysml.NamespaceImport;
import org.omg.sysml.lang.sysml.Package;
import org.omg.sysml.lang.sysml.Specialization;
import org.omg.sysml.lang.sysml.Type;
import org.omg.sysml.lang.sysml.Usage;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.BridgeException;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.FileType;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Kind;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Model;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Relations;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Typed;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml.SysmlModel.Entry;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml.SysmlModel.Node;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml.SysmlModel.Site;

/**
 * Changes a SysML text so that its mapped elements match a given model. Only the affected places are
 * touched; everything else, including comments and layout, stays as the author wrote it.
 */
public final class SysmlEditor {

    private static final int LINE_LENGTH = 110;

    /** @param whole whether the edit decides about the whole range and beats smaller ones inside */
    private record Edit(Range range, String text, boolean whole) {

        Edit(Range range, String text) {
            this(range, text, false);
        }

        boolean covers(Edit other) {
            // Something inserted directly before or after the range is not inside it.
            return whole && !equals(other) && range.start() <= other.range.start() && range.end() >= other.range.end()
                    && other.range.end() > range.start() && other.range.start() < range.end()
                    && !(other.whole && range.equals(other.range));
        }
    }

    /**
     * One name in the path to an element.
     *
     * @param container namespace that holds the name: a SysML element, or the key of an element that is still to be written
     * @param before    the name before the change, {@code null} for new elements
     * @param feature   whether a dot follows instead of two colons
     */
    private record Step(Object container, String name, String before, boolean feature) {
    }

    private final SysmlModel sysml;
    private final SysmlFile file;
    private final String text;
    private final Model wanted;
    private final Set<String> libraryNames;
    private final String newline;
    private final String unit;
    private final List<Edit> edits = new ArrayList<>();
    private final Map<Element, List<String>> insertions = new LinkedHashMap<>();
    /** SysML names after the change, by key; {@code null} for relations without a name. */
    private final Map<String, String> names = new HashMap<>();
    /** Names of elements that are new or renamed. */
    private final Set<String> newNames = new HashSet<>();
    /** Names that are taken in a namespace after the change; see {@link Step#container()}. */
    private final Map<Object, Set<String>> taken = new HashMap<>();
    private final Map<Namespace, Set<String>> surroundings = new HashMap<>();
    /** Names that mean something in the package because it imports them. */
    private final Set<String> namesFromImports = new HashSet<>();
    private Map<EObject, List<String>> firstNamesByContext;
    /** Libraries whose names may be used without the name of the library. */
    private final Set<String> imported = new HashSet<>();

    private SysmlEditor(SysmlModel sysml, Model wanted, Set<String> libraryNames) {
        this.sysml = sysml;
        this.file = sysml.file;
        this.text = file.text;
        this.wanted = wanted;
        this.libraryNames = libraryNames;
        this.newline = text.contains("\r\n") ? "\r\n" : "\n";
        this.unit = text.lines().filter(l -> !l.isBlank() && Character.isWhitespace(l.charAt(0))).findFirst()
                .map(l -> l.startsWith("\t") ? "\t" : l.substring(0, l.length() - l.stripLeading().length())).orElse("    ");
        ((Namespace) sysml.repository.element).getOwnedImport().stream()
                .filter(i -> i instanceof NamespaceImport n && n.getImportedNamespace() != null)
                .forEach(i -> imported.add(((NamespaceImport) i).getImportedNamespace().getQualifiedName()));
        ((Namespace) sysml.repository.element).getImportedMembership().forEach(m -> namesFromImports.add(m.getMemberName()));
    }

    /** An empty model to start from when there is no SysML file yet. */
    public static String skeleton(Model model) {
        final var repository = model.root(FileType.REPOSITORY);
        final String name = Names.unique(repository != null ? repository.name() : "Model", Set.of());
        final Set<FileType> files = model.files();
        final String identity = repository == null || isDerivable(repository, name, null, null) ? ""
                : "    " + identity("PcmId", repository, name) + "\n";
        return "package " + Names.quote(name) + " {\n    private import Palladio::*;\n"
                + (files.contains(FileType.HARDWARE) || files.contains(FileType.DEPLOYMENT) ? "    private import KAMP4AS::*;\n" : "")
                + identity + "}\n";
    }

    /**
     * @param libraryNames names that may mean something else inside an element, see
     *                     {@link SysmlWorkspace#namesInLibraries()}
     */
    public static String apply(SysmlModel sysml, Model wanted, Set<String> libraryNames) throws BridgeException {
        return new SysmlEditor(sysml, wanted, libraryNames).run();
    }

    /** Adds the Palladio ids to some elements and changes nothing else. */
    public static String writeIds(SysmlModel sysml, Set<String> keys) {
        final SysmlEditor editor = new SysmlEditor(sysml, sysml.model, Set.of());
        editor.chooseNames();
        keys.forEach(key -> editor.identify(sysml.nodes.get(key), sysml.model.get(key)));
        editor.insertions.forEach(editor::insertInto);
        return editor.applyEdits();
    }

    private String run() throws BridgeException {
        chooseNames();
        final Model current = sysml.model;
        for (final var element : current.all()) {
            final Node node = sysml.nodes.get(element.key());
            final var target = wanted.get(element.key());
            if (target == null) {
                if (element.owner() == null || wanted.contains(element.owner())) {
                    remove(node.element);
                }
                continue;
            }
            updateName(node, target);
            for (final Feature feature : element.kind().features) {
                if (!Objects.equals(element.value(feature.name()), target.value(feature.name()))) {
                    updateValue(node, feature, target);
                }
            }
            repairReferences(node, target);
            if (!edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element.sameRest(element.rest(), target.rest())) {
                replaceRest(node, target.rest());
            }
        }
        for (final var element : wanted.all()) {
            if (!current.contains(element.key()) && (element.owner() == null || current.contains(element.owner()))) {
                insert(element.owner() == null ? sysml.repository.element : sysml.nodes.get(element.owner()).element,
                        declaration(element));
            }
        }
        insertions.forEach(this::insertInto);
        return applyEdits();
    }

    // ---------------------------------------------------------------------------------------- Names

    /** Namespace in which the name of an element counts. */
    private Object spaceOf(String key) {
        final Node node = sysml.nodes.get(key);
        if (node != null) {
            return node.element.getOwningNamespace();
        }
        final String owner = wanted.get(key).owner();
        return owner == null ? sysml.repository.element : spaceInside(owner);
    }

    private Object spaceInside(String key) {
        final Node node = sysml.nodes.get(key);
        return node == null ? key : node.element;
    }

    private Set<String> takenIn(Object space) {
        return taken.computeIfAbsent(space, s -> new HashSet<>());
    }

    private void chooseNames() {
        for (final Node node : sysml.nodes.values()) {
            final var target = wanted.get(node.key);
            if (target != null && (node.name() == null || target.name().equals(sysml.model.get(node.key).name()))) {
                names.put(node.key, node.name());
            }
            for (Element e = node.element; e instanceof Namespace namespace && !taken.containsKey(e); e = e.getOwningNamespace()) {
                takenIn(e).addAll(foreignNames(namespace));
                if (e == sysml.repository.element) {
                    break;
                }
            }
        }
        names.forEach((key, name) -> {
            if (name != null && wanted.contains(key)) {
                takenIn(spaceOf(key)).add(name);
            }
        });
        // Parameters and members of data types have names, too.
        for (final var element : wanted.all()) {
            if (element.kind() == Kind.SIGNATURE || element.kind() == Kind.DATA_TYPE) {
                for (final Typed entry : entriesWithInherited(element, new HashSet<>())) {
                    if (takenIn(spaceInside(element.key())).add(entry.name())) {
                        newNames.add(entry.name());
                    }
                }
            }
        }
        // Names that the text refers to. No other element must get one of them, or it could hide what was
        // meant, e.g. a component "Real" the data type.
        final List<SysmlFile.Reference> references = sysml.referencesByTheAuthor();
        final Set<String> mentioned = new HashSet<>();
        for (final SysmlFile.Reference reference : file.references) {
            if (references.contains(reference)
                    || SysmlModel.targets(reference).stream().anyMatch(t -> Library.contains(t.getQualifiedName()))) {
                reference.names().forEach(n -> mentioned.add(Names.split(n).get(0)));
            }
        }
        // Outer elements first: inner ones must not hide their new names either.
        for (int depth = 0; depth < 3; depth++) {
            for (final var element : wanted.all()) {
                if (depthOf(element.kind()) == depth && !names.containsKey(element.key())) {
                    names.put(element.key(), nameFor(element, references, mentioned));
                }
            }
        }
    }

    private static int depthOf(Kind kind) {
        return kind.isRoot() || kind.owner == Kind.REPOSITORY ? 0 : kind.owner.isRoot() || kind.owner.owner == Kind.REPOSITORY ? 1 : 2;
    }

    private String nameFor(edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element element, List<SysmlFile.Reference> references,
            Set<String> mentioned) {
        if (element.kind().isRelation() && element.name().equals(Relations.usualName(element, wanted))) {
            return null;
        }
        final Set<String> used = element.kind() == Kind.REPOSITORY ? new HashSet<>() : takenIn(spaceOf(element.key()));
        final Set<String> avoid = new HashSet<>(used);
        avoid.addAll(mentioned);
        if (element.owner() != null) {
            wanted.get(element.owner()).kind().features.forEach(f -> avoid.add(f.name()));
        }
        final Node node = sysml.nodes.get(element.key());
        final List<SysmlFile.Reference> users = node == null ? List.of()
                : references.stream().filter(r -> leadsThrough(r, node.element)).toList();
        users.forEach(r -> avoid.addAll(namesAround(r.context())));
        final String name = Names.unique(element.name(), avoid);
        used.add(name);
        newNames.add(name);
        if (!users.isEmpty()) {
            mentioned.add(name);
        }
        return name;
    }

    private static boolean leadsThrough(SysmlFile.Reference reference, Element element) {
        return SysmlModel.targets(reference).stream().anyMatch(t -> {
            for (Element e = t; e != null; e = e.getOwningNamespace()) {
                if (e == element) {
                    return true;
                }
            }
            return false;
        });
    }

    /** Names that have a meaning of their own where the reference stands, declared there or inherited. */
    private Set<String> namesAround(EObject context) {
        final Set<String> result = new HashSet<>();
        for (EObject e = context; e != null && e != sysml.repository.element; e = e.eContainer()) {
            if (e instanceof Namespace namespace) {
                result.addAll(surroundings.computeIfAbsent(namespace, n -> {
                    final Set<String> members = new HashSet<>();
                    n.getOwnedMembership().forEach(m -> members.add(m.getMemberName()));
                    if (n instanceof Type type) {
                        type.getInheritedMembership().forEach(m -> members.add(m.getMemberName()));
                    }
                    return members;
                }));
            }
        }
        return result;
    }

    /** Names of members that the bridge does not manage. */
    private Set<String> foreignNames(Namespace namespace) {
        final Set<String> result = new HashSet<>();
        for (final Element member : namespace.getOwnedMember()) {
            if (member.getDeclaredName() != null && sysml.nodeOf(member) == null) {
                result.add(member.getDeclaredName());
            }
        }
        return result;
    }

    private String library(String name) {
        final int colons = name.lastIndexOf("::");
        final String simple = name.substring(colons + 2);
        return imported.contains(name.substring(0, colons)) && taken.values().stream().noneMatch(t -> t.contains(simple)) ? simple : name;
    }

    // ----------------------------------------------------------------------------------- References

    /** Path from the package to an element. */
    private List<Step> pathTo(String key) {
        final List<Step> result = new ArrayList<>();
        final Node node = sysml.nodes.get(key);
        if (node == null) {
            final var element = wanted.get(key);
            if (element.owner() != null) {
                result.addAll(pathTo(element.owner()));
            }
            result.add(new Step(spaceOf(key), names.get(key), null, !isDefinition(element.kind())));
            return result;
        }
        for (Element e = node.element; e != null && e != sysml.repository.element; e = e.getOwningNamespace()) {
            final Node managed = sysml.nodeOf(e);
            result.add(0, new Step(e.getOwningNamespace(), managed == null ? e.getDeclaredName() : names.get(managed.key),
                    e.getDeclaredName(), !(e instanceof Definition || e instanceof Package)));
        }
        return result;
    }

    private static boolean isDefinition(Kind kind) {
        return kind == Kind.INTERFACE || kind == Kind.COMPONENT || kind == Kind.DATA_TYPE;
    }

    /** Namespaces around a place in an element, the closest one first, the package last. */
    private List<Object> spacesAround(String key) {
        final List<Object> result = new ArrayList<>();
        final Node node = sysml.nodes.get(key);
        if (node == null) {
            result.add(key);
            final String owner = wanted.get(key).owner();
            result.addAll(owner == null ? List.of(sysml.repository.element) : spacesAround(owner));
            return result;
        }
        for (Element e = node.element; e != null; e = e.getOwningNamespace()) {
            result.add(e);
            if (e == sysml.repository.element) {
                break;
            }
        }
        return result;
    }

    /** Whether a name means something else at a place than in the outer namespace it is meant to come from. */
    private boolean isHidden(String name, Object outer, List<Object> spaces) {
        for (final Object space : spaces) {
            if (space.equals(outer)) {
                return false;
            }
            if (taken.getOrDefault(space, Set.of()).contains(name) || !(space instanceof Package) && libraryNames.contains(name)
                    || space instanceof Type type && inheritedNames(type).contains(name)) {
                return true;
            }
        }
        return outer != null || namesFromImports.contains(name);
    }

    private Set<String> inheritedNames(Type type) {
        return surroundings.computeIfAbsent(type, t -> {
            final Set<String> members = new HashSet<>();
            type.getInheritedMembership().forEach(m -> members.add(m.getMemberName()));
            return members;
        });
    }

    /** Index of the first step that has to be written at a place, without regard to hidden names. */
    private static int shortest(List<Step> path, List<Object> spaces) {
        int start = path.size() - 1;
        while (start > 0 && !spaces.contains(path.get(start).container())) {
            start--;
        }
        return start;
    }

    /** Reference to an element, written so that it cannot be confused with anything else at that place. */
    private String reference(String from, String... to) {
        final List<Step> path = new ArrayList<>(pathTo(to[0]));
        for (int i = 1; i < to.length; i++) {
            // A role is reached through its assembly context.
            path.add(new Step(null, names.get(to[i]), null, true));
        }
        final List<Object> spaces = spacesAround(from);
        int start = shortest(path.subList(0, path.size() - to.length + 1), spaces);
        while (start > 0 && isHidden(path.get(start).name(), path.get(start).container(), spaces)) {
            start--;
        }
        final StringBuilder result = new StringBuilder();
        if (start == 0 && isHidden(path.get(0).name(), path.get(0).container(), spaces)) {
            final String repository = names.get(sysml.repository.key);
            result.append(isHidden(repository, null, spaces) ? "$::" : "").append(Names.quote(repository)).append("::");
        }
        for (int i = start; i < path.size(); i++) {
            result.append(Names.quote(path.get(i).name()));
            if (i < path.size() - 1) {
                result.append(path.get(i).feature() ? "." : "::");
            }
        }
        return result.toString();
    }

    /** Text of a value that refers to other elements. */
    private String referenceText(edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element element, Feature feature) {
        final String value = element.value(feature.name());
        if (feature.name().equals("interface")) {
            return (element.isRequired() ? "~" : "") + reference(element.key(), value);
        }
        if (feature.type() == Feature.Type.ROLE_PATH) {
            return reference(element.key(), value.split(" "));
        }
        if (element.kind().isRelation() || feature.type() == Feature.Type.REFERENCE) {
            return reference(element.key(), value);
        }
        final List<String> references = new ArrayList<>();
        for (final String key : value.isEmpty() ? new String[0] : value.split(" ")) {
            references.add(reference(element.key(), key));
        }
        return references.size() == 1 ? references.get(0) : "(" + String.join(", ", references) + ")";
    }

    private String typeReference(String from, String type) {
        return Typed.PRIMITIVES.contains(type) ? library(Library.PALLADIO + "::" + type) : reference(from, type);
    }

    /** Rewrites references that would lead to one of the new or renamed elements instead. */
    private void repairReferences(Node node, edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element target) {
        for (final Feature feature : target.kind().features) {
            final String value = target.value(feature.name());
            final Site site = node.sites.get(feature.name());
            if (value == null || value.isEmpty() || site == null || site.value() == null || site.inherited()) {
                continue;
            }
            if (feature.isReference() && !feature.name().equals("parents") || feature.type() == Feature.Type.ROLE_PATH) {
                final String[] keys = feature.type() == Feature.Type.ROLE_PATH ? new String[] { value.split(" ")[0] } : value.split(" ");
                for (final String key : keys) {
                    if (wasRedirected(node.key, key, site.value())) {
                        writeReference(node, site, referenceText(target, feature));
                    }
                }
            } else if (feature.name().equals("element") && sysml.nodes.containsKey(value)
                    && wasRedirected(node.key, value, site.value())) {
                edits.add(new Edit(file.rangeOf(site.value()), typeReference(node.key, value), true));
            }
        }
        final List<Typed> kept = node.entries.isEmpty() ? List.of() : entriesOf(target);
        for (final Entry entry : node.entries) {
            // Entries with another type than before are written by updateEntries.
            if (entry.type() instanceof Node type && kept.stream().anyMatch(e -> e.name().equals(entry.name()) && e.type().equals(type.key))
                    && wasRedirected(node.key, type.key, entry.typing())) {
                edits.add(new Edit(file.rangeOf(entry.typing()), typeReference(node.key, type.key), true));
            }
        }
    }

    /** Whether the name that a reference starts with now belongs to something else. */
    private boolean wasRedirected(String from, String to, Element written) {
        if (newNames.isEmpty()) {
            return false;
        }
        final Set<String> firstNames = new HashSet<>();
        SysmlWorkspace.elements(written).forEach(e -> firstNames.addAll(firstNamesByContext().getOrDefault(e, List.of())));
        final List<Step> path = pathTo(to);
        final List<Object> spaces = spacesAround(from);
        for (int i = shortest(path, spaces); i >= 0; i--) {
            final Step step = path.get(i);
            if (firstNames.contains(step.before()) && newNames.contains(step.name()) && isHidden(step.name(), step.container(), spaces)) {
                return true;
            }
        }
        final String repository = names.get(sysml.repository.key);
        return firstNames.contains(sysml.repository.name()) && newNames.contains(repository) && isHidden(repository, null, spaces);
    }

    private Map<EObject, List<String>> firstNamesByContext() {
        if (firstNamesByContext == null) {
            firstNamesByContext = new IdentityHashMap<>();
            for (final SysmlFile.Reference reference : file.references) {
                reference.names().forEach(n -> firstNamesByContext.computeIfAbsent(reference.context(), k -> new ArrayList<>())
                        .add(Names.split(n).get(0)));
            }
        }
        return firstNamesByContext;
    }

    private void writeReference(Node node, Site site, String reference) {
        edits.add(new Edit(file.rangeOf(site.value()), site.usage() == null ? reference : "= " + reference, true));
    }

    // -------------------------------------------------------------------------------------- Values

    private void updateName(Node node, edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element target) {
        final String name = names.get(node.key);
        if (name != null && !name.equals(node.name())) {
            rename(node.element, node.name(), name);
        }
        final var before = sysml.model.get(node.key);
        final String shown = name != null ? name : Relations.usualName(target, wanted);
        final String shownBefore = node.name() != null ? node.name() : Relations.usualName(before, sysml.model);
        final String stated = target.name().equals(shown) ? null : target.name();
        // What the text says about the name must be up to date. An id that is missing is added later.
        if (!Objects.equals(stated, node.metadataName)
                && !(node.metadataName == null && target.name().equals(before.name()) && shown.equals(shownBefore))
                || node.metadataId == null && !shown.equals(shownBefore) && !isDerivable(target)) {
            identify(node, target);
        }
    }

    private void updateValue(Node node, Feature feature, edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element target)
            throws BridgeException {
        final Site site = node.sites.get(feature.name());
        final String value = target.value(feature.name());
        switch (node.kind) {
            case ROLE, SYSTEM_ROLE -> {
                final Feature used = node.kind.feature("interface");
                writeReference(node, node.sites.get("interface"), referenceText(target, used));
            }
            case ASSEMBLY, CONNECTOR, ALLOCATION, SIGNAL_MAPPING, SERVICE_MAPPING ->
                writeReference(node, site, referenceText(target, feature));
            case SIGNATURE -> {
                // Parameters and return type are handled together, even if both changed.
                if (feature.name().equals("parameters") || Objects.equals(sysml.model.get(node.key).value("parameters"),
                        target.value("parameters"))) {
                    updateEntries(node, target);
                }
            }
            case DATA_TYPE -> {
                if (feature.name().equals("members")) {
                    updateEntries(node, target);
                } else if (feature.name().equals("element")) {
                    if (site == null) {
                        insert(node.element, elementsOf(target));
                    } else if (value == null) {
                        remove(site.usage());
                    } else {
                        edits.add(new Edit(file.rangeOf(site.value()), typeReference(node.key, value), true));
                    }
                } else if (feature.name().equals("parents")) {
                    updateParents(node, target);
                } else {
                    throw unsupported(node, "its " + feature.name() + " changed");
                }
            }
            default -> {
                if (feature.type() == Feature.Type.VARIANT) {
                    if (site == null) {
                        throw unsupported(node, "it became a " + value + ", but its type comes from a definition of your own");
                    }
                    edits.add(new Edit(file.rangeOf(site.value()), library(Library.typeOf(node.kind, value)), true));
                } else {
                    updateFeature(node, feature, target);
                }
            }
        }
    }

    private BridgeException unsupported(Node node, String reason) {
        return new BridgeException("This change has to be made by hand in SysML",
                List.of(sysml.where(node.element) + node.kind.label() + " " + node.name() + ": " + reason));
    }

    private void updateFeature(Node node, Feature feature, edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element target) {
        final Site site = node.sites.get(feature.name());
        final String value = literal(target, feature);
        if (site == null || site.inherited()) {
            // Without a value of its own, the element would keep the inherited one.
            insert(node.element, statement(feature, value == null ? defaultLiteral(feature) : value));
        } else if (value == null && !sysml.inheritsValue(node, feature.name())) {
            remove(site.usage());
        } else if (site.value() != null) {
            edits.add(new Edit(file.rangeOf(site.value()), "= " + (value == null ? defaultLiteral(feature) : value), true));
        } else if (value != null) {
            int end = file.nameOf(site.usage()) == null ? 0 : file.nameOf(site.usage()).end();
            for (final Specialization specialization : site.usage().getOwnedSpecialization()) {
                end = file.rangeOf(specialization) == null ? end : Math.max(end, file.rangeOf(specialization).end());
            }
            edits.add(new Edit(new Range(end, end), " = " + value));
        }
    }

    private static String statement(Feature feature, String value) {
        return (feature.isReference() ? "ref" : "attribute") + " :>> " + Names.quote(feature.name()) + " = " + value + ";";
    }

    private String literal(edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element element, Feature feature) {
        final String value = element.value(feature.name());
        return value == null ? null : feature.isReference() ? referenceText(element, feature) : literal(feature, value);
    }

    private String literal(Feature feature, String value) {
        return switch (feature.type()) {
            case TEXT -> Names.string(value);
            case REAL -> real(value);
            case ENUM -> library(Library.enumerationOf(feature.name())) + "::" + value;
            default -> value;
        };
    }

    /** Without exponent as long as that is readable. */
    private static String real(String value) {
        final double number = Double.parseDouble(value);
        if (Math.abs(number) >= 1e15 || number != 0 && Math.abs(number) < 1e-6) {
            return value;
        }
        final String plain = new BigDecimal(value).toPlainString();
        return plain.contains(".") ? plain : plain + ".0";
    }

    private String defaultLiteral(Feature feature) {
        return feature.defaultValue() == null ? "()" : literal(feature, feature.defaultValue());
    }

    // ---------------------------------------------------------------------------------- Data types

    private List<Typed> entriesOf(edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element element) {
        final List<Typed> result = new ArrayList<>(
                Typed.read(element.value(element.kind() == Kind.SIGNATURE ? "parameters" : "members")));
        if (element.value("returns") != null) {
            result.add(new Typed("out", Typed.RESULT, element.value("returns")));
        }
        return result;
    }

    private List<Typed> entriesWithInherited(edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element element, Set<String> seen) {
        final List<Typed> result = new ArrayList<>(entriesOf(element));
        if (seen.add(element.key()) && element.value("parents") != null) {
            for (final String parent : element.value("parents").split(" ")) {
                result.addAll(entriesWithInherited(wanted.get(parent), seen));
            }
        }
        return result;
    }

    private String declaration(String owner, Typed entry) {
        return (Typed.NONE.equals(entry.modifier()) ? "attribute" : entry.modifier()) + " " + Names.quote(entry.name()) + " : "
                + typeReference(owner, entry.type()) + ";";
    }

    private String elementsOf(edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element collection) {
        return "attribute :>> " + Library.ELEMENTS + " : " + typeReference(collection.key(), collection.value("element")) + ";";
    }

    /** Only touches the entries that changed, unless their order did. */
    private void updateEntries(Node node, edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element target) {
        final List<Typed> wantedEntries = entriesOf(target);
        final List<String> wantedNames = wantedEntries.stream().map(Typed::name).toList();
        final List<Entry> kept = node.entries.stream().filter(e -> wantedNames.contains(e.name())).toList();
        final boolean sameOrder = wantedNames.subList(0, Math.min(kept.size(), wantedNames.size()))
                .equals(kept.stream().map(Entry::name).toList());
        for (final Entry entry : node.entries) {
            if (!sameOrder || !kept.contains(entry)) {
                remove(entry.usage());
            }
        }
        for (final Typed entry : wantedEntries) {
            final Entry before = kept.stream().filter(e -> e.name().equals(entry.name())).findFirst().orElse(null);
            if (!sameOrder || before == null) {
                insert(node.element, declaration(target.key(), entry));
            } else if (!before.modifier().equals(entry.modifier())) {
                edits.add(new Edit(file.rangeOf(before.usage()), declaration(target.key(), entry), true));
            } else if (!(before.type() instanceof Node type ? type.key : before.type()).equals(entry.type())) {
                edits.add(new Edit(file.rangeOf(before.typing()), typeReference(target.key(), entry.type()), true));
            }
        }
    }

    /** Supertypes that the bridge does not know stay. */
    private void updateParents(Node node, edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element target) {
        final List<Range> ranges = ((Type) node.element).getOwnedSpecialization().stream().map(file::rangeOf).filter(Objects::nonNull)
                .sorted(Comparator.comparingInt(Range::start)).toList();
        final List<String> supertypes = new ArrayList<>(supertypes(target));
        for (final Specialization specialization : ((Type) node.element).getOwnedSpecialization()) {
            if (file.rangeOf(specialization) != null && !node.managed.contains(specialization)) {
                supertypes.add(file.rangeOf(specialization).in(text));
            }
        }
        edits.add(new Edit(new Range(ranges.get(0).start(), ranges.get(ranges.size() - 1).end()), String.join(", ", supertypes), true));
    }

    private List<String> supertypes(edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element dataType) {
        final List<String> result = new ArrayList<>();
        if (dataType.value("parents") != null) {
            for (final String parent : dataType.value("parents").split(" ")) {
                result.add(reference(dataType.key(), parent));
            }
        } else {
            result.add(library(Library.typeOf(Kind.DATA_TYPE, dataType.value("type"))));
        }
        return result;
    }

    // ---------------------------------------------------------------------------------- New elements

    private String declaration(edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element element) {
        final Kind kind = element.kind();
        final String name = names.get(element.key());
        final String quoted = name == null ? null : Names.quote(name);
        final List<String> body = new ArrayList<>();
        if (!isDerivable(element)) {
            body.add(identity(element, name));
        }
        final String head = switch (kind) {
            case REPOSITORY -> throw new IllegalStateException();
            case INTERFACE -> "port def " + quoted + " :> " + library(Library.typeOf(kind, null));
            case COMPONENT -> "part def " + quoted + " :> " + library(Library.typeOf(kind, null));
            case DATA_TYPE -> {
                if (element.value("element") != null) {
                    body.add(elementsOf(element));
                }
                entriesOf(element).forEach(e -> body.add(declaration(element.key(), e)));
                yield "attribute def " + quoted + " :> " + String.join(", ", supertypes(element));
            }
            case SIGNATURE -> {
                entriesOf(element).forEach(e -> body.add(declaration(element.key(), e)));
                yield "action " + quoted;
            }
            case ROLE, SYSTEM_ROLE -> "port " + quoted + " : " + referenceText(element, kind.feature("interface"));
            case ASSEMBLY -> "part " + quoted + " : " + referenceText(element, kind.feature("component"));
            case CONNECTOR, ALLOCATION, SIGNAL_MAPPING, SERVICE_MAPPING -> relation(element, quoted);
            default -> {
                for (final Feature feature : kind.features) {
                    if (feature.type() != Feature.Type.VARIANT && element.value(feature.name()) != null) {
                        body.add(statement(feature, literal(element, feature)));
                    }
                }
                yield Library.keyword(kind) + " " + quoted + " : " + library(Library.typeOf(kind, element.value("type")));
            }
        };
        Kind before = null;
        for (final var child : wanted.childrenOf(element.key())) {
            // A blank line between groups keeps long files readable.
            body.add((before != null && before != child.kind() && kind.isRoot() ? "\n" : "") + declaration(child));
            before = child.kind();
        }
        if (element.rest() != null) {
            body.add(embedded(element.rest()));
        }
        if (body.isEmpty()) {
            return head + ";";
        }
        return body.size() == 1 && !body.get(0).contains("\n") && head.length() + body.get(0).length() < LINE_LENGTH
                && !isDefinition(kind) && !kind.isRoot() ? head + " { " + body.get(0) + " }"
                : head + " {\n" + indent(String.join("\n", body), unit) + "\n}";
    }

    private String relation(edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element element, String name) {
        final String from = referenceText(element, element.kind().features.get(0));
        final String to = referenceText(element, element.kind().features.get(1));
        if (element.kind() != Kind.CONNECTOR) {
            return (name == null ? "" : "allocation " + name + " ") + "allocate " + from + " to " + to;
        }
        if (element.value("from").contains(" ") && element.value("to").contains(" ")) {
            return "interface " + (name == null ? "" : name + " connect ") + from + " to " + to;
        }
        return (name == null ? "" : "binding " + name + " ") + "bind " + from + " = " + to;
    }

    /** Whether the element gets its id and name from the text even if the text does not mention them. */
    private boolean isDerivable(edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element element) {
        final String name = names.get(element.key());
        if (element.kind().isRelation() && name == null) {
            final List<String> ends = new ArrayList<>();
            for (final Feature feature : element.kind().features) {
                final var end = wanted.get(element.value(feature.name()).split(" ")[0]);
                ends.add(names.get(element.kind() == Kind.ALLOCATION && end.kind() == Kind.ASSEMBLY ? end.value("component") : end.key()));
            }
            return element.id().equals(SysmlModel.newId(element.kind(), SysmlModel.relationName(element.kind(), ends), null, null, false));
        }
        final boolean role = element.kind() == Kind.ROLE || element.kind() == Kind.SYSTEM_ROLE;
        return isDerivable(element, name, role ? names.get(element.owner()) : null, role ? names.get(element.value("interface")) : null);
    }

    private static boolean isDerivable(edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element element, String name, String owner, String used) {
        return element.name().equals(name)
                && element.id().equals(SysmlModel.newId(element.kind(), name, owner, used, element.isRequired()));
    }

    private String identity(edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element element, String name) {
        return identity(library(Library.PCM_ID), element, name == null && element.kind().isRelation()
                ? Relations.usualName(element, wanted) : name);
    }

    private static String identity(String type, edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element element, String name) {
        final boolean named = element.name().equals(name);
        // The id of a relation in the deployment follows from its name.
        final boolean nameOnly = !named && element.kind().isRelation() && !element.hasId()
                && element.id().equals(SysmlModel.newId(element.kind(), element.name(), null, null, false));
        return "@" + type + " {" + (nameOnly ? "" : " id = " + Names.string(element.id()) + ";")
                + (named ? "" : " name = " + Names.string(element.name()) + ";") + " }";
    }

    private static String embedded(String rest) {
        // "*/" would end the comment; in XML the slash can be written differently.
        return "rep pcm language \"" + Library.REST_LANGUAGE + "\" /*\n" + rest.stripTrailing().replace("*/", "*&#47;")
                + "\n*/";
    }

    // --------------------------------------------------------------------------------------- Changes

    private void identify(Node node, edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element target) {
        final String identity = identity(target, names.get(node.key));
        if (node.metadata != null) {
            edits.add(new Edit(file.rangeOf(node.metadata), identity, true));
        } else {
            insert(node.element, identity);
        }
    }

    private void replaceRest(Node node, String rest) {
        if (node.rest == null) {
            insert(node.element, embedded(rest));
        } else if (rest == null) {
            remove(node.rest);
        } else {
            final Range range = file.rangeOf(node.rest);
            edits.add(new Edit(range, indent(embedded(rest), indentAt(range.start())).stripLeading().replace("\n", newline), true));
        }
    }

    private void rename(Element element, String from, String to) {
        edits.add(new Edit(file.nameOf(element), Names.quote(to)));
        for (final SysmlFile.Reference reference : file.references) {
            final Range range = file.rangeOf(reference.context());
            for (final String name : reference.names()) {
                final List<String> path = Names.split(name);
                final int segment = range == null ? -1 : segmentFor(reference, path, element, from);
                if (segment >= 0) {
                    file.occurrences(range, path, segment).forEach(o -> edits.add(new Edit(o, Names.quote(to))));
                }
            }
        }
    }

    /** The segment of a (qualified) name that stands for the element, or -1. */
    private static int segmentFor(SysmlFile.Reference reference, List<String> segments, Element element, String name) {
        for (final Element target : SysmlModel.targets(reference)) {
            Element current = target;
            for (int i = segments.size() - 1; i >= 0 && current != null; i--) {
                if (current == element && segments.get(i).equals(name)) {
                    return i;
                }
                current = current.getOwningNamespace();
            }
        }
        return -1;
    }

    private void remove(Element element) {
        final EObject membership = element.eContainer();
        final Range own = file.rangeOf(membership) == null ? file.rangeOf(element) : file.rangeOf(membership);
        int start = own.start();
        int end = own.end();
        while (start > 0 && (text.charAt(start - 1) == ' ' || text.charAt(start - 1) == '\t')) {
            start--;
        }
        int after = end;
        while (after < text.length() && (text.charAt(after) == ' ' || text.charAt(after) == '\t' || text.charAt(after) == '\r')) {
            after++;
        }
        final boolean startsLine = start == 0 || text.charAt(start - 1) == '\n';
        final boolean endsLine = after == text.length() || text.charAt(after) == '\n';
        if (startsLine && endsLine) {
            end = Math.min(after + 1, text.length());
            final String before = text.substring(0, start);
            if (before.endsWith("\n\n") || before.endsWith("\n\r\n")) {
                // Do not leave two blank lines behind.
                start -= before.endsWith("\n\r\n") ? 2 : 1;
            }
        } else {
            start = startsLine ? own.start() : start;
        }
        edits.add(new Edit(new Range(start, end), "", true));
    }

    // ------------------------------------------------------------------------------------ Text layout

    private void insert(Element owner, String declaration) {
        insertions.computeIfAbsent(owner, k -> new ArrayList<>()).add(declaration);
    }

    private void insertInto(Element owner, List<String> declarations) {
        final Range range = file.rangeOf(owner);
        final String outer = indentAt(range.start());
        final boolean spaced = owner == sysml.repository.element;
        final int last = range.end() - 1;
        final String single = declarations.size() == 1 ? declarations.get(0) : null;
        if (text.charAt(last) == ';' && single != null && !single.contains("\n") && owner instanceof Usage
                && range.end() - range.start() + single.length() < LINE_LENGTH) {
            edits.add(new Edit(new Range(last, last + 1), " { " + single + " }"));
            return;
        }
        final String content = declarations.stream().map(d -> (spaced ? "\n" : "") + indent(d, outer + unit) + "\n")
                .reduce("", String::concat).replace("\n", newline);
        if (text.charAt(last) == ';') {
            edits.add(new Edit(new Range(last, last + 1), " {" + newline + content + outer + "}"));
            return;
        }
        int lineStart = last;
        while (lineStart > 0 && (text.charAt(lineStart - 1) == ' ' || text.charAt(lineStart - 1) == '\t')) {
            lineStart--;
        }
        if (lineStart > 0 && text.charAt(lineStart - 1) == '\n') {
            edits.add(new Edit(new Range(lineStart, lineStart), content));
        } else {
            edits.add(new Edit(new Range(lineStart, last), newline + content + outer));
        }
    }

    private String indentAt(int position) {
        int lineStart = position;
        while (lineStart > 0 && text.charAt(lineStart - 1) != '\n') {
            lineStart--;
        }
        int end = lineStart;
        while (end < text.length() && (text.charAt(end) == ' ' || text.charAt(end) == '\t')) {
            end++;
        }
        return text.substring(lineStart, end);
    }

    private static String indent(String block, String indentation) {
        return (block.startsWith("\n") ? "" : indentation) + block.replaceAll("\n(?=[^\n])", "\n" + indentation);
    }

    private String applyEdits() {
        final List<Edit> ordered = edits.stream().distinct().filter(e -> edits.stream().noneMatch(o -> o.covers(e)))
                .sorted(Comparator.comparingInt((Edit e) -> e.range().start()).thenComparingInt(e -> e.range().end())).toList();
        final StringBuilder out = new StringBuilder();
        int position = 0;
        for (final Edit edit : ordered) {
            if (edit.range().start() < position) {
                throw new IllegalStateException("Internal error: overlapping changes at " + edit.range());
            }
            out.append(text, position, edit.range().start()).append(edit.text());
            position = edit.range().end();
        }
        return out.append(text.substring(position)).toString();
    }
}
