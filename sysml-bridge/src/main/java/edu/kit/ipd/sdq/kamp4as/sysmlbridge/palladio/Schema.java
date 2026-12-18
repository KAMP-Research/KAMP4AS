package edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.FileType;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Kind;

/** How the mapped kinds are stored in the XMI files: lists, types and names of references. */
final class Schema {

    private static final String PCM = "http://palladiosimulator.org/PalladioComponentModel/";
    static final String REPOSITORY = PCM + "Repository/5.2";
    private static final String SYSTEM = PCM + "System/5.2";
    private static final String COMPOSITION = PCM + "Core/Composition/5.2";
    private static final String HARDWARE = "http://sdq.ipd.kit.edu/kamp4as/hardware/1.0";
    private static final String DEPLOYMENT = "http://sdq.ipd.kit.edu/kamp4as/deployment/1.0";

    static final String PROVIDED_ROLES = "providedRoles_InterfaceProvidingEntity";
    static final String REQUIRED_ROLES = "requiredRoles_InterfaceRequiringEntity";
    static final String PARAMETERS = "parameters__OperationSignature";
    static final String INNER_DECLARATIONS = "innerDeclaration_CompositeDataType";

    /** An instance of a metamodel class in the namespace. */
    record Type(String namespace, String name) {
    }

    /**
     * A list of mapped elements.
     *
     * @param container element between the owner and the list, or {@code null}
     * @param list      name of the list
     * @param variant   for kinds with several classes the one that this list holds, or {@code null} for all
     */
    record Place(Kind kind, String container, String list, String variant) {
    }

    /** Elements that only hold a list. They have an id and a name, but nothing refers to them. */
    record Container(String name, String id, String entityName, boolean mandatory) {
    }

    /** The order in which EMF writes the lists. */
    static final List<Place> PLACES = List.of(
            new Place(Kind.ROLE, null, PROVIDED_ROLES, "provided"),
            new Place(Kind.ROLE, null, REQUIRED_ROLES, "required"),
            new Place(Kind.SYSTEM_ROLE, null, PROVIDED_ROLES, "provided"),
            new Place(Kind.SYSTEM_ROLE, null, REQUIRED_ROLES, "required"),
            new Place(Kind.COMPONENT, null, "components__Repository", null),
            new Place(Kind.INTERFACE, null, "interfaces__Repository", null),
            new Place(Kind.SIGNATURE, null, "signatures__OperationInterface", null),
            new Place(Kind.DATA_TYPE, null, "dataTypes__Repository", null),
            new Place(Kind.ASSEMBLY, null, "assemblyContexts__ComposedStructure", null),
            new Place(Kind.CONNECTOR, null, "connectors__ComposedStructure", null),
            new Place(Kind.NODE, "nodeRepository", "nodes", null),
            new Place(Kind.PORT, null, "ports", null),
            new Place(Kind.BUS, "busRepository", "buses", null),
            new Place(Kind.GATEWAY, "gatewayRepository", "gateways", null),
            new Place(Kind.PATH, null, "routedPaths", null),
            new Place(Kind.SIGNAL, "signalRepository", "signals", null),
            new Place(Kind.SEGMENT, "harnessRepository", "segments", null),
            new Place(Kind.RAIL, "powerRepository", "rails", null),
            new Place(Kind.SERVICE, "serviceRepository", "services", null),
            new Place(Kind.OPERATION, null, "operations", null),
            new Place(Kind.INSTANCE, "serviceRepository", "instances", null),
            new Place(Kind.ALLOCATION, null, "allocations", null),
            new Place(Kind.SIGNAL_MAPPING, null, "signalMappings", null),
            new Place(Kind.SERVICE_MAPPING, null, "serviceMappings", null));

    /** The containers of {@code hardware.xmi} with the ids and names that KAMP4AS gives them. */
    static final List<Container> CONTAINERS = List.of(
            new Container("nodeRepository", "nodes", "Nodes", true),
            new Container("busRepository", "buses", "Buses", true),
            new Container("gatewayRepository", "gws", "Gateways", true),
            new Container("signalRepository", "sigs", "Signals", true),
            new Container("harnessRepository", "hns", "Harness", true),
            new Container("powerRepository", "pwr", "Power", false),
            new Container("serviceRepository", "svcs", "Services", false));

    private static final Map<String, String> REFERENCE_NAMES = Map.of(
            "ASSEMBLY.component", "encapsulatedComponent__AssemblyContext",
            "DATA_TYPE.parents", "parentType_CompositeDataType",
            "DATA_TYPE.element", "innerType_CollectionDataType",
            "SIGNATURE.returns", "returnType__OperationSignature");

    private Schema() {
    }

    static List<Place> placesIn(Kind owner) {
        return PLACES.stream().filter(p -> p.kind.owner == owner).toList();
    }

    static Container container(String name) {
        return CONTAINERS.stream().filter(c -> c.name.equals(name)).findFirst().orElse(null);
    }

    static Type rootType(FileType file) {
        return switch (file) {
            case REPOSITORY -> new Type(REPOSITORY, "Repository");
            case SYSTEM -> new Type(SYSTEM, "System");
            case HARDWARE -> new Type(HARDWARE, "EEArchitecture");
            case DEPLOYMENT -> new Type(DEPLOYMENT, "ASDeployment");
        };
    }

