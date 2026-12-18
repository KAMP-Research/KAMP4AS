package edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;

import org.eclipse.emf.ecore.EObject;
import org.omg.sysml.lang.sysml.AllocationUsage;
import org.omg.sysml.lang.sysml.AttributeDefinition;
import org.omg.sysml.lang.sysml.BindingConnectorAsUsage;
import org.omg.sysml.lang.sysml.ConjugatedPortDefinition;
import org.omg.sysml.lang.sysml.ConjugatedPortTyping;
import org.omg.sysml.lang.sysml.ConnectionUsage;
import org.omg.sysml.lang.sysml.ConnectorAsUsage;
import org.omg.sysml.lang.sysml.Definition;
import org.omg.sysml.lang.sysml.Element;
import org.omg.sysml.lang.sysml.EndFeatureMembership;
import org.omg.sysml.lang.sysml.Expression;
import org.omg.sysml.lang.sysml.Feature;
import org.omg.sysml.lang.sysml.FeatureChainExpression;
import org.omg.sysml.lang.sysml.FeatureDirectionKind;
import org.omg.sysml.lang.sysml.FeatureReferenceExpression;
import org.omg.sysml.lang.sysml.FeatureTyping;
import org.omg.sysml.lang.sysml.FeatureValue;
import org.omg.sysml.lang.sysml.FlowUsage;
import org.omg.sysml.lang.sysml.ItemUsage;
import org.omg.sysml.lang.sysml.LiteralBoolean;
import org.omg.sysml.lang.sysml.LiteralInteger;
import org.omg.sysml.lang.sysml.LiteralRational;
import org.omg.sysml.lang.sysml.LiteralString;
import org.omg.sysml.lang.sysml.Membership;
import org.omg.sysml.lang.sysml.MetadataUsage;
import org.omg.sysml.lang.sysml.Namespace;
import org.omg.sysml.lang.sysml.NullExpression;
import org.omg.sysml.lang.sysml.OperatorExpression;
import org.omg.sysml.lang.sysml.Package;
import org.omg.sysml.lang.sysml.PartDefinition;
import org.omg.sysml.lang.sysml.PartUsage;
import org.omg.sysml.lang.sysml.PortDefinition;
import org.omg.sysml.lang.sysml.PortUsage;
import org.omg.sysml.lang.sysml.Redefinition;
import org.omg.sysml.lang.sysml.ReferenceSubsetting;
import org.omg.sysml.lang.sysml.ReferenceUsage;
import org.omg.sysml.lang.sysml.Relationship;
import org.omg.sysml.lang.sysml.Specialization;
import org.omg.sysml.lang.sysml.Subclassification;
import org.omg.sysml.lang.sysml.SysMLPackage;
import org.omg.sysml.lang.sysml.TextualRepresentation;
import org.omg.sysml.lang.sysml.Type;
import org.omg.sysml.lang.sysml.Usage;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.BridgeException;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.FileType;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Kind;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Model;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Relations;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Typed;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.Ids;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.Rest;

/** The Palladio and KAMP4AS view of a SysML file: which of its elements are mapped, and to which ids. */
public final class SysmlModel {

    /**
     * Where a value stands in the text.
     *
     * @param usage     the feature that carries the value, or {@code null} if the value is not a feature
     * @param value     the element whose text is the value; {@code null} if the usage has none
     * @param inherited whether it stands in a definition that the element is typed by
     */
    record Site(Usage usage, Element value, boolean inherited) {
    }

    /** A parameter or a member of a data type. */
    record Entry(Usage usage, FeatureTyping typing, String modifier, String name, Object type) {
    }

    /** A mapped SysML element. */
    static final class Node {
        final Element element;
        final Kind kind;
        final Node owner;
        final List<Node> children = new ArrayList<>();
        /** Texts of the values by feature. */
        final Map<String, Site> sites = new HashMap<>();
        /** Texts of references that the bridge adapts itself, e.g. the type of a port. */
        final List<Element> managed = new ArrayList<>();
        final List<Entry> entries = new ArrayList<>();
        /** Values as far as they can be read before ids are known: strings, nodes or lists of them. */
        private final Map<String, Object> raw = new HashMap<>();
        MetadataUsage metadata;
        String metadataId;
        String metadataName;
        TextualRepresentation rest;
        String key;

        Node(Element element, Kind kind, Node owner) {
            this.element = element;
            this.kind = kind;
            this.owner = owner;
        }

        String name() {
            return element.getDeclaredName();
        }

        boolean isDefinition() {
            return element instanceof Definition;
        }
    }

    public final SysmlFile file;
    public final Model model = new Model();
    /** Things worth telling the user, e.g. assumed renamings. */
    public final List<String> notes = new ArrayList<>();

    final Map<String, Node> nodes = new LinkedHashMap<>();
    final Node repository;

    private final Map<Element, Node> byElement = new LinkedHashMap<>();
    private final Collection<Known> known;
    private final Model knownModel = new Model();

    public SysmlModel(SysmlFile file, Collection<Known> known) throws BridgeException {
        this.file = file;
        this.known = known;
        known.forEach(k -> knownModel.add(k.element()));
        final Element root = file.root.getOwnedMember().stream().filter(Package.class::isInstance).findFirst()
                .orElseThrow(() -> new BridgeException(file.name + " contains no package"));
        repository = new Node(root, Kind.REPOSITORY, null);
        byElement.put(root, repository);
        final List<Node> roots = new ArrayList<>();
        collectDefinitions((Namespace) root, roots);
        addRoots(roots);
        for (final Node node : List.copyOf(byElement.values())) {
            collectMembers((Namespace) node.element, node);
        }
        for (final Node node : List.copyOf(byElement.values())) {
            if (node.kind == Kind.SYSTEM || node.kind == Kind.DEPLOYMENT) {
                collectRelations((Namespace) node.element, node);
            }
        }
        for (final Node node : byElement.values()) {
            readAnnotations(node);
            readValues(node);
        }
        assignKeys();
        buildModel();
    }

