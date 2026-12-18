package edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.w3c.dom.Node;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.Bridge.Document;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.BridgeException;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.FileType;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Kind;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Model;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Typed;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.Schema.Container;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.Schema.Place;

/**
 * Reads the model files that belong together: PCM 5.2 repository and system, KAMP4AS hardware and
 * deployment.
 *
 * <p>What has no counterpart in SysML (behaviour, other component and role types ...) is kept as the
 * {@linkplain Element#rest() rest} of the element it belongs to. That includes elements of a mapped
 * kind whose references cannot be expressed, e.g. an assembly context with a composite component.</p>
 */
public final class ModelReader {

    private static final String PRIMITIVES = "pathmap://PCM_MODELS/PrimitiveTypes.repository#//@dataTypes__Repository.";
    /** EMF leaves out attributes that have their default value. */
    private static final String PCM_DEFAULT_NAME = "aName";

    /** An XML element of a mapped kind. */
    private static final class Item {
        final org.w3c.dom.Element node;
        final Kind kind;
        final String variant;
        final Item owner;
        final List<Item> children = new ArrayList<>();
        /** Optional references that cannot be expressed; they stay in the rest. */
        final Set<String> kept = new HashSet<>();
        String key;

        Item(org.w3c.dom.Element node, Kind kind, String variant, Item owner) {
            this.node = node;
            this.kind = kind;
            this.variant = variant;
            this.owner = owner;
        }

        String name() {
            return node.hasAttribute("entityName") ? node.getAttribute("entityName")
                    : kind.file == FileType.REPOSITORY || kind.file == FileType.SYSTEM ? PCM_DEFAULT_NAME : "";
        }
    }

    private final Map<FileType, Document> files;
    private final Map<FileType, org.w3c.dom.Element> roots = new EnumMap<>(FileType.class);
    private final Map<FileType, Map<String, org.w3c.dom.Element>> ids = new EnumMap<>(FileType.class);
    private final Map<org.w3c.dom.Element, Item> items = new IdentityHashMap<>();
    private final List<Item> ordered = new ArrayList<>();

    private ModelReader(Map<FileType, Document> files) {
        this.files = files;
    }

    /**
     * @param known elements of an earlier run, to recognize those that have no id
     */
    public static Model read(Map<FileType, Document> files, Collection<Element> known) throws BridgeException {
        return new ModelReader(files).read(known);
    }

    private Model read(Collection<Element> known) throws BridgeException {
        for (final Map.Entry<FileType, Document> file : files.entrySet()) {
            final org.w3c.dom.Element root = parse(file.getKey(), file.getValue());
            roots.put(file.getKey(), root);
            final Map<String, org.w3c.dom.Element> index = new HashMap<>();
            collectIds(root, index);
            ids.put(file.getKey(), index);
            final Item item = new Item(root, Kind.rootOf(file.getKey()), null, null);
            register(item);
            collect(item);
        }
        // An element that refers to one that is not mapped cannot be mapped either, and so on.
        while (items.values().removeIf(item -> item.owner != null && !items.containsKey(item.owner.node) || !isComplete(item))) {
            // repeat until nothing changes
        }
        ordered.removeIf(item -> !items.containsKey(item.node));
        ordered.forEach(item -> item.children.removeIf(child -> !items.containsKey(child.node)));
        assignKeys(known);

        final Map<Item, Map<String, String>> values = new LinkedHashMap<>();
        ordered.forEach(item -> values.put(item, valuesOf(item)));
        ordered.forEach(item -> item.node.setAttribute("id", item.key.substring(item.kind.file.prefix.length())));
        roots.values().forEach(Positions::makeStable);
        final Model model = new Model();
        for (final Item item : ordered) {
            model.add(new Element(item.key, item.kind, item.owner == null ? null : item.owner.key, item.name(),
                    values.get(item), restOf(item)));
        }
        return model.withoutRedundantNodes(true);
    }

