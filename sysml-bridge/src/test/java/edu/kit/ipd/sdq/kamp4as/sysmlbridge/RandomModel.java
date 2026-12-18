package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.FileType;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Kind;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Model;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Typed;

/** A model that changes at random but always stays valid. Covers all kinds and all their features. */
final class RandomModel {

    /** Names that are awkward in XML or SysML, that clash with each other or with names of the libraries. */
    private static final String[] NAMES = { "Brake", "Brake", "brake", "a b", "1st", "state", "Größe", "x.y", "x::y", "<&>\"", "it's",
            "back\\slash", "~tilde", "port", "self", "start", "BasicComponent", "ECU", "bus", "path", "Signal", "*/ end", "", "aName",
            "Repo", "-", "// note", "line\nbreak", "Brake_2", "🚗", "Real", "inner", "done", "service", "System", "asil", "result",
            // Not used at the start, because adding OWN would then change what existing names mean.
            "Uses", "ScalarValues" };
    private static final int RESERVED = 2;
    private static final Set<String> FIXED = Set.of("Fixed", "IFixed");

    private final Random random;
    private final Set<String> keep = new HashSet<>();
    private List<Element> elements = new ArrayList<>();
    private int counter;

    RandomModel(Random random) {
        this.random = random;
        elements.add(new Element("R", Kind.REPOSITORY, null, "Repo", Map.of(), null));
        for (final FileType file : List.of(FileType.SYSTEM, FileType.HARDWARE, FileType.DEPLOYMENT)) {
            if (random.nextInt(5) > 0) {
                elements.add(new Element(file.prefix + (file == FileType.DEPLOYMENT ? Element.NO_ID + "Root" : "R" + file.ordinal()),
                        Kind.rootOf(file), null, "Root", Map.of(), null));
            }
        }
    }

    Model model() {
        return new Model(elements).withoutRedundantNodes(false);
    }

    /** Continues with a model that was written and read again. */
    void read(Model model) {
        elements = new ArrayList<>(model.all());
        if (!keep.stream().allMatch(model::contains)) {
            // Written in SysML, they have got new ids.
            keep.clear();
            elements.stream().filter(e -> FIXED.contains(e.name())).forEach(e -> keep.add(e.key()));
        }
    }

    /** Elements for content that only SysML has to refer to. */
    void addFixed() {
        elements.add(new Element("_component", Kind.COMPONENT, "R", "Fixed", Map.of(), null));
        elements.add(new Element("_interface", Kind.INTERFACE, "R", "IFixed", Map.of(), null));
        keep.addAll(List.of("_component", "_interface"));
    }

    void change(int steps) {
        for (int i = 0; i < steps; i++) {
            final int action = random.nextInt(8);
            if (action < 4) {
                add();
                continue;
            }
            final int index = random.nextInt(elements.size());
            final Element old = elements.get(index);
            if (action == 4) {
                elements.set(index, old.with(name(), old.values(), old.rest()));
            } else if (action < 7) {
                final Map<String, String> values = values(old.kind(), old.owner(), old.key());
                if (values != null) {
                    elements.set(index, old.with(old.name(), values, old.rest()));
                    removeInvalid();
                }
            } else if (!old.kind().isRoot() && !keep.contains(old.key()) && keep.stream().noneMatch(k -> k.equals(old.owner()))) {
                elements.remove(index);
                removeInvalid();
            }
        }
    }

    private void add() {
        final List<Kind> kinds = List.of(Kind.values()).stream().filter(k -> !k.isRoot()
                && elements.stream().anyMatch(e -> e.kind() == k.owner)).toList();
        final Kind kind = pick(kinds);
        final String owner = pick(of(kind.owner)).key();
        final Map<String, String> values = values(kind, owner, null);
        if (values != null) {
            final boolean withoutId = kind.file == FileType.DEPLOYMENT || kind.file == FileType.HARDWARE && random.nextInt(4) == 0;
            elements.add(new Element(kind.file.prefix + (withoutId ? Element.NO_ID : "_") + counter++, kind, owner, name(), values, null));
        }
    }

    private String name() {
        return NAMES[random.nextInt(NAMES.length - (keep.isEmpty() ? RESERVED : 0))];
    }

    // ---------------------------------------------------------------------------------------- Values