    // ---------------------------------------------------------------------------- Finding elements

    private void collectDefinitions(Namespace container, List<Node> roots) throws BridgeException {
        for (final Element member : container.getOwnedMember()) {
            if (member instanceof Package nested) {
                collectDefinitions(nested, roots);
            } else if (member instanceof Type type && (member instanceof Definition || member instanceof Usage)) {
                final Library.Meaning meaning = meaningOf(type);
                final Kind kind = meaning == null ? null : meaning.kind();
                if (container instanceof Package && (kind == Kind.COMPONENT && type instanceof PartDefinition
                        || kind == Kind.INTERFACE && type instanceof PortDefinition
                        || kind == Kind.DATA_TYPE && type instanceof AttributeDefinition)) {
                    add(new Node(member, kind, repository));
                } else if (kind != null && kind.isRoot() && (type instanceof PartDefinition || type instanceof PartUsage)) {
                    roots.add(new Node(member, kind, null));
                } else if (kind == null && (type instanceof PartDefinition || isGroup(type))) {
                    collectDefinitions(type, roots);
                } else if (kind != null && kind.file != FileType.REPOSITORY && type instanceof Usage) {
                    notes.add(where(member) + meaning.kind().label() + " " + member.getDeclaredName() + " is not in a part typed by "
                            + Library.typeOf(Kind.rootOf(kind.file), null) + " and stays in SysML only");
                }
            }
        }
    }

    /** One system, one hardware architecture and one deployment per file. */
    private void addRoots(List<Node> candidates) throws BridgeException {
        for (final Kind kind : List.of(Kind.SYSTEM, Kind.ARCHITECTURE, Kind.DEPLOYMENT)) {
            List<Node> found = candidates.stream().filter(n -> n.kind == kind).toList();
            if (found.size() > 1) {
                // "part hardware : Hardware" only uses the definition that has the content.
                found = found.stream().filter(n -> !(n.element instanceof Usage) || !((Namespace) n.element).getOwnedMember().isEmpty()
                        || candidates.stream().noneMatch(d -> d.isDefinition() && supertypes((Type) n.element).contains(d.element)))
                        .toList();
            }
            if (found.size() > 1) {
                throw new BridgeException("Only one " + Library.typeOf(kind, null) + " per file is supported",
                        found.stream().map(n -> where(n.element) + n.name()).toList());
            }
            for (final Node node : found) {
                add(node);
            }
        }
    }

    private void collectMembers(Namespace container, Node owner) throws BridgeException {
        if (owner.kind == Kind.REPOSITORY || owner.kind == Kind.DATA_TYPE || owner.kind == Kind.DEPLOYMENT) {
            return;
        }
        if (container == owner.element && (owner.kind == Kind.INTERFACE || owner.kind == Kind.COMPONENT)) {
            refuseInheritance(owner);
        }
        for (final Element member : container.getOwnedMember()) {
            if (!(member instanceof Usage usage) || member instanceof MetadataUsage) {
                continue;
            }
            final Library.Meaning meaning = meaningOf(usage);
            if (owner.kind == Kind.INTERFACE && member.eClass() == SysMLPackage.eINSTANCE.getActionUsage()) {
                add(new Node(member, Kind.SIGNATURE, owner));
            } else if ((owner.kind == Kind.COMPONENT || owner.kind == Kind.SYSTEM) && member instanceof PortUsage port) {
                addRole(port, owner);
            } else if (owner.kind == Kind.SYSTEM && member instanceof PartUsage part && addAssembly(part, owner)) {
                noteMultiplicity(part);
            } else if (meaning != null && meaning.kind().owner == owner.kind && meaning.kind().file == FileType.HARDWARE) {
                final Node node = new Node(member, meaning.kind(), owner);
                add(node);
                noteMultiplicity(usage);
                collectMembers(usage, node);
            } else if (meaning == null && owner.kind.isRoot() && isGroup(member)) {
                collectMembers(usage, owner);
            }
        }
        if (container == owner.element && owner.kind.file == FileType.HARDWARE && container instanceof Usage) {
            noteInheritedMembers(owner);
        }
    }

    /** Grouping parts do not exist in Palladio and KAMP4AS; their content counts as that of the part around them. */
    private static boolean isGroup(Element element) {
        return element instanceof PartUsage && !(element instanceof ConnectorAsUsage);
    }

    private void refuseInheritance(Node node) throws BridgeException {
        for (final Specialization specialization : ((Type) node.element).getOwnedSpecialization()) {
            if (byElement.containsKey(specialization.getGeneral())) {
                throw new BridgeException("Inheritance between components or interfaces is not supported yet",
                        List.of(where(node.element) + node.name() + " specializes "
                                + specialization.getGeneral().getDeclaredName()));
            }
        }
    }

    private void noteMultiplicity(Usage usage) {
        if (usage.getOwnedMember().stream().anyMatch(m -> m.eClass().getName().startsWith("Multiplicity") && file.rangeOf(m) != null)) {
            notes.add(where(usage) + usage.getDeclaredName() + " is translated as one element in spite of its multiplicity");
        }
    }