    private static org.w3c.dom.Element parse(FileType type, Document file) throws BridgeException {
        final org.w3c.dom.Element root;
        try {
            root = Xml.parse(file.text());
        } catch (Exception e) {
            throw new BridgeException(file.name() + " is not readable XML: " + e.getMessage());
        }
        final Schema.Type expected = Schema.rootType(type);
        if (!expected.name().equals(root.getLocalName()) || !expected.namespace().equals(root.getNamespaceURI())) {
            final String namespace = String.valueOf(root.getNamespaceURI());
            throw new BridgeException(file.name() + " is not a " + switch (type) {
                case REPOSITORY -> "PCM 5.2 repository";
                case SYSTEM -> "PCM 5.2 system";
                case HARDWARE -> "KAMP4AS hardware model";
                case DEPLOYMENT -> "KAMP4AS deployment model";
            }, List.of("found " + root.getLocalName() + " in " + namespace,
                    namespace.contains("PalladioComponentModel") ? "open and save it once in a current Palladio to migrate it"
                            : Xml.XMI.equals(namespace) ? "models with applied profiles (xmi:XMI as root element) are not supported yet"
                            : "expected " + expected.name() + " in " + expected.namespace()));
        }
        final List<String> problems = Metamodels.get().problems(file.text(), file.name());
        if (!problems.isEmpty()) {
            throw new BridgeException(file.name() + " is not a valid model", problems);
        }
        return root;
    }

    private static void collectIds(org.w3c.dom.Element node, Map<String, org.w3c.dom.Element> index) {
        if (!node.getAttribute("id").isEmpty()) {
            index.putIfAbsent(node.getAttribute("id"), node);
        }
        Xml.children(node).forEach(child -> collectIds(child, index));
    }

    // ------------------------------------------------------------------------------- Finding elements

    private void register(Item item) {
        items.put(item.node, item);
        ordered.add(item);
        if (item.owner != null) {
            item.owner.children.add(item);
        }
    }

    private void collect(Item owner) {
        for (final Place place : Schema.placesIn(owner.kind)) {
            for (final org.w3c.dom.Element holder : holders(owner.node, place)) {
                for (final org.w3c.dom.Element child : Xml.children(holder, place.list())) {
                    final String variant = variantOf(child, place);
                    if (variant != null) {
                        final Item item = new Item(child, place.kind(), variant.isEmpty() ? null : variant, owner);
                        register(item);
                        collect(item);
                    }
                }
            }
        }
    }

    private static List<org.w3c.dom.Element> holders(org.w3c.dom.Element owner, Place place) {
        return place.container() == null ? List.of(owner) : Xml.children(owner, place.container());
    }

    /** Variant of an element, "" if its kind has none, {@code null} if its class is not mapped. */
    private static String variantOf(org.w3c.dom.Element node, Place place) {
        final String[] type = Xml.type(node);
        if (type == null) {
            return Schema.needsType(place.kind()) ? null : "";
        }
        final List<String> variants = new ArrayList<>();
        if (place.variant() != null) {
            variants.add(place.variant());
        } else if (place.kind() == Kind.CONNECTOR) {
            Schema.CONNECTORS.forEach(c -> variants.add(c.name()));
        } else if (place.kind().feature("type") != null) {
            variants.addAll(place.kind().feature("type").literals());
        } else {
            variants.add("");
        }
        return variants.stream().filter(v -> Schema.type(place.kind(), v).equals(new Schema.Type(type[0], type[1])))
                .findFirst().orElse(null);
    }

    // ------------------------------------------------------------------------------------ References

    /** Targets of a reference; unmapped ones and those in other files are {@code null}. */
    private List<Item> targets(Item item, String reference) {
        final List<Item> result = new ArrayList<>();
        final String value = item.node.getAttribute(reference).trim();
        if (!value.isEmpty()) {
            for (final String token : value.split("\\s+")) {
                result.add(items.get(find(item.kind.file, token)));
            }
        }
        for (final org.w3c.dom.Element child : Xml.children(item.node, reference)) {
            result.add(items.get(find(item.kind.file, child.getAttribute("href"))));
        }
        return result;
    }

    private org.w3c.dom.Element find(FileType from, String reference) {
        final int hash = reference.lastIndexOf('#');
        FileType file = from;
        if (hash > 0) {
            final String path = reference.substring(0, hash);
            final String name = URLDecoder.decode(path.substring(path.lastIndexOf('/') + 1), StandardCharsets.UTF_8);
            file = files.keySet().stream().filter(f -> files.get(f).name().equals(name)).findFirst().orElse(null);
        }
        if (file == null) {
            return null;
        }
        final String fragment = reference.substring(hash + 1);
        return fragment.startsWith("/") ? Positions.find(roots.get(file), fragment) : ids.get(file).get(fragment);
    }