    /** Random values that fit together, or {@code null} if the model has nothing to refer to. */
    private Map<String, String> values(Kind kind, String owner, String self) {
        final Map<String, String> result = new HashMap<>();
        final Element before = elements.stream().filter(e -> e.key().equals(self)).findFirst().orElse(null);
        if (kind == Kind.CONNECTOR) {
            return connection();
        }
        for (final Feature feature : kind.features) {
            final boolean keepsValue = before != null && random.nextInt(3) > 0
                    && (kind != Kind.DATA_TYPE || feature.type() == Feature.Type.VARIANT);
            final String value = keepsValue ? before.value(feature.name()) : value(kind, feature, result.get("type"), self);
            result.put(feature.name(), value);
            if (feature.type() == Feature.Type.VARIANT && before != null && (kind == Kind.DATA_TYPE || kind == Kind.NODE && isUsed(self))) {
                result.put(feature.name(), before.value(feature.name()));
            }
            if (value == null && feature.type() == Feature.Type.REFERENCE && kind.file != FileType.HARDWARE) {
                return null;
            }
        }
        result.keySet().removeIf(f -> !fits(kind, f, result.get("type")));
        result.values().removeIf(Objects::isNull);
        return result;
    }

    private String value(Kind kind, Feature feature, String variant, String self) {
        final boolean none = random.nextInt(3) == 0;
        return switch (feature.type()) {
            case VARIANT, ENUM -> none && feature.type() == Feature.Type.ENUM ? null
                    : feature.canonical(pick(feature.literals().stream().sorted().toList()));
            case TEXT -> none ? null : name();
            case INTEGER -> none ? null : feature.canonical("" + (random.nextInt(100) - 10));
            case REAL -> none ? null : feature.canonical("" + pick(List.of(0.5, 1e7, -3.25, 2e-9, 1.5e18, 12.0, 100.0)));
            case BOOLEAN -> none ? null : feature.canonical("" + random.nextBoolean());
            case REFERENCE -> {
                final List<Element> targets = of(feature.target());
                yield targets.isEmpty() || none && kind.file == FileType.HARDWARE ? null : pick(targets).key();
            }
            case REFERENCES -> {
                final List<String> targets = new ArrayList<>(of(feature.target()).stream()
                        .filter(e -> !feature.name().equals("managedEcus") || "ECU".equals(e.value("type")))
                        .filter(e -> kind != Kind.DATA_TYPE || "CompositeDataType".equals(e.value("type")) && comesBefore(e, self))
                        .map(Element::key).filter(k -> random.nextInt(3) == 0).toList());
                yield targets.isEmpty() ? null : String.join(" ", targets);
            }
            case DATA_TYPE -> none ? null : dataType(self);
            case TYPED_LIST -> {
                final List<Typed> list = new ArrayList<>();
                final Set<String> names = new HashSet<>(Set.of("", "~tilde", "result"));
                for (int i = random.nextInt(4); i > 0; i--) {
                    final String name = name();
                    if (names.add(name)) {
                        list.add(new Typed(kind == Kind.DATA_TYPE ? Typed.NONE : pick(List.of("none", "in", "out", "inout")), name, dataType(self)));
                    }
                }
                yield Typed.write(list);
            }
            case ROLE_PATH -> throw new IllegalStateException();
        };
    }

    private String dataType(String self) {
        final List<Element> types = of(Kind.DATA_TYPE).stream().filter(e -> comesBefore(e, self)).toList();
        return types.isEmpty() || random.nextBoolean() ? pick(Typed.PRIMITIVES) : pick(types).key();
    }

    /** Keeps data types free of cycles. */
    private boolean comesBefore(Element type, String self) {
        final List<String> keys = elements.stream().map(Element::key).toList();
        return self == null || !keys.contains(self) || keys.indexOf(type.key()) < keys.indexOf(self);
    }

    private static boolean fits(Kind kind, String feature, String variant) {
        if (kind == Kind.DATA_TYPE) {
            return feature.equals("type") || feature.equals("element") == "CollectionDataType".equals(variant);
        }
        if (kind != Kind.NODE) {
            return true;
        }
        return switch (feature) {
            case "cpuCapacity", "memoryCapacity" -> "ECU".equals(variant);
            case "domain", "managedEcus" -> "DCU".equals(variant);
            case "sensorType", "dataRateBitsPerSecond" -> "Sensor".equals(variant);
            case "actuatorType" -> "Actuator".equals(variant);
            default -> true;
        };
    }