    /** Class of an element with the given variant ({@code null} if its kind has none). */
    static Type type(Kind kind, String variant) {
        return switch (kind) {
            case REPOSITORY, SYSTEM, ARCHITECTURE, DEPLOYMENT -> rootType(kind.file);
            case DATA_TYPE -> new Type(REPOSITORY, variant);
            case INTERFACE -> new Type(REPOSITORY, "OperationInterface");
            case SIGNATURE -> new Type(REPOSITORY, "OperationSignature");
            case COMPONENT -> new Type(REPOSITORY, "BasicComponent");
            case ROLE, SYSTEM_ROLE -> new Type(REPOSITORY,
                    "provided".equals(variant) ? "OperationProvidedRole" : "OperationRequiredRole");
            case ASSEMBLY -> new Type(COMPOSITION, "AssemblyContext");
            case CONNECTOR -> new Type(COMPOSITION, variant);
            case NODE, BUS -> new Type(HARDWARE, variant);
            case PORT -> new Type(HARDWARE, "Port");
            case GATEWAY -> new Type(HARDWARE, "Gateway");
            case PATH -> new Type(HARDWARE, "SignalPath");
            case SIGNAL -> new Type(HARDWARE, "Signal");
            case SEGMENT -> new Type(HARDWARE, "HarnessSegment");
            case RAIL -> new Type(HARDWARE, "PowerRail");
            case SERVICE -> new Type(HARDWARE, "ServiceInterface");
            case OPERATION -> new Type(HARDWARE, "ServiceOperation");
            case INSTANCE -> new Type(HARDWARE, "ServiceInstance");
            case ALLOCATION -> new Type(DEPLOYMENT, "AllocationEntry");
            case SIGNAL_MAPPING -> new Type(DEPLOYMENT, "SignalMapping");
            case SERVICE_MAPPING -> new Type(DEPLOYMENT, "ServiceMapping");
        };
    }

    /** Whether the list has a common superclass as type, so that {@code xsi:type} is needed. */
    static boolean needsType(Kind kind) {
        return switch (kind) {
            case DATA_TYPE, INTERFACE, COMPONENT, ROLE, SYSTEM_ROLE, CONNECTOR, NODE, BUS -> true;
            default -> false;
        };
    }

    /** Name of a reference or attribute in the file. */
    static String xmlName(Kind kind, Feature feature, String variant) {
        if (feature.name().equals("interface")) {
            return "provided".equals(variant) ? "providedInterface__OperationProvidedRole"
                    : "requiredInterface__OperationRequiredRole";
        }
        return REFERENCE_NAMES.getOrDefault(kind.name() + "." + feature.name(), feature.name());
    }

    /** Whether the declared type of a reference is abstract, so that a link to another file needs {@code xsi:type}. */
    static boolean isAbstract(String reference) {
        return switch (reference) {
            case "encapsulatedComponent__AssemblyContext", "host", "assemblyContext", "softwareCommunication" -> true;
            default -> reference.startsWith("dataType") || reference.startsWith("datatype")
                    || reference.startsWith("innerType") || reference.startsWith("returnType");
        };
    }

    // ------------------------------------------------------------------------------------ Connectors

    /**
     * References of a connector class.
     *
     * @param from the references that make up the requiring end: assembly context and role, or only a role
     * @param to   the same for the providing end
     */
    record ConnectorType(String name, List<String> from, List<String> to) {
    }

    static final List<ConnectorType> CONNECTORS = List.of(
            new ConnectorType("AssemblyConnector",
                    List.of("requiringAssemblyContext_AssemblyConnector", "requiredRole_AssemblyConnector"),
                    List.of("providingAssemblyContext_AssemblyConnector", "providedRole_AssemblyConnector")),
            new ConnectorType("ProvidedDelegationConnector",
                    List.of("outerProvidedRole_ProvidedDelegationConnector"),
                    List.of("assemblyContext_ProvidedDelegationConnector", "innerProvidedRole_ProvidedDelegationConnector")),
            new ConnectorType("RequiredDelegationConnector",
                    List.of("assemblyContext_RequiredDelegationConnector", "innerRequiredRole_RequiredDelegationConnector"),
                    List.of("outerRequiredRole_RequiredDelegationConnector")));

    static ConnectorType connectorType(Element connector) {
        final boolean fromAssembly = connector.value("from").contains(" ");
        final boolean toAssembly = connector.value("to").contains(" ");
        return CONNECTORS.get(fromAssembly && toAssembly ? 0 : toAssembly ? 1 : 2);
    }

    static String variantOf(Element element) {
        return element.kind() == Kind.CONNECTOR ? connectorType(element).name() : element.value("type");
    }

    /** Attributes and child elements that {@link ModelReader} turns into values. */
    static List<String> consumedNames(Kind kind, String variant) {
        final List<String> result = new ArrayList<>();
        for (final Feature feature : kind.features) {
            switch (feature.type()) {
                case VARIANT -> { }
                case ROLE_PATH -> CONNECTORS.stream().filter(c -> c.name().equals(variant))
                        .forEach(c -> result.addAll(feature.name().equals("from") ? c.from() : c.to()));
                case TYPED_LIST -> result.add(feature.name().equals("parameters") ? PARAMETERS : INNER_DECLARATIONS);
                default -> result.add(xmlName(kind, feature, variant));
            }
        }
        return result;
    }
}
