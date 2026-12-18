package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.NAMES;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.documents;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.toModels;
import static edu.kit.ipd.sdq.kamp4as.sysmlbridge.Fixtures.toSysml;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Test;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.FileType;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Model;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.ModelReader;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.ModelWriter;

/**
 * Random models with awkward names go through random changes in Palladio and KAMP4AS. After every step
 * SysML has to say exactly the same and still contain what the author added. More seeds:
 * {@code mvn test -Dtest=RandomChangesTest -Drandom.first=1000 -Drandom.count=500}.
 */
class RandomChangesTest {

    private static final int FIRST = Integer.getInteger("random.first", 0);
    private static final int COUNT = Integer.getInteger("random.count", 25);
    private static final String IDENTITY = "@(Palladio::)?PcmId \\{( id = \"[^\"]*\";)?( name = \"(\\\\.|[^\"\\\\])*\";)? \\}";
    /** Seeds that once found a mistake. */
    private static final List<Integer> SUSPICIOUS = List.of(20084, 30483);
    /** Content that only SysML has. It refers to elements that are renamed but never removed. */
    private static final String OWN = """
                part def Own { doc /* mine */ } // keep
                part def Uses {
                    attribute gain : ScalarValues::Real = 0.8;
                    part inner : Fixed;
                    port plug : ~IFixed;
                }
                action def Run { action inner { in item seen : Fixed; } }
                requirement def Braking { subject unit : KAMP4AS::ECU; }
            """;

    private String lastStep;

    @Test
    void chainsOfChanges() {
        final List<Integer> seeds = new ArrayList<>(SUSPICIOUS);
        IntStream.range(FIRST, FIRST + COUNT).forEach(seeds::add);
        for (final int seed : seeds) {
            try {
                chainOfChanges(new Random(seed));
            } catch (Exception | AssertionError e) {
                throw new AssertionError("seed " + seed + ", last step:\n" + lastStep, e);
            }
        }
    }

    private void chainOfChanges(Random random) throws Exception {
        final RandomModel model = new RandomModel(random);
        model.change(20 + random.nextInt(20));
        model.addFixed();
        lastStep = "start";
        Map<FileType, String> files = ModelWriter.write(model.model(), NAMES);
        Bridge.Result result = toSysml(files, null, null);
        if (random.nextBoolean()) {
            // As if the model had been written in SysML: ids are derived from names.
            final String sysml = result.sysml().replaceAll(IDENTITY, "");
            assertTrue(!sysml.contains("PcmId"), sysml);
            lastStep = sysml;
            final Bridge.Result there = toModels(sysml, Map.of(), null);
            files = there.files();
            result = toSysml(files, sysml, there.trace());
            assertEquals(sysml, result.sysml());
            model.read(read(files, List.of()));
        }
        for (int step = 0; step < 4; step++) {
            lastStep = result.sysml();
            assertEquals(List.of(), read(files, model.model().all())
                    .differences(read(toModels(result.sysml(), Map.of(), null).files(), model.model().all())));
            model.change(1 + random.nextInt(6));
            files = ModelWriter.write(model.model(), NAMES);
            // Content that only SysML has must survive every change.
            final String sysml = result.sysml().contains("part def Own") ? result.sysml()
                    : result.sysml().replaceFirst("\\}\\s*$", OWN + "}\n");
            lastStep = sysml + "--- to be updated to ---\n" + files;
            result = toSysml(files, sysml, result.trace());
            lastStep = result.sysml() + "--- should be in sync with ---\n" + files;
            assertTrue(result.sysml().contains("    part def Own { doc /* mine */ } // keep\n"));
            final Bridge.Result back = toModels(result.sysml(), files, result.trace());
            assertEquals(List.of(), back.changes());
            assertEquals(Map.of(), back.files());
            // The bridge may know elements without an id under other keys.
            model.read(read(files, Trace.fromJson(result.trace(), "trace").common().all()));
        }
    }

    private static Model read(Map<FileType, String> files, Collection<Element> known) throws BridgeException {
        return ModelReader.read(documents(files), known);
    }
}