    /** Ports and the like that a definition gives to all its usages have no element of their own. */
    private void noteInheritedMembers(Node node) {
        for (final Type type : supertypes((Type) node.element)) {
            if (!Library.contains(type.getQualifiedName()) && file.rangeOf(type) != null && !byElement.containsKey(type)) {
                for (final Element member : type.getOwnedMember()) {
                    final Library.Meaning meaning = member instanceof Usage usage ? meaningOf(usage) : null;
                    if (meaning != null && meaning.kind().owner == node.kind) {
                        notes.add(where(node.element) + meaning.kind().label() + " " + member.getDeclaredName() + " of " + node.name()
                                + " is inherited from " + type.getDeclaredName()
                                + " and not translated; declare it in " + node.name() + " itself");
                    }
                }
            }
        }
    }

    private void addRole(PortUsage port, Node owner) throws BridgeException {
        final FeatureTyping typing = onlyTyping(port);
        if (typing != null) {
            final boolean required = typing instanceof ConjugatedPortTyping;
            final Type type = required ? ((ConjugatedPortTyping) typing).getConjugatedPortDefinition().getOriginalPortDefinition()
                    : typing.getType();
            final Node used = byElement.get(type);
            if (used != null && used.kind == Kind.INTERFACE) {
                final Node role = new Node(port, owner.kind == Kind.SYSTEM ? Kind.SYSTEM_ROLE : Kind.ROLE, owner);
                role.raw.put("type", required ? "required" : "provided");
                role.raw.put("interface", used);
                role.sites.put("interface", new Site(null, typing, false));
                role.managed.add(typing);
                add(role);
                return;
            }
        }
        notes.add(where(port) + "port " + port.getDeclaredName() + " of " + owner.name()
                + " is not typed by an interface of this file and stays in SysML only");
    }

    private boolean addAssembly(PartUsage part, Node system) throws BridgeException {
        final FeatureTyping typing = onlyTyping(part);
        final Node component = typing == null ? null : byElement.get(typing.getType());
        if (component == null || component.kind != Kind.COMPONENT) {
            return false;
        }
        final Node assembly = new Node(part, Kind.ASSEMBLY, system);
        assembly.raw.put("component", component);
        assembly.sites.put("component", new Site(null, typing, false));
        assembly.managed.add(typing);
        add(assembly);
        return true;
    }

    /** The only typing that stands in the text, or {@code null}. */
    private FeatureTyping onlyTyping(Usage usage) {
        final List<FeatureTyping> typings = usage.getOwnedRelationship().stream().filter(FeatureTyping.class::isInstance)
                .map(FeatureTyping.class::cast).filter(t -> file.rangeOf(t) != null).toList();
        return typings.size() == 1 ? typings.get(0) : null;
    }

    private void add(Node node) throws BridgeException {
        if (!node.kind.isRelation() && (node.name() == null || node.name().isEmpty())) {
            throw new BridgeException("Elements need a name to be translated",
                    List.of(where(node.element) + node.kind.label() + " without name"));
        }
        byElement.put(node.element, node);
        if (node.owner != null) {
            node.owner.children.add(node);
        }
    }

    /** What the closest library type among the supertypes stands for, or {@code null}. */
    private static Library.Meaning meaningOf(Type type) {
        return supertypes(type).stream().map(t -> Library.meaningOf(t.getQualifiedName())).filter(Objects::nonNull).findFirst()
                .orElse(null);
    }

    /** All supertypes, the closest ones first. */
    private static Set<Type> supertypes(Type type) {
        final Set<Type> result = new LinkedHashSet<>();
        List<Type> level = List.of(type);
        while (!level.isEmpty()) {
            final List<Type> next = new ArrayList<>();
            for (final Type current : level) {
                for (final Specialization specialization : current.getOwnedSpecialization()) {
                    final Type general = specialization.getGeneral();
                    if (general != null && result.add(general)) {
                        next.add(general);
                    }
                }
            }
            level = next;
        }
        return result;
    }

    // ----------------------------------------------------------------------------------- Relations

    private void collectRelations(Namespace container, Node owner) throws BridgeException {
        for (final Element member : container.getOwnedMember()) {
            final boolean relevant = owner.kind == Kind.DEPLOYMENT ? member instanceof AllocationUsage
                    : member instanceof BindingConnectorAsUsage || member instanceof ConnectionUsage
                            && !(member instanceof AllocationUsage) && !(member instanceof FlowUsage);
            if (relevant) {
                addRelation((Usage) member, owner);
            } else if (isGroup(member) && !byElement.containsKey(member)) {
                collectRelations((Namespace) member, owner);
            }
        }
    }

    private void addRelation(Usage usage, Node owner) throws BridgeException {
        final List<ReferenceSubsetting> references = usage.getOwnedRelationship().stream()
                .filter(EndFeatureMembership.class::isInstance).flatMap(r -> r.getOwnedRelatedElement().stream())
                .flatMap(e -> e.getOwnedRelationship().stream()).filter(ReferenceSubsetting.class::isInstance)
                .map(ReferenceSubsetting.class::cast).filter(r -> file.rangeOf(r) != null).toList();
        final List<List<Node>> ends = references.stream().map(r -> pathOf(r.getReferencedFeature())).toList();
        Kind kind = null;
        if (ends.size() == 2 && !ends.get(0).isEmpty() && !ends.get(1).isEmpty()) {
            final Node first = last(ends.get(0));
            final Node second = last(ends.get(1));
            if (owner.kind == Kind.DEPLOYMENT) {
                kind = owner.kind.children().stream().filter(k -> k.features.get(0).target() == first.kind
                        && k.features.get(1).target() == second.kind).findFirst().orElse(null);
            } else {
                kind = connects(ends.get(0), ends.get(1)) || connects(ends.get(1), ends.get(0)) ? Kind.CONNECTOR : null;
            }
        }
        if (kind == null) {
            notes.add(where(usage) + "connection " + (usage.getDeclaredName() == null ? "" : usage.getDeclaredName() + " ")
                    + (owner.kind == Kind.DEPLOYMENT ? "does not allocate a component of the system to a node or a signature to a signal or service"
                            : "does not link a required and a provided port of the system's components") + " and stays in SysML only");
            return;
        }
        final Node node = new Node(usage, kind, owner);
        final boolean swapped = kind == Kind.CONNECTOR && !connects(ends.get(0), ends.get(1));
        for (int i = 0; i < 2; i++) {
            final String feature = kind.features.get(i).name();
            final int end = swapped ? 1 - i : i;
            node.raw.put(feature, kind == Kind.CONNECTOR ? ends.get(end) : List.of(last(ends.get(end))));
            node.sites.put(feature, new Site(null, references.get(end), false));
            node.managed.add(references.get(end));
        }
        add(node);
    }