    private Map<String, String> connection() {
        final List<String> requiring = new ArrayList<>();
        final List<String> providing = new ArrayList<>();
        for (final Element assembly : of(Kind.ASSEMBLY)) {
            for (final Element role : of(Kind.ROLE)) {
                if (role.owner().equals(assembly.value("component"))) {
                    (role.isRequired() ? requiring : providing).add(assembly.key() + " " + role.key());
                }
            }
        }
        for (final Element role : of(Kind.SYSTEM_ROLE)) {
            if (role.isRequired() && !requiring.isEmpty() && random.nextInt(3) == 0) {
                return Map.of("from", pick(requiring), "to", role.key());
            } else if (!role.isRequired() && !providing.isEmpty() && random.nextInt(3) == 0) {
                return Map.of("from", role.key(), "to", pick(providing));
            }
        }
        return requiring.isEmpty() || providing.isEmpty() ? null : Map.of("from", pick(requiring), "to", pick(providing));
    }

    private boolean isUsed(String key) {
        return elements.stream().anyMatch(e -> e.values().values().stream().anyMatch(v -> List.of(v.split("[ :]")).contains(key)
                || v.contains(key)));
    }

    /** Removes whatever a change has left without an owner or with a reference that leads nowhere. */
    private void removeInvalid() {
        boolean changed = true;
        while (changed) {
            final Map<String, Element> present = new HashMap<>();
            elements.forEach(e -> present.put(e.key(), e));
            final List<Element> next = new ArrayList<>();
            changed = false;
            for (final Element element : elements) {
                if (element.owner() != null && !present.containsKey(element.owner())) {
                    changed = true;
                    continue;
                }
                final Map<String, String> values = new HashMap<>(element.values());
                boolean valid = true;
                for (final Feature feature : element.kind().features) {
                    final String value = values.get(feature.name());
                    if (value == null) {
                        continue;
                    }
                    switch (feature.type()) {
                        case REFERENCE -> {
                            if (!present.containsKey(value)) {
                                values.remove(feature.name());
                                valid &= element.kind().file == FileType.HARDWARE;
                            }
                        }
                        case REFERENCES -> values.put(feature.name(), emptyToNull(String.join(" ",
                                List.of(value.split(" ")).stream().filter(present::containsKey).toList())));
                        case ROLE_PATH -> valid &= isRole(present, value.split(" "), feature.name().equals("from"));
                        case DATA_TYPE -> {
                            if (!Typed.PRIMITIVES.contains(value) && !present.containsKey(value)) {
                                values.put(feature.name(), "INT");
                            }
                        }
                        case TYPED_LIST -> values.put(feature.name(), Typed.write(Typed.read(value).stream()
                                .filter(t -> Typed.PRIMITIVES.contains(t.type()) || present.containsKey(t.type())).toList()));
                        default -> { }
                    }
                }
                if (!valid) {
                    changed = true;
                    continue;
                }
                final Element result = element.with(element.name(), values, element.rest());
                changed |= !result.values().equals(element.values());
                next.add(result);
            }
            elements = next;
        }
        elements.removeIf(e -> e.kind() == Kind.CONNECTOR && (e.value("from").split(" ").length + e.value("to").split(" ").length < 3));
    }

    private static boolean isRole(Map<String, Element> present, String[] path, boolean from) {
        final Element role = present.get(path[path.length - 1]);
        if (role == null || path.length == 2 && (!present.containsKey(path[0])
                || !role.owner().equals(present.get(path[0]).value("component")))) {
            return false;
        }
        // The outer role of a delegation is provided at its start and required at its end.
        return role.isRequired() == (from == (path.length == 2));
    }

    private static String emptyToNull(String value) {
        return value.isEmpty() ? null : value;
    }

    private List<Element> of(Kind kind) {
        return elements.stream().filter(e -> e.kind() == kind).toList();
    }

    private <T> T pick(List<T> list) {
        return list.get(random.nextInt(list.size()));
    }
}
