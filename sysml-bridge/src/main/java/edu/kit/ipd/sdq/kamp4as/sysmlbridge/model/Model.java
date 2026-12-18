package edu.kit.ipd.sdq.kamp4as.sysmlbridge.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Predicate;

/** The mapped elements of one side, in document order. */
public final class Model {

    private static final String ATTACHED = "attachedNodes";

    private final Map<String, Element> elements = new LinkedHashMap<>();

    public Model() {
    }

    public Model(Collection<Element> elements) {
        elements.forEach(this::add);
    }

    public void add(Element element) {
        if (elements.putIfAbsent(element.key(), element) != null) {
            throw new IllegalArgumentException("Duplicate key " + element.key());
        }
    }

    public Element get(String key) {
        return elements.get(key);
    }

    public boolean contains(String key) {
        return elements.containsKey(key);
    }

    public Collection<Element> all() {
        return elements.values();
    }

    public Model filter(Predicate<Element> condition) {
        return new Model(all().stream().filter(condition).toList());
    }

    /** Root of a file, or {@code null}. */
    public Element root(FileType file) {
        return all().stream().filter(e -> e.kind() == Kind.rootOf(file)).findFirst().orElse(null);
    }

    /** Files that have a root element. */
    public Set<FileType> files() {
        final Set<FileType> result = EnumSet.noneOf(FileType.class);
        all().stream().filter(e -> e.kind().isRoot()).forEach(e -> result.add(e.kind().file));
        return result;
    }

    public List<Element> childrenOf(String owner) {
        return all().stream().filter(e -> Objects.equals(owner, e.owner())).toList();
    }

    public List<Element> childrenOf(String owner, Kind kind) {
        return all().stream().filter(e -> e.kind() == kind && Objects.equals(owner, e.owner())).toList();
    }

    /** What distinguishes two models, for messages. The order does not matter. */
    public List<String> differences(Model other) {
        final List<String> result = new ArrayList<>();
        for (final Element e : all()) {
            final Element o = other.get(e.key());
            if (!e.sameAs(o)) {
                result.add(path(e) + " (" + e.key() + ")" + (o == null ? " is missing" : " has different content: "
                        + (e.kind() != o.kind() || !Objects.equals(e.owner(), o.owner()) ? "place "
                                : !Objects.equals(e.name(), o.name()) ? "name " + e.name() + " / " + o.name()
                                : !e.values().equals(o.values()) ? e.values() + " / " + o.values()
                                : "Palladio-only content")));
            }
        }
        other.all().stream().filter(e -> !contains(e.key()))
                .forEach(e -> result.add(other.path(e) + " (" + e.key() + ") is additional"));
        return result;
    }

    /** Human-readable path such as {@code BrakeSW.obstacles}. */
    public String path(Element element) {
        final Element owner = element.owner() == null ? null : get(element.owner());
        return owner == null || owner.kind().isRoot() ? element.name() : path(owner) + "." + element.name();
    }

    /** Short description of what a value refers to, for messages. */
    public String describe(Feature feature, String value) {
        if (value == null) {
            return "nothing";
        }
        return switch (feature.type()) {
            case REFERENCE, REFERENCES, ROLE_PATH -> {
                final List<String> names = new ArrayList<>();
                for (final String key : value.split(" ")) {
                    names.add(contains(key) ? path(get(key)) : key);
                }
                yield String.join(feature.type() == Feature.Type.ROLE_PATH ? "." : ", ", names);
            }
            case DATA_TYPE -> contains(value) ? get(value).name() : value;
            case TYPED_LIST -> {
                final List<String> entries = new ArrayList<>();
                Typed.read(value).forEach(t -> entries.add(t.name() + " : " + (contains(t.type()) ? get(t.type()).name() : t.type())));
                yield "(" + String.join(", ", entries) + ")";
            }
            default -> value;
        };
    }

    // ------------------------------------------------------------------------- Nodes attached to a bus

    /*
     * Hardware models store the nodes of a bus twice: at the bus and at the ports. In the common model
     * the list at the bus is only set if it says something else than the ports.
     */

    /** @param missingMeansNone whether a bus without list has no nodes, as in hardware.xmi */
    public Model withoutRedundantNodes(boolean missingMeansNone) {
        final Model result = new Model();
        for (final Element element : all()) {
            if (element.kind() != Kind.BUS || element.value(ATTACHED) == null && !missingMeansNone) {
                result.add(element);
                continue;
            }
            final Set<String> fromPorts = nodesConnectedTo(element.key());
            final String value = element.value(ATTACHED);
            final Set<String> listed = new LinkedHashSet<>(value == null || value.isEmpty() ? List.of() : List.of(value.split(" ")));
            result.add(withNodes(element, listed.equals(fromPorts) ? null : String.join(" ", listed)));
        }
        return result;
    }

    /** The value for hardware.xmi. */
    public Element withAllNodes(Element bus) {
        final String listed = bus.value(ATTACHED);
        final String nodes = listed != null ? listed : String.join(" ", nodesConnectedTo(bus.key()));
        return withNodes(bus, nodes.isEmpty() ? null : nodes);
    }

    private static Element withNodes(Element bus, String nodes) {
        final Map<String, String> values = new TreeMap<>(bus.values());
        values.put(ATTACHED, nodes);
        return bus.with(bus.name(), values, bus.rest());
    }

    private Set<String> nodesConnectedTo(String bus) {
        final Set<String> result = new LinkedHashSet<>();
        all().stream().filter(e -> e.kind() == Kind.PORT && bus.equals(e.value("bus"))).forEach(e -> result.add(e.owner()));
        return result;
    }
}