    /** Assembly context and role, or the role of the system; for other things the last element counts. Empty if not mapped. */
    private List<Node> pathOf(Feature feature) {
        final List<Feature> chain = feature.getChainingFeature().isEmpty() ? List.of(feature) : feature.getChainingFeature();
        final Node last = byElement.get(chain.get(chain.size() - 1));
        if (last == null) {
            return List.of();
        }
        if (last.kind != Kind.ROLE) {
            return List.of(last);
        }
        final Node assembly = chain.size() < 2 ? null : byElement.get(chain.get(chain.size() - 2));
        return assembly == null || assembly.kind != Kind.ASSEMBLY ? List.of() : List.of(assembly, last);
    }

    private static Node last(List<Node> path) {
        return path.get(path.size() - 1);
    }

    /** Whether the connection leads from the requiring to the providing side. */
    private static boolean connects(List<Node> from, List<Node> to) {
        final Object fromType = last(from).raw.get("type");
        final Object toType = last(to).raw.get("type");
        if (fromType == null || toType == null) {
            return false;
        }
        if (from.size() == 1 || to.size() == 1) {
            // Delegation: both roles have the same direction.
            return from.size() + to.size() == 3 && fromType.equals(toType) && "provided".equals(fromType) == (from.size() == 1);
        }
        return "required".equals(fromType) && "provided".equals(toType);
    }

    // --------------------------------------------------------------------------------- Annotations

    private void readAnnotations(Node node) {
        for (final Relationship relationship : node.element.getOwnedRelationship()) {
            for (final Element annotation : relationship.getOwnedRelatedElement()) {
                if (annotation instanceof MetadataUsage metadata && metadata.getOwnedRelationship().stream()
                        .anyMatch(r -> r instanceof FeatureTyping t && t.getType() != null
                                && Library.PCM_ID.equals(t.getType().getQualifiedName()))) {
                    node.metadata = metadata;
                    node.metadataId = stringValue(metadata, "id");
                    node.metadataName = stringValue(metadata, "name");
                    node.managed.add(metadata);
                } else if (annotation instanceof TextualRepresentation text && Library.REST_LANGUAGE.equals(text.getLanguage())) {
                    node.rest = text;
                }
            }
        }
    }

    private static String stringValue(MetadataUsage metadata, String feature) {
        for (final Element member : metadata.getOwnedMember()) {
            if (member instanceof ReferenceUsage usage && feature.equals(usage.getName())) {
                for (final Relationship relationship : usage.getOwnedRelationship()) {
                    if (relationship instanceof FeatureValue value && value.getValue() instanceof LiteralString literal) {
                        return literal.getValue();
                    }
                }
            }
        }
        return null;
    }

    // -------------------------------------------------------------------------------------- Values

    private void readValues(Node node) throws BridgeException {
        if (node.kind == Kind.DATA_TYPE) {
            readDataType(node);
        } else if (node.kind == Kind.SIGNATURE) {
            readEntries(node, true);
        } else if (node.kind.file == FileType.HARDWARE) {
            final Library.Meaning meaning = meaningOf((Type) node.element);
            if (meaning.variant() != null) {
                node.raw.put("type", meaning.variant());
                final FeatureTyping typing = onlyTyping((Usage) node.element);
                if (typing != null && Library.contains(typing.getType().getQualifiedName())) {
                    node.sites.put("type", new Site(null, typing, false));
                    node.managed.add(typing);
                }
            }
            for (final var feature : node.kind.features) {
                if (feature.type() != edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature.Type.VARIANT) {
                    readFeature(node, feature);
                }
            }
        }
    }

    private void readFeature(Node node, edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature feature) throws BridgeException {
        Usage usage = featureIn((Type) node.element, feature.name());
        final boolean inherited = usage == null;
        if (inherited) {
            usage = supertypes((Type) node.element).stream().filter(t -> !Library.contains(t.getQualifiedName()))
                    .map(t -> featureIn(t, feature.name())).filter(Objects::nonNull).findFirst().orElse(null);
        }
        if (usage == null) {
            return;
        }
        final FeatureValue value = usage.getOwnedRelationship().stream().filter(FeatureValue.class::isInstance)
                .map(FeatureValue.class::cast).findFirst().orElse(null);
        node.sites.put(feature.name(), new Site(usage, value, inherited));
        if (!inherited) {
            node.managed.add(usage);
        }
        if (value == null) {
            return;
        }
        final String where = where(usage) + feature.name() + " of " + node.name();
        if (feature.isReference()) {
            final List<Node> targets = new ArrayList<>();
            for (final Feature target : references(value.getValue())) {
                final Node found = target == null ? null : byElement.get(target);
                if (found == null || found.kind != feature.target()) {
                    notes.add(where + " refers to " + (target == null ? "something" : target.getDeclaredName()) + " that is not a "
                            + feature.target().label() + " of the " + Kind.rootOf(feature.target().file).label()
                            + "; this stays in SysML only");
                } else {
                    targets.add(found);
                }
            }
            if (targets.size() > 1 && feature.type() == edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature.Type.REFERENCE) {
                throw new BridgeException("Only one value is possible", List.of(where + " has " + targets.size()));
            }
            if (!targets.isEmpty() || feature.name().equals("attachedNodes")) {
                node.raw.put(feature.name(), targets);
            }
            return;
        }
        final String text = scalar(value.getValue());
        try {
            if (text == null && !(value.getValue() instanceof NullExpression)) {
                notes.add(where + " is calculated and stays in SysML only");
            } else if (!feature.literals().isEmpty() && text != null && !feature.literals().contains(text)) {
                throw new IllegalArgumentException();
            } else {
                node.raw.put(feature.name(), feature.canonical(text));
            }
        } catch (IllegalArgumentException e) {
            throw new BridgeException("A value does not fit its type",
                    List.of(where + " is " + text + ", but has to be " + switch (feature.type()) {
                        case INTEGER -> "an integer";
                        case REAL -> "a number";
                        default -> "one of " + new TreeSet<>(feature.literals());
                    }));
        }
    }