    /** Whether everything that the kind cannot do without is there and mapped. */
    private boolean isComplete(Item item) {
        item.kept.clear();
        for (final Feature feature : item.kind.features) {
            final String name = Schema.xmlName(item.kind, feature, item.variant);
            switch (feature.type()) {
                case REFERENCE, REFERENCES -> {
                    final List<Item> targets = targets(item, name);
                    final boolean usable = targets.stream().allMatch(t -> t != null && t.kind == feature.target());
                    if (item.kind.file != FileType.HARDWARE && feature.type() == Feature.Type.REFERENCE
                            && (targets.size() != 1 || !usable)) {
                        return false;
                    }
                    if (!usable) {
                        item.kept.add(name);
                    }
                }
                case ROLE_PATH -> {
                    if (rolePath(item, feature) == null) {
                        return false;
                    }
                }
                case DATA_TYPE -> {
                    if (has(item, name) && dataType(item.kind, item.node, name) == null) {
                        item.kept.add(name);
                    }
                }
                case TYPED_LIST -> {
                    if (typedList(item, feature) == null) {
                        item.kept.add(feature.name().equals("parameters") ? Schema.PARAMETERS : Schema.INNER_DECLARATIONS);
                    }
                }
                default -> { }
            }
        }
        // A collection without a usable element type would say less in SysML than its Palladio content does.
        return item.kind != Kind.DATA_TYPE || !"CollectionDataType".equals(item.variant) || item.kept.isEmpty();
    }

    private static boolean has(Item item, String name) {
        return item.node.hasAttribute(name) || !Xml.children(item.node, name).isEmpty();
    }

    private List<Item> rolePath(Item connector, Feature feature) {
        final Schema.ConnectorType type = Schema.CONNECTORS.stream().filter(c -> c.name().equals(connector.variant)).findFirst()
                .orElseThrow();
        final List<String> references = feature.name().equals("from") ? type.from() : type.to();
        final List<Item> path = new ArrayList<>();
        for (final String reference : references) {
            final List<Item> targets = targets(connector, reference);
            if (targets.size() != 1 || targets.get(0) == null) {
                return null;
            }
            path.add(targets.get(0));
        }
        if (path.size() == 1) {
            return path.get(0).kind == Kind.SYSTEM_ROLE ? path : null;
        }
        // The role has to belong to the component of the assembly context, or there is no such path in SysML.
        return path.get(0).kind == Kind.ASSEMBLY && path.get(1).kind == Kind.ROLE
                && targets(path.get(0), "encapsulatedComponent__AssemblyContext").contains(path.get(1).owner) ? path : null;
    }

    /** Primitive name or the item of a data type; {@code null} if it cannot be expressed. */
    private Object dataType(Kind kind, org.w3c.dom.Element node, String name) {
        final List<org.w3c.dom.Element> links = Xml.children(node, name);
        final String reference = links.size() == 1 ? links.get(0).getAttribute("href") : node.getAttribute(name);
        if (reference.startsWith(PRIMITIVES)) {
            final String index = reference.substring(PRIMITIVES.length());
            return index.matches("[0-6]") ? Typed.PRIMITIVES.get(Integer.parseInt(index)) : null;
        }
        final Item item = reference.isEmpty() ? null : items.get(find(kind.file, reference));
        return item != null && item.kind == Kind.DATA_TYPE ? item : null;
    }

    /** Parameters or members, or {@code null} if they cannot be expressed. Types are still items. */
    private List<Map.Entry<Typed, Object>> typedList(Item item, Feature feature) {
        final boolean parameters = feature.name().equals("parameters");
        final String list = parameters ? Schema.PARAMETERS : Schema.INNER_DECLARATIONS;
        final String name = parameters ? "parameterName" : "entityName";
        final String reference = parameters ? "dataType__Parameter" : "datatype_InnerDeclaration";
        final Set<String> allowed = Set.of(name, reference, "modifier__Parameter");
        final List<Map.Entry<Typed, Object>> result = new ArrayList<>();
        for (final org.w3c.dom.Element child : Xml.children(item.node, list)) {
            final Object type = dataType(item.kind, child, reference);
            for (int i = 0; i < child.getAttributes().getLength(); i++) {
                if (!allowed.contains(child.getAttributes().item(i).getNodeName())) {
                    return null;
                }
            }
            if (type == null || Xml.children(child).stream().anyMatch(c -> !c.getLocalName().equals(reference))) {
                return null;
            }
            final String modifier = child.getAttribute("modifier__Parameter");
            result.add(Map.entry(new Typed(modifier.isEmpty() ? Typed.NONE : modifier,
                    child.hasAttribute(name) || parameters ? child.getAttribute(name) : PCM_DEFAULT_NAME, ""), type));
        }
        return Typed.haveUsableNames(result.stream().map(Map.Entry::getKey).toList()) ? result : null;
    }

