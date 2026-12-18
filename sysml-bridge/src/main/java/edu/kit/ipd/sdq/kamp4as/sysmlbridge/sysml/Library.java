package edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Kind;

/** Names of the SysML libraries that come with the bridge. */
final class Library {

    static final String PALLADIO = "Palladio";
    static final String KAMP4AS = "KAMP4AS";
    static final List<String> PACKAGES = List.of(PALLADIO, KAMP4AS);

    static final String PCM_ID = "Palladio::PcmId";
    static final String REST_LANGUAGE = "PCM-XMI";
    /** Feature of {@code CollectionDataType}. */
    static final String ELEMENTS = "elements";

    /** Primitive types that may be used instead of those of the library. */
    static final Map<String, String> SCALAR_VALUES = Map.of("ScalarValues::Integer", "INT", "ScalarValues::Natural", "INT",
            "ScalarValues::String", "STRING", "ScalarValues::Boolean", "BOOL", "ScalarValues::Real", "DOUBLE",
            "ScalarValues::Rational", "DOUBLE");

    /** What an element typed by or specializing a library type is. */
    record Meaning(Kind kind, String variant) {
    }

    private static final Map<String, Meaning> TYPES = new LinkedHashMap<>();

    static {
        add(PALLADIO, Kind.COMPONENT, "BasicComponent");
        add(PALLADIO, Kind.INTERFACE, "OperationInterface");
        addVariants(PALLADIO, Kind.DATA_TYPE);
        add(PALLADIO, Kind.SYSTEM, "System");
        add(KAMP4AS, Kind.ARCHITECTURE, "EEArchitecture");
        addVariants(KAMP4AS, Kind.NODE);
        add(KAMP4AS, Kind.PORT, "BusPort");
        addVariants(KAMP4AS, Kind.BUS);
        add(KAMP4AS, Kind.GATEWAY, "Gateway");
        add(KAMP4AS, Kind.PATH, "SignalPath");
        add(KAMP4AS, Kind.SIGNAL, "Signal");
        add(KAMP4AS, Kind.SEGMENT, "HarnessSegment");
        add(KAMP4AS, Kind.RAIL, "PowerRail");
        add(KAMP4AS, Kind.SERVICE, "ServiceInterface");
        add(KAMP4AS, Kind.OPERATION, "ServiceOperation");
        add(KAMP4AS, Kind.INSTANCE, "ServiceInstance");
        add(KAMP4AS, Kind.DEPLOYMENT, "Deployment");
    }

    /** Type of the features with fixed values. */
    static String enumerationOf(String feature) {
        return KAMP4AS + "::" + switch (feature) {
            case "asil" -> "AsilLevel";
            case "cal" -> "CalLevel";
            case "kind" -> "ServiceOperationKind";
            case "binding" -> "ServiceBinding";
            default -> throw new IllegalArgumentException(feature);
        };
    }

    private Library() {
    }

    private static void add(String library, Kind kind, String type) {
        TYPES.put(library + "::" + type, new Meaning(kind, null));
    }

    private static void addVariants(String library, Kind kind) {
        kind.feature("type").literals().forEach(v -> TYPES.put(library + "::" + v, new Meaning(kind, v)));
    }

    static Meaning meaningOf(String qualifiedName) {
        return TYPES.get(qualifiedName);
    }

    /** Library type of a kind, or {@code null} if there is none. */
    static String typeOf(Kind kind, String variant) {
        return TYPES.entrySet().stream().filter(e -> e.getValue().kind() == kind
                && (e.getValue().variant() == null || e.getValue().variant().equals(variant))).map(Map.Entry::getKey)
                .findFirst().orElse(null);
    }

    static boolean contains(String qualifiedName) {
        return qualifiedName != null && PACKAGES.stream().anyMatch(p -> qualifiedName.equals(p) || qualifiedName.startsWith(p + "::"));
    }

    /** Keyword with which the bridge writes an element that is typed by the library. */
    static String keyword(Kind kind) {
        return switch (kind) {
            case PORT -> "port";
            case SIGNAL -> "item";
            default -> "part";
        };
    }
}