    /** The feature itself, with or without {@code :>>}. */
    private static Usage featureIn(Type type, String name) {
        for (final Element member : type.getOwnedMember()) {
            if (member instanceof Usage usage && !(member instanceof MetadataUsage) && (name.equals(usage.getDeclaredName())
                    || usage.getDeclaredName() == null && usage.getOwnedRelationship().stream()
                            .anyMatch(r -> r instanceof Redefinition d && d.getRedefinedFeature() != null
                                    && name.equals(d.getRedefinedFeature().getName())))) {
                return usage;
            }
        }
        return null;
    }

    private static String scalar(Expression expression) {
        if (expression instanceof LiteralString literal) {
            return literal.getValue();
        } else if (expression instanceof LiteralInteger literal) {
            return Integer.toString(literal.getValue());
        } else if (expression instanceof LiteralRational literal) {
            return Double.toString(literal.getValue());
        } else if (expression instanceof LiteralBoolean literal) {
            return Boolean.toString(literal.isValue());
        } else if (expression instanceof FeatureReferenceExpression reference && reference.getReferent() != null) {
            return reference.getReferent().getDeclaredName();
        } else if (expression instanceof OperatorExpression operator && "-".equals(operator.getOperator())
                && operator.getArgument().size() == 1) {
            final String value = scalar(operator.getArgument().get(0));
            return value == null ? null : value.startsWith("-") ? value.substring(1) : "-" + value;
        }
        return null;
    }

    /** Elements of a list; {@code null} for those that are not simply a name or a path. */
    private static List<Feature> references(Expression expression) {
        if (expression instanceof FeatureChainExpression chain) {
            return Collections.singletonList(lastFeature(chain));
        } else if (expression instanceof FeatureReferenceExpression reference) {
            return Collections.singletonList(reference.getReferent());
        } else if (expression instanceof OperatorExpression operator && ",".equals(operator.getOperator())) {
            return operator.getArgument().stream().flatMap(o -> references(o).stream()).collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        }
        return expression instanceof NullExpression ? List.of() : Collections.singletonList(null);
    }

    private static Feature lastFeature(FeatureChainExpression expression) {
        Feature target = expression.getTargetFeature();
        if (target == null) {
            // Longer paths are stored as one feature that is a chain itself.
            target = expression.getOwnedRelationship().stream().flatMap(r -> r.getOwnedRelatedElement().stream())
                    .filter(f -> f instanceof Feature feature && !feature.getChainingFeature().isEmpty())
                    .map(Feature.class::cast).reduce((a, b) -> b).orElse(null);
        }
        return target == null || target.getChainingFeature().isEmpty() ? target
                : target.getChainingFeature().get(target.getChainingFeature().size() - 1);
    }

    // ---------------------------------------------------------------------------------- Data types

    private void readDataType(Node node) throws BridgeException {
        final Library.Meaning meaning = meaningOf((Type) node.element);
        node.raw.put("type", meaning.variant());
        final List<Node> parents = new ArrayList<>();
        for (final Specialization specialization : ((Type) node.element).getOwnedSpecialization()) {
            if (specialization instanceof Subclassification && file.rangeOf(specialization) != null) {
                final Node parent = byElement.get(specialization.getGeneral());
                if (parent != null && parent.kind == Kind.DATA_TYPE) {
                    parents.add(parent);
                    node.managed.add(specialization);
                } else if (Library.contains(specialization.getGeneral().getQualifiedName())) {
                    node.managed.add(specialization);
                }
            }
        }
        if ("CollectionDataType".equals(meaning.variant())) {
            if (!parents.isEmpty()) {
                throw new BridgeException("Inheritance between collection data types does not exist in Palladio",
                        List.of(where(node.element) + node.name()));
            }
            final Usage elements = featureIn((Type) node.element, Library.ELEMENTS);
            final FeatureTyping typing = elements == null ? null : onlyTyping(elements);
            final Object type = typing == null ? null : dataType(typing.getType());
            if (type == null) {
                notes.add(where(node.element) + "collection " + node.name()
                        + " has no type for its elements that Palladio knows, e.g. attribute :>> elements : Palladio::INT;");
            } else {
                node.raw.put("element", type);
                node.sites.put("element", new Site(elements, typing, false));
                node.managed.add(elements);
            }
        } else {
            if (!parents.isEmpty()) {
                node.raw.put("parents", parents);
            }
            readEntries(node, false);
        }
    }

