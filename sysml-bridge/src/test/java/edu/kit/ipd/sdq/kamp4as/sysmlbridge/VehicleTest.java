package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.NAMES;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.diff;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.replace;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.toModels;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.toSysml;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.FileType;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.Metamodels;

/** Complete KAMP4AS scenarios: software, system, hardware and deployment together. */
class VehicleTest {

    private static String vehicle() throws IOException {
        return Files.readString(Path.of("examples/vehicle.sysml"));
    }

    private static Map<FileType, String> read(Path folder) throws IOException {
        final Map<FileType, String> result = new EnumMap<>(FileType.class);
        for (final Map.Entry<FileType, String> name : NAMES.entrySet()) {
            if (Files.exists(folder.resolve(name.getValue()))) {
                result.put(name.getKey(), Files.readString(folder.resolve(name.getValue())));
            }
        }
        return result;
    }

    /**
     * The nodes of a bus follow from the ports. SysML text alone does not say in which order the bus
     * lists them, and it means nothing.
     */
    private static String withSortedNodes(String xmi) {
        return Pattern.compile("(?<=attachedNodes=\")[^\"]+").matcher(xmi)
                .replaceAll(m -> Stream.of(m.group().split(" ")).sorted().collect(Collectors.joining(" ")));
    }

    /** The complete models, loaded with the metamodels, with the order of all other lists. */
    private static void assertSame(Map<FileType, String> expected, Map<FileType, String> actual) throws IOException {
        assertEquals(expected.keySet(), actual.keySet());
        for (final FileType file : expected.keySet()) {
            final Resource a = Metamodels.get().load(withSortedNodes(expected.get(file)), NAMES.get(file));
            final Resource b = Metamodels.get().load(withSortedNodes(actual.get(file)), NAMES.get(file));
            assertTrue(a.getErrors().isEmpty() && b.getErrors().isEmpty(), () -> a.getErrors() + " " + b.getErrors());
            assertTrue(EcoreUtil.equals(a.getContents(), b.getContents()), () -> NAMES.get(file) + " differs:\n" + actual.get(file));
        }
    }

    /** Models to SysML, and from that text alone back to models. */
    private static void assertDetourKeepsEverything(Map<FileType, String> models) throws Exception {
        final Bridge.Result sysml = toSysml(models, null, null);
        assertSame(models, toModels(sysml.sysml(), Map.of(), null).files());
        assertEquals(Map.of(), toModels(sysml.sysml(), models, sysml.trace()).files());
        assertEquals(sysml.sysml(), toSysml(models, sysml.sysml(), sysml.trace()).sysml());
    }

    @Test
    void sysmlCreatesAllModels() throws Exception {
        final Bridge.Result created = toModels(vehicle(), Map.of(), null);
        assertEquals(EnumSet.allOf(FileType.class), created.files().keySet());
        assertTrue(created.kept().toString().contains("BrakeLatency"), () -> created.kept().toString());

        final String hardware = created.files().get(FileType.HARDWARE);
        // ECU_Steering has no value of its own, it is the one of its definition.
        assertTrue(hardware.matches("(?s).*<nodes[^>]*entityName=\"ECU_Steering\"[^>]*cpuCapacity=\"100.0\".*"), hardware);

        final Bridge.Result back = toSysml(created.files(), vehicle(), created.trace());
        assertEquals(vehicle(), back.sysml());
        assertEquals(List.of(), back.changes());
        assertDetourKeepsEverything(created.files());
    }

