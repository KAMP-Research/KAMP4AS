package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.brake;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.replace;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.toPalladio;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.toSysml;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** Problems must be reported with their place, and never leave changed files behind. */
class ProblemTest {

    private static String problemOf(String sysml) {
        final BridgeException e = assertThrows(BridgeException.class, () -> toPalladio(sysml, null, null));
        return e.getMessage() + " " + e.details();
    }

    @Test
    void mistakesInTheSysmlFile() throws Exception {
        assertTrue(problemOf(replace(brake(), "port brake : IBrakeCmd;", "port brake : IBrakCmd;"))
                .contains("model.sysml:29: IBrakCmd is not defined"));
        assertTrue(problemOf(replace(brake(), "part vehicle {", "part vehicle {{")).contains("model.sysml:38:19:"));
        assertTrue(problemOf("package P { part def A :> Palladio::BasicComponent; part def B :> A; }").contains("B specializes A"));
        assertTrue(problemOf("""
                package P {
                    part def A :> Palladio::BasicComponent { @Palladio::PcmId { id = "X"; } }
                    part def B :> Palladio::BasicComponent { @Palladio::PcmId { id = "X"; } }
                }
                """).contains("used twice"));
    }

    @Test
    void otherPalladioVersions() throws Exception {
        final String old = replace(toPalladio(brake(), null, null).text(), "Repository/5.2", "Repository/5.1");
        assertTrue(assertThrows(BridgeException.class, () -> toSysml(old, null, null)).details().toString().contains("migrate"));
    }

    @Test
    void commandLineWritesAllOrNothing(@TempDir Path folder) throws Exception {
        final Path sysml = folder.resolve("brake.sysml");
        final Path pcm = folder.resolve("software.repository");
        final Path trace = folder.resolve("software.bridge.json");
        Files.writeString(sysml, brake());
        assertEquals(0, run("to-palladio", sysml.toString()));
        assertTrue(Files.exists(pcm) && Files.exists(trace));

        final String traceBefore = Files.readString(trace);
        final String broken = replace(Files.readString(pcm), "entityName=\"Perception\"", "entityName=\"X\"");
        Files.writeString(pcm, broken);
        Files.writeString(sysml, replace(brake(), "Perception", "Y"));
        assertEquals(3, run("to-palladio", sysml.toString()));
        assertEquals(broken, Files.readString(pcm));
        assertEquals(traceBefore, Files.readString(trace));
        try (var files = Files.list(folder)) {
            assertEquals(3, files.count());
        }
        assertEquals(1, run("to-nowhere"));
        assertEquals(2, run("to-sysml", folder.resolve("missing/software.repository").toString()));
    }

    private static int run(String... args) {
        final PrintStream sink = new PrintStream(new ByteArrayOutputStream());
        return Main.run(args, sink, sink);
    }
}