    /** Name of a primitive type or the node of a data type; {@code null} if Palladio does not know the type. */
    private Object dataType(Type type) {
        final Node node = byElement.get(type);
        if (node != null) {
            return node.kind == Kind.DATA_TYPE ? node : null;
        }
        final String name = String.valueOf(type.getQualifiedName());
        return Typed.PRIMITIVES.stream().filter(p -> name.equals(Library.PALLADIO + "::" + p)).findFirst()
                .orElse(Library.SCALAR_VALUES.get(name));
    }

    private void readEntries(Node node, boolean parameters) {
        for (final Element member : ((Namespace) node.element).getOwnedMember()) {
            if (!(member instanceof Usage usage) || member instanceof MetadataUsage || member.getDeclaredName() == null
                    || file.rangeOf(member) == null || !(member instanceof ReferenceUsage || member instanceof ItemUsage
                            || member.eClass() == SysMLPackage.eINSTANCE.getAttributeUsage())) {
                continue;
            }
            final FeatureTyping typing = onlyTyping(usage);
            final Object type = typing == null ? null : dataType(typing.getType());
            if (type == null) {
                if (usage.getDirection() != null || !parameters) {
                    notes.add(where(usage) + usage.getDeclaredName() + " of " + node.name()
                            + " has no type that Palladio knows and stays in SysML only");
                }
                continue;
            }
            noteMultiplicity(usage);
            final FeatureDirectionKind direction = usage.getDirection();
            final String modifier = !parameters || direction == null ? Typed.NONE : direction.getLiteral();
            node.entries.add(new Entry(usage, typing, modifier, usage.getDeclaredName(), type));
            node.managed.add(typing);
        }
    }

    // ----------------------------------------------------------------------------- Assigning keys

    private void assignKeys() throws BridgeException {
        final Map<String, Node> used = new HashMap<>();
        for (final Node node : byElement.values()) {
            if (node.metadataId != null) {
                node.key = node.kind.file.prefix + node.metadataId;
                final Node other = used.putIfAbsent(node.key, node);
                if (other != null) {
                    throw new BridgeException("The same Palladio id is used twice. Remove @PcmId from the copy.", List.of(
                            where(other.element) + other.name(), where(node.element) + node.name()));
                }
            }
        }
        final Set<String> reserved = new HashSet<>(used.keySet());
        known.forEach(k -> reserved.add(k.element().key()));
        final List<Node> roots = byElement.values().stream().filter(n -> n.owner == null).toList();
        roots.forEach(root -> assign(List.of(root), reserved));
        // Relations are recognized by what they connect, so that has to have a key already.
        roots.forEach(root -> assignChildren(root, false, reserved));
        roots.forEach(root -> assignChildren(root, true, reserved));
    }

    private void assignChildren(Node owner, boolean relations, Set<String> reserved) {
        for (final Kind kind : owner.kind.children()) {
            if (kind.isRelation() == relations) {
                final List<Node> group = owner.children.stream().filter(n -> n.kind == kind).toList();
                assign(group, reserved);
                group.forEach(node -> assignChildren(node, relations, reserved));
            }
        }
    }

    /** Assigns keys to siblings of one kind: by name, then by an unambiguous renaming, else new ones. */
    private void assign(List<Node> siblings, Set<String> reserved) {
        if (siblings.isEmpty()) {
            return;
        }
        final Kind kind = siblings.get(0).kind;
        final String owner = siblings.get(0).owner == null ? null : siblings.get(0).owner.key;
        final List<Known> open = new ArrayList<>(known.stream().filter(k -> k.element().kind() == kind
                && (kind.isRoot() || Objects.equals(owner, k.element().owner()))
                && siblings.stream().noneMatch(n -> k.element().key().equals(n.key))).toList());
        for (final Node node : siblings) {
            match(node, open, k -> node.name() != null && node.element.getQualifiedName() != null
                    && node.element.getQualifiedName().equals(k.qualifiedName()));
        }
        for (final Node node : siblings) {
            match(node, open, k -> kind.isRoot() || node.name() != null && node.name().equals(k.sysmlName()));
        }
        if (kind.isRelation()) {
            for (final Node node : siblings) {
                match(node, open, k -> valuesOf(node).equals(k.element().values()));
            }
        }
        final List<Node> fresh = siblings.stream().filter(n -> n.key == null).toList();
        if (fresh.size() == 1 && open.size() == 1 && looksRenamed(fresh.get(0), open.get(0))) {
            if (!kind.isRelation()) {
                notes.add(where(fresh.get(0).element) + kind.label() + " " + fresh.get(0).name()
                        + " is treated as the renamed " + open.get(0).sysmlName());
            }
            fresh.get(0).key = open.get(0).element().key();
        } else if (!fresh.isEmpty() && !open.isEmpty() && !kind.isRelation()) {
            notes.add(open.stream().map(Known::sysmlName).toList() + " disappeared and "
                    + fresh.stream().map(Node::name).toList() + " appeared; they are treated as different elements. "
                    + "If one was renamed, keep its Palladio content by adding @Palladio::PcmId { id = \""
                    + open.get(0).element().id() + "\"; } to it");
        }
        for (final Node node : siblings) {
            if (node.key == null) {
                node.key = newKey(node, reserved);
            }
            reserved.add(node.key);
        }
    }

    private static void match(Node node, List<Known> open, Predicate<Known> condition) {
        if (node.key == null) {
            final List<Known> matches = open.stream().filter(condition).toList();
            if (matches.size() == 1 || !matches.isEmpty() && node.kind.isRelation()) {
                node.key = matches.get(0).element().key();
                open.remove(matches.get(0));
            }
        }
    }