    // ------------------------------------------------------------------------------------------ Keys

    private void assignKeys(Collection<Element> known) throws BridgeException {
        final Set<String> used = new HashSet<>();
        known.forEach(e -> used.add(e.key()));
        for (final Item item : ordered) {
            final String id = item.node.getAttribute("id");
            if (!id.isEmpty()) {
                item.key = item.kind.file.prefix + id;
                if (items.values().stream().anyMatch(other -> other != item && item.key.equals(other.key))) {
                    throw new BridgeException(files.get(item.kind.file).name() + " uses the id " + id + " twice");
                }
                used.add(item.key);
            }
        }
        for (final Item root : ordered.stream().filter(i -> i.owner == null).toList()) {
            assignKeys(List.of(root), null, known, used);
        }
    }

    /**
     * Elements without an id are recognized by their name, by the ids of their children or, if only
     * names changed, by their order.
     */
    private static void assignKeys(List<Item> siblings, String owner, Collection<Element> known, Set<String> used) {
        for (final Kind kind : siblings.stream().map(i -> i.kind).distinct().toList()) {
            final List<Item> open = new ArrayList<>(siblings.stream().filter(i -> i.kind == kind && i.key == null).toList());
            if (open.isEmpty()) {
                continue;
            }
            final List<Element> candidates = new ArrayList<>(known.stream().filter(e -> e.kind() == kind && !e.hasId()
                    && (owner == null || owner.equals(e.owner()))).toList());
            for (final Item item : List.copyOf(open)) {
                candidates.stream().filter(e -> e.name().equals(item.name())).findFirst().ifPresent(e -> {
                    item.key = e.key();
                    candidates.remove(e);
                    open.remove(item);
                });
            }
            for (final Item item : List.copyOf(open)) {
                candidates.stream().filter(e -> item.children.stream().anyMatch(c -> c.key != null && known.stream()
                        .anyMatch(k -> k.key().equals(c.key) && e.key().equals(k.owner())))).findFirst().ifPresent(e -> {
                            item.key = e.key();
                            candidates.remove(e);
                            open.remove(item);
                        });
            }
            if (open.size() == candidates.size()) {
                for (int i = open.size() - 1; i >= 0; i--) {
                    if (java.util.Objects.equals(open.get(i).variant, candidates.get(i).value("type"))) {
                        open.remove(i).key = candidates.get(i).key();
                    }
                }
            }
            for (final Item item : open) {
                item.key = Ids.unique(item.kind.file.prefix + Element.NO_ID + Ids.clean(item.name()), used);
                used.add(item.key);
            }
        }
        siblings.forEach(item -> assignKeys(item.children, item.key, known, used));
    }

    // --------------------------------------------------------------------------------------- Content

    private Map<String, String> valuesOf(Item item) {
        final Map<String, String> result = new HashMap<>();
        for (final Feature feature : item.kind.features) {
            final String name = Schema.xmlName(item.kind, feature, item.variant);
            final String value = switch (feature.type()) {
                case VARIANT -> item.variant;
                case REFERENCE, REFERENCES -> item.kept.contains(name) ? null : keys(targets(item, name));
                case ROLE_PATH -> keys(rolePath(item, feature));
                case DATA_TYPE -> item.kept.contains(name) || !has(item, name) ? null : key(dataType(item.kind, item.node, name));
                case TYPED_LIST -> {
                    final List<Map.Entry<Typed, Object>> list = typedList(item, feature);
                    yield list == null ? null : Typed.write(list.stream()
                            .map(e -> new Typed(e.getKey().modifier(), e.getKey().name(), key(e.getValue()))).toList());
                }
                default -> item.node.hasAttribute(name) ? feature.canonical(item.node.getAttribute(name)) : null;
            };
            result.put(feature.name(), value);
        }
        return result;
    }

