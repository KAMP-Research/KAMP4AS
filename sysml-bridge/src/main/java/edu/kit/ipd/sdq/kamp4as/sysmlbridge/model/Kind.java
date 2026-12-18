package edu.kit.ipd.sdq.kamp4as.sysmlbridge.model;

import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature.enumeration;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature.of;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature.reference;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature.references;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature.variant;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature.Type;

/** The concepts that exist in both languages and are therefore mapped instead of just carried along. */
public enum Kind {
    // PCM repository
    REPOSITORY(FileType.REPOSITORY, null, "REPO_"),
    DATA_TYPE(FileType.REPOSITORY, REPOSITORY, "DT_", variant("CompositeDataType", "CollectionDataType"),
            references("parents", "DATA_TYPE"), of("members", Type.TYPED_LIST), of("element", Type.DATA_TYPE)),
    INTERFACE(FileType.REPOSITORY, REPOSITORY, "IF_"),
    SIGNATURE(FileType.REPOSITORY, INTERFACE, "SIG_", of("parameters", Type.TYPED_LIST), of("returns", Type.DATA_TYPE)),
    COMPONENT(FileType.REPOSITORY, REPOSITORY, "CMP_"),
    ROLE(FileType.REPOSITORY, COMPONENT, "PR_", variant("provided", "required"),
            reference("interface", "INTERFACE")),

    // PCM system
    SYSTEM(FileType.SYSTEM, null, "SYS_"),
    SYSTEM_ROLE(FileType.SYSTEM, SYSTEM, "PR_", variant("provided", "required"),
            reference("interface", "INTERFACE")),
    ASSEMBLY(FileType.SYSTEM, SYSTEM, "AC_", reference("component", "COMPONENT")),
    /** From the requiring to the providing side; delegations have the role of the system at their outer end. */
    CONNECTOR(FileType.SYSTEM, SYSTEM, "CON_", of("from", Type.ROLE_PATH), of("to", Type.ROLE_PATH)),

    // KAMP4AS hardware
    ARCHITECTURE(FileType.HARDWARE, null, null),
    NODE(FileType.HARDWARE, ARCHITECTURE, "", variant("ECU", "DCU", "Sensor", "Actuator"), asil(),
            of("powerConsumptionWatts", Type.REAL, "0.0"), of("cpuCapacity", Type.REAL, "0.0"),
            of("memoryCapacity", Type.REAL, "0.0"), of("domain", Type.TEXT), references("managedEcus", "NODE"),
            of("sensorType", Type.TEXT), of("dataRateBitsPerSecond", Type.REAL, "0.0"), of("actuatorType", Type.TEXT)),
    PORT(FileType.HARDWARE, NODE, "", reference("bus", "BUS")),
    BUS(FileType.HARDWARE, ARCHITECTURE, "",
            variant("CanBus", "CanFdBus", "FlexRayBus", "LinBus", "AutomotiveEthernetBus"),
            of("baudrate", Type.REAL, "0.0"), of("currentBusLoad", Type.REAL, "0.0"), of("maxBusLoad", Type.REAL, "0.8"),
            references("attachedNodes", "NODE"), of("securityZone", Type.TEXT)),
    GATEWAY(FileType.HARDWARE, ARCHITECTURE, "", references("connectedBuses", "BUS"),
            of("forwardingLatencyMs", Type.REAL, "0.0")),
    PATH(FileType.HARDWARE, GATEWAY, "", references("hops", "BUS"), references("gateways", "GATEWAY")),
    SIGNAL(FileType.HARDWARE, ARCHITECTURE, "", of("payloadBytes", Type.INTEGER, "0"),
            of("cycleTimeMs", Type.REAL, "0.0"), asil(), enumeration("cal", "QM", "CAL1", "CAL2", "CAL3", "CAL4"),
            of("authentic", Type.BOOLEAN, "false"), of("confidential", Type.BOOLEAN, "false"),
            of("maxLatencyMs", Type.REAL, "0.0"), reference("carriedBy", "BUS"),
            reference("senderPort", "PORT"), references("receiverPorts", "PORT"),
            reference("path", "PATH")),
    SEGMENT(FileType.HARDWARE, ARCHITECTURE, "", of("connector", Type.TEXT), references("connects", "PORT")),
    RAIL(FileType.HARDWARE, ARCHITECTURE, "", of("voltage", Type.REAL, "12.0"), of("maxPowerWatts", Type.REAL, "0.0"),
            of("fuseRatingAmps", Type.REAL, "0.0"), references("suppliedNodes", "NODE")),
    SERVICE(FileType.HARDWARE, ARCHITECTURE, "", of("serviceId", Type.INTEGER, "0"), of("majorVersion", Type.INTEGER, "0"),
            of("minorVersion", Type.INTEGER, "0")),
    OPERATION(FileType.HARDWARE, SERVICE, "", enumeration("kind", "METHOD", "EVENT", "FIELD")),
    INSTANCE(FileType.HARDWARE, ARCHITECTURE, "", reference("service", "SERVICE"),
            reference("provider", "NODE"), references("consumers", "NODE"),
            reference("boundTo", "BUS"), enumeration("binding", "SOME_IP", "DDS")),

    // KAMP4AS deployment; by convention its elements have no ids
    DEPLOYMENT(FileType.DEPLOYMENT, null, Element.NO_ID),
    ALLOCATION(FileType.DEPLOYMENT, DEPLOYMENT, Element.NO_ID, reference("assemblyContext", "ASSEMBLY"),
            reference("host", "NODE")),
    SIGNAL_MAPPING(FileType.DEPLOYMENT, DEPLOYMENT, Element.NO_ID,
            reference("softwareCommunication", "SIGNATURE"), reference("signal", "SIGNAL")),
    SERVICE_MAPPING(FileType.DEPLOYMENT, DEPLOYMENT, Element.NO_ID,
            reference("softwareCommunication", "SIGNATURE"), reference("service", "SERVICE"));

    public final FileType file;
    /** Kind of the owning element; {@code null} for the root of a file. */
    public final Kind owner;
    /** How new ids start; {@code null} if there is a fixed one. */
    public final String idPrefix;
    public final List<Feature> features;

    Kind(FileType file, Kind owner, String idPrefix, Feature... features) {
        this.file = file;
        this.owner = owner;
        this.idPrefix = idPrefix;
        this.features = List.of(features);
    }

    private static Feature asil() {
        return enumeration("asil", "QM", "A", "B", "C", "D");
    }

    public Feature feature(String name) {
        return features.stream().filter(f -> f.name().equals(name)).findFirst().orElse(null);
    }

    public boolean isRoot() {
        return owner == null;
    }

    /** Whether SysML writes it as a relation between two elements, which are its two features. */
    public boolean isRelation() {
        return this == CONNECTOR || owner == DEPLOYMENT;
    }

    public static Kind rootOf(FileType file) {
        return Arrays.stream(values()).filter(k -> k.file == file && k.isRoot()).findFirst().orElseThrow();
    }

    public List<Kind> children() {
        return Arrays.stream(values()).filter(k -> k.owner == this).toList();
    }

    /** For messages. */
    public String label() {
        return name().toLowerCase(Locale.ROOT).replace('_', ' ');
    }
}