    private boolean looksRenamed(Node node, Known candidate) {
        final Map<String, String> before = candidate.element().values();
        if (node.kind == Kind.SIGNATURE) {
            return true;
        }
        if (node.kind == Kind.ROLE || node.kind == Kind.SYSTEM_ROLE || node.kind == Kind.ASSEMBLY) {
            return valuesOf(node).equals(before);
        }
        if (node.kind.isRelation()) {
            return valuesOf(node).entrySet().stream().anyMatch(e -> e.getValue().equals(before.get(e.getKey())));
        }
        if (node.kind == Kind.NODE || node.kind == Kind.BUS) {
            return node.raw.get("type").equals(before.get("type"));
        }
        final Set<String> childrenBefore = new HashSet<>();
        known.stream().filter(k -> candidate.element().key().equals(k.element().owner())).forEach(k -> childrenBefore.add(k.sysmlName()));
        final Set<String> now = new HashSet<>(node.children.stream().map(Node::name).toList());
        return childrenBefore.isEmpty() ? now.isEmpty() : now.stream().anyMatch(childrenBefore::contains);
    }

    private static String newKey(Node node, Set<String> reserved) {
        final boolean role = node.kind == Kind.ROLE || node.kind == Kind.SYSTEM_ROLE;
        String id = newId(node.kind, newName(node), role ? node.owner.name() : null,
                role ? ((Node) node.raw.get("interface")).name() : null, "required".equals(node.raw.get("type")));
        final String file = node.kind.file.prefix;
        if (reserved.contains(file + id) && (role || node.kind == Kind.SIGNATURE)) {
            id = id.substring(0, id.indexOf('_') + 1) + Ids.clean(node.owner.name() + "_" + node.name());
        }
        return Ids.unique(file + id, reserved);
    }

    /**
     * The id of an element that says nothing about its id, if it is still free.
     *
     * @param owner         for roles the SysML name of the component
     * @param interfaceName for roles the SysML name of the interface
     */
    static String newId(Kind kind, String name, String owner, String interfaceName, boolean required) {
        if (kind.idPrefix == null) {
            return "arch";
        }
        if (interfaceName != null) {
            return (required ? "RR_" : kind.idPrefix) + Ids.clean(owner + "_" + interfaceName);
        }
        return name.startsWith(kind.idPrefix) ? Ids.clean(name) : kind.idPrefix + Ids.clean(name);
    }

    /** The name that a new id is made of. */
    private static String newName(Node node) {
        if (node.metadataName != null && node.kind.file != FileType.REPOSITORY) {
            return node.metadataName;
        }
        if (node.name() != null) {
            return node.name();
        }
        final List<String> ends = new ArrayList<>();
        for (final var feature : node.kind.features) {
            final Node end = (Node) ((List<?>) node.raw.get(feature.name())).get(0);
            ends.add((node.kind == Kind.ALLOCATION && end.kind == Kind.ASSEMBLY ? (Node) end.raw.get("component") : end).name());
        }
        return relationName(node.kind, ends);
    }

    /** @param ends SysML names of the component or assembly context and of the other end */
    static String relationName(Kind kind, List<String> ends) {
        return switch (kind) {
            case CONNECTOR -> ends.get(0) + "_" + ends.get(1);
            case ALLOCATION -> "A_" + ends.get(0) + "_" + ends.get(1);
            case SIGNAL_MAPPING -> "M_" + ends.get(1);
            case SERVICE_MAPPING -> "SM_" + ends.get(1);
            default -> throw new IllegalArgumentException(kind.name());
        };
    }

    // -------------------------------------------------------------------------- Building the model

    @SuppressWarnings("unchecked")
    private Map<String, String> valuesOf(Node node) {
        final Map<String, String> result = new HashMap<>();
        node.raw.forEach((feature, value) -> result.put(feature, value instanceof Node n ? n.key
                : value instanceof List<?> list ? String.join(" ", ((List<Node>) list).stream().map(n -> n.key).toList())
                : (String) value));
        if (node.kind == Kind.SIGNATURE || node.kind == Kind.DATA_TYPE) {
            final List<Typed> entries = new ArrayList<>();
            for (final Entry entry : node.entries) {
                final String type = entry.type instanceof Node n ? n.key : (String) entry.type;
                if (node.kind == Kind.SIGNATURE && entry.modifier.equals("out") && entry.name.equals(Typed.RESULT)) {
                    result.put("returns", type);
                } else {
                    entries.add(new Typed(entry.modifier, entry.name, type));
                }
            }
            result.put(node.kind == Kind.SIGNATURE ? "parameters" : "members", Typed.write(entries));
        }
        result.values().removeIf(Objects::isNull);
        return result;
    }

    private void buildModel() throws BridgeException {
        final Model content = new Model();
        for (final Node node : byElement.values()) {
            nodes.put(node.key, node);
            final String rest = node.rest == null ? null
                    : Rest.canonical(node.rest.getBody(), where(node.element) + node.name());
            content.add(new edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element(node.key, node.kind,
                    node.owner == null ? null : node.owner.key, "", valuesOf(node), rest));
        }
        // The usual name of a relation contains the names of other elements.
        final Model named = new Model();
        for (final boolean relations : new boolean[] { false, true }) {
            for (final var element : content.all()) {
                if (element.kind().isRelation() == relations) {
                    named.add(element.with(palladioName(nodes.get(element.key()), element, named), element.values(), element.rest()));
                }
            }
        }
        final Model result = new Model();
        content.all().forEach(e -> result.add(named.get(e.key())));
        result.withoutRedundantNodes(false).all().forEach(model::add);
    }