    private static String keys(List<Item> targets) {
        return targets.isEmpty() ? null : String.join(" ", targets.stream().map(t -> t.key).toList());
    }

    private static String key(Object dataType) {
        return dataType instanceof Item item ? item.key : (String) dataType;
    }

    private String restOf(Item item) {
        final Set<String> consumed = new HashSet<>(Schema.consumedNames(item.kind, item.variant));
        consumed.removeAll(item.kept);
        final org.w3c.dom.Element attributes = withoutAttributes(item.node, consumed);
        if (item.kind == Kind.PORT && List.of(item.owner.node.getAttribute("id"),
                Positions.STABLE + item.owner.node.getAttribute("id")).contains(attributes.getAttribute("node"))) {
            attributes.removeAttribute("node");
        }
        final List<org.w3c.dom.Element> children = new ArrayList<>();
        final Map<String, String> lastMapped = new HashMap<>();
        for (final org.w3c.dom.Element child : Xml.children(item.node)) {
            final String name = child.getLocalName();
            final Container container = item.kind == Kind.ARCHITECTURE ? Schema.container(name) : null;
            if (container != null) {
                final org.w3c.dom.Element rest = containerRest(child, container);
                if (rest != null) {
                    // It needs the namespaces of the document while it is written.
                    item.node.appendChild(rest);
                    children.add(rest);
                }
            } else if (items.containsKey(child)) {
                lastMapped.put(name, items.get(child).key.substring(item.kind.file.prefix.length()));
            } else if (!consumed.contains(name)) {
                anchor(child, lastMapped.get(name));
                children.add(child);
            }
        }
        // The writer starts with the lists that hold mapped elements.
        final List<String> lists = Schema.placesIn(item.kind).stream().map(Place::list).toList();
        children.sort(Comparator.comparingInt(c -> lists.contains(c.getLocalName()) ? lists.indexOf(c.getLocalName()) : lists.size()));
        final String result = Rest.of(attributes, children);
        children.stream().filter(c -> Schema.container(c.getLocalName()) != null).forEach(item.node::removeChild);
        return result;
    }

    private static org.w3c.dom.Element withoutAttributes(org.w3c.dom.Element node, Set<String> names) {
        final org.w3c.dom.Element result = (org.w3c.dom.Element) node.cloneNode(false);
        result.removeAttribute("id");
        result.removeAttribute("entityName");
        names.forEach(result::removeAttribute);
        result.removeAttributeNS(Xml.XMI, "version");
        result.removeAttributeNS(Xml.XSI, "type");
        return result;
    }

    private static void anchor(org.w3c.dom.Element child, String after) {
        if (after != null) {
            child.setAttributeNS(Xml.REST, "bridge:" + Rest.AFTER, after);
        }
    }

    /** What is special about a container, or {@code null} if it looks as KAMP4AS creates it. */
    private org.w3c.dom.Element containerRest(org.w3c.dom.Element node, Container container) {
        final org.w3c.dom.Element result = (org.w3c.dom.Element) node.cloneNode(false);
        final Map<String, String> lastMapped = new HashMap<>();
        boolean hasMapped = false;
        for (final org.w3c.dom.Element child : Xml.children(node)) {
            if (items.containsKey(child)) {
                hasMapped = true;
                lastMapped.put(child.getLocalName(), items.get(child).key.substring(FileType.HARDWARE.prefix.length()));
            } else {
                anchor(child, lastMapped.get(child.getLocalName()));
                result.appendChild(child.cloneNode(true));
            }
        }
        final boolean usual = container.id().equals(node.getAttribute("id"))
                && container.entityName().equals(node.getAttribute("entityName")) && hasOnly(node, Set.of("id", "entityName"));
        return usual && result.getFirstChild() == null && (hasMapped || container.mandatory()) ? null : result;
    }

    private static boolean hasOnly(org.w3c.dom.Element node, Set<String> attributes) {
        for (int i = 0; i < node.getAttributes().getLength(); i++) {
            final Node attribute = node.getAttributes().item(i);
            if (!attributes.contains(attribute.getNodeName())) {
                return false;
            }
        }
        return true;
    }
}
