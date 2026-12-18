package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.Bridge.Document;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.FileType;

/**
 * The files of one scenario: {@code software.repository}, {@code software.system}, {@code hardware.xmi}
 * and {@code deployment.xmi} in one folder, the SysML file and the trace file that connects them.
 */
public final class Folder {

    private static final Pattern LINK = Pattern.compile("href=\"([^\"#]+)#([^\"]+)\"");
    private static final Pattern PACKAGE = Pattern.compile("(?m)^\\s*(?:library\\s+)?package\\s+('[^']+'|\\w+)");
    private static final Pattern OLD_NOTATION = Pattern.compile(":\\s*(SwComponent|SwInterface|Allocation)\\b|attribute\\s+(buses|sender|receivers)\\s*=");

    private final Map<FileType, Path> paths = new EnumMap<>(FileType.class);
    private final Path trace;

    /** @param location the folder or the PCM repository in it */
    public Folder(Path location) throws IOException {
        final boolean isFolder = !location.getFileName().toString().endsWith(".repository");
        final Path folder = (isFolder ? location : location.toAbsolutePath().getParent()).toAbsolutePath();
        final Path repository = isFolder ? find(folder, ".repository", FileType.REPOSITORY.defaultName) : location.toAbsolutePath();
        final String base = baseName(repository);
        paths.put(FileType.REPOSITORY, repository);
        paths.put(FileType.SYSTEM, find(folder, ".system", base + ".system"));
        paths.put(FileType.HARDWARE, folder.resolve(FileType.HARDWARE.defaultName));
        paths.put(FileType.DEPLOYMENT, folder.resolve(FileType.DEPLOYMENT.defaultName));
        trace = folder.resolve(base + ".bridge.json");
    }

    /** The file with the usual name, or the only one with the extension. */
    private static Path find(Path folder, String extension, String usualName) throws IOException {
        final Path usual = folder.resolve(usualName);
        if (Files.exists(usual) || !Files.isDirectory(folder)) {
            return usual;
        }
        try (Stream<Path> files = Files.list(folder)) {
            final List<Path> found = files.filter(f -> f.getFileName().toString().endsWith(extension)).toList();
            return found.size() == 1 ? found.get(0) : usual;
        }
    }

    /** The SysML file that belongs to the models, or {@code null} if there is none yet. */
    public Path knownSysmlFile() throws IOException, BridgeException {
        final String name = Files.exists(trace) ? Trace.fromJson(Files.readString(trace), trace.getFileName().toString()).sysmlFile() : null;
        return name == null ? null : trace.resolveSibling(name).normalize();
    }

    /** The SysML file to create if none is given. */
    public Path usualSysmlFile() {
        return trace.resolveSibling(baseName(paths.get(FileType.REPOSITORY)) + ".sysml");
    }

    /** Translates and writes the files. Nothing is written if there is a problem. */
    public Report toPalladio(Bridge bridge, Path sysml, List<Path> libraries, boolean sourceWins) throws IOException, BridgeException {
        checkTrace(sysml);
        final Document source = read(sysml);
        final Map<FileType, Document> existing = existing();
        final Bridge.Result result;
        try {
            result = bridge.toPalladio(source, withNeighbours(sysml, source, libraries), existing, names(), existingTrace(), sourceWins);
        } catch (BridgeException e) {
            if (OLD_NOTATION.matcher(source.text()).find()) {
                final List<String> details = new ArrayList<>(e.details());
                details.add(0, source.name() + " looks like the simplified notation of earlier KAMP4AS versions, which is not SysML v2."
                        + " If the models made from it still exist, update SysML v2 from them to get a valid file.");
                throw new BridgeException(e.getMessage(), details);
            }
            throw e;
        }
        final List<String> notes = new ArrayList<>(result.notes());
        notes.addAll(brokenLinks(existing, result.files()));
        final Map<Path, String> texts = new LinkedHashMap<>();
        result.files().forEach((file, text) -> texts.put(paths.get(file), text));
        final List<Path> created = result.files().keySet().stream().filter(f -> !existing.containsKey(f)).map(paths::get).toList();
        final List<Path> written = List.copyOf(texts.keySet());
        texts.put(trace, withFile(result.trace(), sysml));
        write(texts);
        return new Report(result, written, created, notes);
    }

    /** Translates and writes the files. Nothing is written if there is a problem. */
    public Report toSysml(Bridge bridge, Path sysml, List<Path> libraries, boolean sourceWins) throws IOException, BridgeException {
        checkTrace(sysml);
        final Map<FileType, Document> existing = existing();
        if (existing.isEmpty()) {
            throw new BridgeException("There are no models in " + trace.getParent(),
                    List.of("expected at least one of " + paths.values().stream().map(p -> p.getFileName().toString()).toList()));
        }
        final Document target = Files.exists(sysml) ? read(sysml) : null;
        final Bridge.Result result = bridge.toSysml(existing, withNeighbours(sysml, target, libraries), target, existingTrace(), sourceWins);
        final Map<Path, String> texts = new LinkedHashMap<>();
        if (target == null || !target.text().equals(result.sysml())) {
            texts.put(sysml, result.sysml());
        }
        final List<Path> written = List.copyOf(texts.keySet());
        texts.put(trace, withFile(result.trace(), sysml));
        write(texts);
        return new Report(result, written, target == null ? List.of(sysml) : List.of(), result.notes());
    }

    /**
     * @param written files that were created or changed, without the trace file
     * @param created those of them that did not exist before
     * @param notes   remarks about the models and the folder
     */
    public record Report(Bridge.Result result, List<Path> written, List<Path> created, List<String> notes) {
    }

