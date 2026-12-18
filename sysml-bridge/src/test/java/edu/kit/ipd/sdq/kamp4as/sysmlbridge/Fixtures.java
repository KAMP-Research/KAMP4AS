package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.util.EcoreUtil;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.FileType;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.Metamodels;

/** Shared helpers; the bridge is shared because loading the SysML library takes seconds. */
final class Fixtures {

    static final Bridge BRIDGE = new Bridge();

    private Fixtures() {
    }

    static String brake() throws IOException {
        return Files.readString(Path.of("examples/brake.sysml"));
    }

    static String resource(String name) throws IOException {
        try (InputStream in = Fixtures.class.getResourceAsStream("/" + name)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    /** Result of a translation with only one model file, the PCM repository. */
    record Out(String text, Bridge.Result result) {
        String trace() {
            return result.trace();
        }

        List<String> changes() {
            return result.changes();
        }

        List<String> pending() {
            return result.pending();
        }

        List<String> notes() {
            return result.notes();
        }

        List<String> kept() {
            return result.kept();
        }
    }

    static Out toPalladio(String sysml, String pcm, String trace) throws BridgeException {
        final Bridge.Result result = toModels(sysml, pcm == null ? Map.of() : Map.of(FileType.REPOSITORY, pcm), trace);
        return new Out(result.files().getOrDefault(FileType.REPOSITORY, pcm), result);
    }

    static Out toSysml(String pcm, String sysml, String trace) throws BridgeException {
        final Bridge.Result result = toSysml(Map.of(FileType.REPOSITORY, pcm), sysml, trace);
        return new Out(result.sysml(), result);
    }

    static Bridge.Result toModels(String sysml, Map<FileType, String> models, String trace) throws BridgeException {
        return BRIDGE.toPalladio(document("model.sysml", sysml), List.of(), documents(models), NAMES,
                document("model.bridge.json", trace), false);
    }

    static Bridge.Result toSysml(Map<FileType, String> models, String sysml, String trace) throws BridgeException {
        return BRIDGE.toSysml(documents(models), List.of(), document("model.sysml", sysml), document("model.bridge.json", trace), false);
    }

    /** Names as KAMP4AS uses them. */
    static final Map<FileType, String> NAMES = new EnumMap<>(Map.of(FileType.REPOSITORY, "software.repository",
            FileType.SYSTEM, "software.system", FileType.HARDWARE, "hardware.xmi", FileType.DEPLOYMENT, "deployment.xmi"));

    static Map<FileType, Bridge.Document> documents(Map<FileType, String> models) {
        final Map<FileType, Bridge.Document> result = new EnumMap<>(FileType.class);
        models.forEach((file, text) -> result.put(file, document(NAMES.get(file), text)));
        return result;
    }

    private static Bridge.Document document(String name, String text) {
        return text == null ? null : new Bridge.Document(name, text);
    }

    /** Compares complete PCM models: every element, attribute, reference and the order of lists. */
    static void assertSamePcm(String expected, String actual) throws IOException {
        final Resource a = Metamodels.get().load(expected, "model.repository");
        final Resource b = Metamodels.get().load(actual, "model.repository");
        assertTrue(a.getErrors().isEmpty() && b.getErrors().isEmpty(), () -> a.getErrors() + " " + b.getErrors());
        assertTrue(EcoreUtil.equals(a.getContents(), b.getContents()), () -> "PCM models differ:\n" + actual);
    }

    /** Lines that were removed or added, marked with - and +, in order. */
    static List<String> diff(String before, String after) {
        final List<String> a = before.lines().toList();
        final List<String> b = after.lines().toList();
        final int[][] length = new int[a.size() + 1][b.size() + 1];
        for (int i = a.size() - 1; i >= 0; i--) {
            for (int j = b.size() - 1; j >= 0; j--) {
                length[i][j] = a.get(i).equals(b.get(j)) ? length[i + 1][j + 1] + 1
                        : Math.max(length[i + 1][j], length[i][j + 1]);
            }
        }
        final List<String> result = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < a.size() || j < b.size()) {
            if (i < a.size() && j < b.size() && a.get(i).equals(b.get(j))) {
                i++;
                j++;
            } else if (j == b.size() || i < a.size() && length[i + 1][j] >= length[i][j + 1]) {
                result.add("-" + a.get(i++).strip());
            } else {
                result.add("+" + b.get(j++).strip());
            }
        }
        return result;
    }

    static String replace(String text, String from, String to) {
        assertTrue(text.contains(from), () -> "not found: " + from + "\nin\n" + text);
        return text.replace(from, to);
    }
}