    private String palladioName(Node node, edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element element, Model named) {
        if (node.metadataName != null && (node.name() == null || Names.isDerived(node.name(), node.metadataName))) {
            return node.metadataName;
        }
        final Known before = known.stream().filter(k -> k.element().key().equals(node.key)
                && (node.name() == null || node.name().equals(k.sysmlName()))).findFirst().orElse(null);
        if (node.name() != null) {
            return before == null ? node.name() : before.element().name();
        }
        // A name that Palladio chose stays. A usual one follows the connected elements.
        return before == null || before.element().name().equals(Relations.usualName(before.element(), knownModel))
                ? Relations.usualName(element, named) : before.element().name();
    }

    /** What later runs need to recognize the elements of this file. */
    public List<Known> known() {
        return nodes.values().stream().map(n -> new Known(model.get(n.key), n.name(),
                n.name() == null ? null : n.element.getQualifiedName())).toList();
    }

    /** Keys and names that are known from an earlier run only; from the text alone the elements would get others. */
    public Set<String> keysMissingInText() throws BridgeException {
        final SysmlModel alone = new SysmlModel(file, List.of());
        final Set<String> result = new LinkedHashSet<>();
        byElement.forEach((element, node) -> {
            final Node other = alone.byElement.get(element);
            if (!node.key.equals(other.key) || !model.get(node.key).name().equals(alone.model.get(other.key).name())) {
                result.add(node.key);
            }
        });
        return result;
    }

    Node nodeOf(Element element) {
        return byElement.get(element);
    }

    /** Every file has a package. It only stands for a repository if there is something to store in it. */
    public boolean hasRepository() {
        return repository.metadata != null || repository.rest != null
                || repository.children.stream().anyMatch(n -> n.kind.file == FileType.REPOSITORY);
    }

    /** Whether a definition that types the element sets the feature, so that leaving it out does not mean the default. */
    boolean inheritsValue(Node node, String feature) {
        return supertypes((Type) node.element).stream().filter(t -> !Library.contains(t.getQualifiedName()))
                .map(t -> featureIn(t, feature)).anyMatch(Objects::nonNull);
    }

    // ------------------------------------------------------------------------------------- Reports

    /** Names of the outermost elements that have no counterpart in Palladio and KAMP4AS. */
    public List<String> unmapped() {
        final List<String> result = new ArrayList<>();
        collectUnmapped((Namespace) repository.element, result);
        return result;
    }

    private void collectUnmapped(Namespace parent, List<String> result) {
        final Node owner = byElement.get(parent);
        final Set<Element> known = new HashSet<>();
        if (owner != null) {
            owner.sites.values().forEach(s -> known.add(s.usage()));
            owner.entries.forEach(e -> known.add(e.usage()));
        }
        for (final Element member : parent.getOwnedMember()) {
            if (byElement.containsKey(member) || member instanceof Package
                    || isGroup(member) && containsMapped(member)) {
                collectUnmapped((Namespace) member, result);
            } else if ((member instanceof Definition || member instanceof Usage) && !(member instanceof MetadataUsage)
                    && file.rangeOf(member) != null && !known.contains(member) && !(member.getOwningRelationship() instanceof EndFeatureMembership)) {
                final String keyword = member.eClass().getName().replaceAll("(Usage|Definition)$", "")
                        .replaceAll("(?<=[a-z])(?=[A-Z])", " ").toLowerCase();
                result.add(keyword + " " + (member.getDeclaredName() == null ? "in line " + file.lineOf(member)
                        : member.getDeclaredName()));
            }
        }
    }

    private boolean containsMapped(Element element) {
        return SysmlWorkspace.elements(element).stream().anyMatch(byElement::containsKey);
    }

    // ---------------------------------------------------------------------------------- References

    /** What a name in the text stands for. */
    static List<Element> targets(SysmlFile.Reference reference) {
        final Object value = reference.context().eGet(reference.feature());
        final List<Element> result = new ArrayList<>();
        for (final Object target : value instanceof List<?> list ? list : Collections.singletonList(value)) {
            final Element element = target instanceof Membership membership ? membership.getMemberElement()
                    : target instanceof Element e ? e : null;
            if (element != null) {
                result.add(element instanceof ConjugatedPortDefinition conjugated ? conjugated.getOriginalPortDefinition()
                        : element);
            }
        }
        return result;
    }

    /** All references except those that the editor adapts itself. */
    List<SysmlFile.Reference> referencesByTheAuthor() {
        final Set<EObject> own = new HashSet<>();
        byElement.values().forEach(node -> node.managed.forEach(m -> own.addAll(SysmlWorkspace.elements(m))));
        return file.references.stream().filter(r -> !own.contains(r.context())).toList();
    }

    /**
     * References of the changed file that mean something else than in this one. Names may differ, as
     * long as they stand for the same element.
     */
    public List<String> redirectedReferences(SysmlModel changed) {
        final List<String> before = new ArrayList<>();
        referencesByTheAuthor().forEach(r -> targets(r).forEach(t -> before.add(identityOf(t))));
        final List<String> result = new ArrayList<>();
        for (final SysmlFile.Reference reference : changed.referencesByTheAuthor()) {
            for (final Element target : targets(reference)) {
                final String identity = changed.identityOf(target);
                if (!before.remove(identity) && !Library.contains(identity)) {
                    result.add(changed.file.name + ":" + changed.file.lineOf(reference.context()) + ": "
                            + String.join(", ", reference.names()) + " now stands for " + target.getQualifiedName());
                }
            }
        }
        return result;
    }

    /** The key, or the path from the closest element that has one. */
    private String identityOf(Element element) {
        final Node node = byElement.get(element);
        if (node != null) {
            return "#" + node.key;
        }
        final Element owner = element.getOwningNamespace();
        return (owner == null || owner.getDeclaredName() == null ? "" : identityOf(owner) + "::") + element.getDeclaredName();
    }

    String where(Element element) {
        return file.name + ":" + file.lineOf(element) + ": ";
    }
}