    /** The models can only belong to one SysML file; with another one everything would look changed. */
    private void checkTrace(Path sysml) throws IOException, BridgeException {
        final Path known = knownSysmlFile();
        if (known != null && Files.exists(known) && !known.equals(sysml.toAbsolutePath().normalize())) {
            throw new BridgeException("The models already belong to " + known.getFileName(),
                    List.of("use that file or a folder of its own for " + sysml.getFileName(),
                            "to connect them with " + sysml.getFileName() + " instead, delete " + trace.getFileName()));
        }
    }

    private String withFile(String traceText, Path sysml) throws BridgeException {
        final Path file = sysml.toAbsolutePath();
        // On Windows, there is no relative path to another drive.
        final Path shown = file.getRoot().equals(trace.getRoot()) ? trace.getParent().relativize(file) : file;
        return Trace.fromJson(traceText, trace.getFileName().toString()).withFile(shown.toString().replace('\\', '/')).toJson();
    }

    private Map<FileType, Document> existing() throws IOException {
        final Map<FileType, Document> result = new EnumMap<>(FileType.class);
        for (final Map.Entry<FileType, Path> path : paths.entrySet()) {
            if (Files.exists(path.getValue())) {
                result.put(path.getKey(), read(path.getValue()));
            }
        }
        return result;
    }

    private Map<FileType, String> names() {
        final Map<FileType, String> result = new EnumMap<>(FileType.class);
        paths.forEach((file, path) -> result.put(file, path.getFileName().toString()));
        return result;
    }

    private Document existingTrace() throws IOException {
        return Files.exists(trace) ? read(trace) : null;
    }

    /** Other files of the folder, e.g. modification marks, may refer to elements that are gone now. */
    private List<String> brokenLinks(Map<FileType, Document> before, Map<FileType, String> after) throws IOException {
        final List<String> result = new ArrayList<>();
        if (after.isEmpty()) {
            return result;
        }
        try (Stream<Path> files = Files.list(trace.getParent())) {
            for (final Path file : files.filter(f -> f.toString().matches(".*\\.(xmi|system|allocation|aird|usagemodel)")
                    && !paths.containsValue(f)).sorted().toList()) {
                final TreeSet<String> missing = new TreeSet<>();
                final Matcher link = LINK.matcher(Files.readString(file));
                while (link.find()) {
                    for (final Map.Entry<FileType, String> changed : after.entrySet()) {
                        final String id = " id=\"" + link.group(2) + "\"";
                        if (link.group(1).equals(paths.get(changed.getKey()).getFileName().toString()) && before.containsKey(changed.getKey())
                                && before.get(changed.getKey()).text().contains(id) && !changed.getValue().contains(id)) {
                            missing.add(link.group(2));
                        }
                    }
                }
                if (!missing.isEmpty()) {
                    result.add(file.getFileName() + " still refers to elements that were removed: " + String.join(", ", missing));
                }
            }
        }
        return result;
    }

    // ---------------------------------------------------------------------------------------- Files

    static String baseName(Path file) {
        final String name = file.getFileName().toString();
        return name.contains(".") ? name.substring(0, name.lastIndexOf('.')) : name;
    }

    private static Document read(Path file) throws IOException {
        return new Document(file.getFileName().toString(), Files.readString(file));
    }

    /** The given libraries and those SysML files in the same folder whose package the model mentions. */
    private static List<Document> withNeighbours(Path sysml, Document model, List<Path> libraries) throws IOException {
        final Map<Path, Document> result = new LinkedHashMap<>();
        for (final Path file : libraries) {
            result.put(file.toAbsolutePath().normalize(), read(file));
        }
        if (model == null) {
            return List.copyOf(result.values());
        }
        final Map<Path, Document> candidates = new LinkedHashMap<>();
        try (Stream<Path> files = Files.list(sysml.toAbsolutePath().getParent())) {
            for (final Path file : files.filter(f -> f.toString().endsWith(".sysml")).sorted().toList()) {
                if (!file.equals(sysml.toAbsolutePath().normalize()) && !result.containsKey(file)) {
                    candidates.put(file, read(file));
                }
            }
        }
        final List<Document> open = new ArrayList<>(result.values());
        open.add(model);
        while (!open.isEmpty()) {
            final String text = open.remove(0).text();
            for (final Map.Entry<Path, Document> candidate : Map.copyOf(candidates).entrySet()) {
                final Matcher declared = PACKAGE.matcher(candidate.getValue().text());
                if (declared.find() && Pattern.compile("(?<![\\w:])" + Pattern.quote(declared.group(1)) + "\\s*::").matcher(text).find()) {
                    candidates.remove(candidate.getKey());
                    result.put(candidate.getKey(), candidate.getValue());
                    open.add(candidate.getValue());
                }
            }
        }
        return List.copyOf(result.values());
    }

    /** Writes via temporary files, so that a crash never leaves half a model behind. */
    private static void write(Map<Path, String> texts) throws IOException {
        final Map<Path, Path> temporary = new LinkedHashMap<>();
        for (final Map.Entry<Path, String> text : texts.entrySet()) {
            final Path target = text.getKey().toAbsolutePath();
            // Not createTempFile, whose files only their owner may read.
            final Path file = target.resolveSibling(target.getFileName() + "." + ProcessHandle.current().pid() + ".tmp");
            temporary.put(file, target);
            Files.writeString(file, text.getValue());
        }
        for (final Map.Entry<Path, Path> file : temporary.entrySet()) {
            Files.move(file.getKey(), file.getValue(), StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