    @Test
    void changesInTheModelsOnlyTouchTheirLines() throws Exception {
        final Bridge.Result created = toModels(vehicle(), Map.of(), null);
        final Map<FileType, String> models = new EnumMap<>(created.files());
        models.compute(FileType.HARDWARE, (f, text) -> replace(replace(text, "entityName=\"ECU_Brake\"", "entityName=\"ECU_Front\""),
                "baudrate=\"500000.0\"", "baudrate=\"250000.0\""));
        final Bridge.Result changed = toSysml(models, vehicle(), created.trace());
        assertEquals(List.of(
                "-part CAN_Chassis : CanBus { attribute :>> baudrate = 500000; }",
                "+part CAN_Chassis : CanBus { attribute :>> baudrate = 250000.0; }",
                "-part ECU_Brake : ChassisEcu {",
                "+part ECU_Front : ChassisEcu {",
                "+@PcmId { id = \"ECU_Brake\"; }",
                "-ref :>> receiverPorts = chassis.ECU_Brake.brakeFlexRay;",
                "+ref :>> receiverPorts = chassis.ECU_Front.brakeFlexRay;",
                "-ref :>> senderPort = chassis.ECU_Brake.brakeCan;",
                "+ref :>> senderPort = chassis.ECU_Front.brakeCan;",
                "-ref :>> senderPort = chassis.ECU_Brake.brakeCan;",
                "+ref :>> senderPort = chassis.ECU_Front.brakeCan;",
                "-allocate software.brakes to hardware.chassis.ECU_Brake;",
                "+allocate software.brakes to hardware.chassis.ECU_Front { @PcmId { name = \"A_BrakeSW_ECU_Brake\"; } }"),
                diff(vehicle(), changed.sysml()));
        assertSame(models, toModels(changed.sysml(), Map.of(), null).files());
    }

    @Test
    void changesInSysmlOnlyTouchTheirFiles() throws Exception {
        final Bridge.Result created = toModels(vehicle(), Map.of(), null);
        final Map<FileType, String> models = new EnumMap<>(created.files());
        models.replaceAll((file, text) -> text.replace("\n", "\r\n"));
        final String more = replace(vehicle(), "        allocate IDoorStatus::",
                "        allocate ISteerCmd::sendSteerCmd to hardware.SteerCommand;\n        allocate IDoorStatus::");
        final Bridge.Result changed = toModels(more, models, created.trace());
        assertEquals(Set.of(FileType.DEPLOYMENT), changed.files().keySet());
        final String deployment = changed.files().get(FileType.DEPLOYMENT);
        assertTrue(deployment.contains("hardware.xmi#SteerCommand"));
        assertEquals(models.get(FileType.DEPLOYMENT).lines().count() + 4, deployment.split("\r\n").length);
    }

    @Test
    void theSourceCanDecideConflicts() throws Exception {
        final Bridge.Result created = toModels(vehicle(), Map.of(), null);
        final Map<FileType, String> models = new EnumMap<>(created.files());
        models.compute(FileType.HARDWARE, (f, text) -> replace(text, "domain=\"ADAS\"", "domain=\"Central\""));
        final String sysml = replace(vehicle(), "domain = \"ADAS\"", "domain = \"Drive\"");
        assertThrows(Conflict.class, () -> toModels(sysml, models, created.trace()));

        final Bridge.Document text = new Bridge.Document("model.sysml", sysml);
        final Bridge.Document trace = new Bridge.Document("model.bridge.json", created.trace());
        assertTrue(Fixtures.BRIDGE.toPalladio(text, List.of(), Fixtures.documents(models), NAMES, trace, true)
                .files().get(FileType.HARDWARE).contains("domain=\"Drive\""));
        assertTrue(Fixtures.BRIDGE.toSysml(Fixtures.documents(models), List.of(), text, trace, true)
                .sysml().contains("domain = \"Central\""));
    }

    /** The editor of KAMP4AS does not set ids, so the files refer to elements by position. */
    @Test
    void modelsWithoutIdsStayWithoutIds() throws Exception {
        final Map<FileType, String> models = read(Path.of("src/test/resources/without-ids"));
        assertDetourKeepsEverything(models);
    }

    /** All scenarios in the sub-folders, e.g. those of the KAMP4AS repository. */
    @Test
    @EnabledIfSystemProperty(named = "kamp4as.examples", matches = ".+")
    void allExamplesOfKamp4as() throws Exception {
        int count = 0;
        try (Stream<Path> folders = Files.list(Path.of(System.getProperty("kamp4as.examples")))) {
            for (final Path folder : folders.filter(f -> Files.exists(f.resolve("hardware.xmi"))).sorted().toList()) {
                assertDetourKeepsEverything(read(folder));
                count++;
            }
        }
        System.out.println("KAMP4AS examples: " + count + " scenarios translated and restored identically");
        assertTrue(count > 0);
    }
}
