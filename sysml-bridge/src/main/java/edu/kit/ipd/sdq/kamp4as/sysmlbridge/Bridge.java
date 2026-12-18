package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.FileType;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Kind;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Merge;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Model;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.ModelReader;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.ModelWriter;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.Positions;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml.Known;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml.SysmlEditor;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml.SysmlModel;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml.SysmlWorkspace;

/**
 * Translates between a SysML v2 file and the models of Palladio and KAMP4AS, in both directions,
 * without losing what only one of them can express. Works on texts; {@link Folder} adds the files.
 */
public final class Bridge {

    /** A file by name (for messages and references) and content. */
    public record Document(String name, String text) {
    }

    /**
     * Result of a translation.
     *
     * @param files   new contents of the model files, only those that changed; empty after {@link #toSysml}
     * @param sysml   new content of the SysML file
     * @param trace   new content of the trace file
     * @param changes what was changed in the target; empty if it was already up to date
     * @param pending changes of the target that the source does not have yet
     * @param notes   further remarks
     * @param kept    content that only the source language can express, for information
     */
    public record Result(Map<FileType, String> files, String sysml, String trace, List<String> changes, List<String> pending,
            List<String> notes, List<String> kept) {
    }

    private final SysmlWorkspace workspace = new SysmlWorkspace();

    /**
     * SysML to Palladio and KAMP4AS.
     *
     * @param sysml      the SysML file
     * @param libraries  further SysML files it refers to
     * @param files      the existing model files
     * @param names      names of all model files, also of those that are still to be written
     * @param trace      the existing trace file, or {@code null}
     * @param sourceWins whether SysML decides where both sides contradict each other
     */
    public Result toPalladio(Document sysml, List<Document> libraries, Map<FileType, Document> files,
            Map<FileType, String> names, Document trace, boolean sourceWins) throws BridgeException {
        final Trace last = trace == null ? null : Trace.fromJson(trace.text(), trace.name());
        final Model lastCommon = last == null ? new Model() : last.common();
        final Model existing = files.isEmpty() ? new Model() : ModelReader.read(files, lastCommon.all());
        final SysmlModel source = new SysmlModel(workspace.open(sysml.name(), sysml.text(), texts(libraries)), known(last, existing));
        final List<String> notes = new ArrayList<>(source.notes);

        // Files whose content does not occur in SysML at all are left alone.
        final boolean software = files.containsKey(FileType.REPOSITORY) || source.hasRepository();
        final Model content = software ? source.model : source.model.filter(e -> e.kind() != Kind.REPOSITORY);
        final Set<FileType> scope = content.files();
        files.keySet().stream().filter(f -> !scope.contains(f)).forEach(f -> notes.add(files.get(f).name()
                + " was left alone because " + sysml.name() + " has no " + Kind.rootOf(f).label()));
        final Model target = existing.filter(e -> scope.contains(e.kind().file));
        // A file that is gone is written again from SysML, so there is nothing to compare with.
        final Model base = lastCommon.filter(e -> scope.contains(e.kind().file) && files.containsKey(e.kind().file));

        final Merge merge = merge(base, content, target, sourceWins);
        final Map<FileType, String> result = new EnumMap<>(FileType.class);
        if (!merge.changes.isEmpty() || !files.keySet().containsAll(scope)) {
            ModelWriter.write(merge.merged, names).forEach((file, text) -> {
                final boolean changed = !files.containsKey(file) || !merge.merged.filter(e -> e.kind().file == file)
                        .differences(target.filter(e -> e.kind().file == file)).isEmpty();
                // Elements without id are referred to by their position, which may have changed in another file.
                if (changed || !Positions.in(text).equals(Positions.in(files.get(file).text()))) {
                    final boolean windows = files.containsKey(file) && files.get(file).text().contains("\r\n");
                    result.put(file, windows ? text.replace("\n", "\r\n") : text);
                }
            });
        }
        final Model common = withOutside(merge.common, lastCommon, scope);
        return new Result(result, sysml.text(), Trace.of(common, source.known(), sysml.text()).toJson(), merge.changes,
                merge.pending, notes, source.unmapped());
    }

    /**
     * Palladio and KAMP4AS to SysML.
     *
     * @param files      the model files
     * @param libraries  further SysML files the SysML file refers to
     * @param sysml      the existing SysML file, or {@code null} to take it from the trace or create a new one
     * @param trace      the existing trace file, or {@code null}
     * @param sourceWins whether the model files decide where both sides contradict each other
     */
    public Result toSysml(Map<FileType, Document> files, List<Document> libraries, Document sysml, Document trace,
            boolean sourceWins) throws BridgeException {
        final Trace last = trace == null ? null : Trace.fromJson(trace.text(), trace.name());
        final Model lastCommon = last == null ? new Model() : last.common();
        final Model source = ModelReader.read(files, lastCommon.all());
        final List<String> notes = new ArrayList<>();
        String before = sysml == null ? null : sysml.text();
        if (before == null && last != null && last.sysml() != null) {
            before = last.sysml();
            notes.add("the SysML file was restored from the trace file");
        }
        final boolean create = before == null;
        if (create) {
            before = SysmlEditor.skeleton(source);
        }
        final SysmlModel target = new SysmlModel(workspace.open(sysml == null ? "the new SysML file" : sysml.name(), before,
                texts(libraries)), known(last, source));
        notes.addAll(target.notes);

        // What belongs to a file that does not exist is left alone.
        final Set<FileType> scope = source.files();
        target.model.files().stream().filter(f -> !scope.contains(f) && (f != FileType.REPOSITORY || target.hasRepository()))
                .forEach(f -> notes.add("the " + Kind.rootOf(f).label() + " was left alone because there is no " + f.defaultName));
        final Model inScope = target.model.filter(e -> scope.contains(e.kind().file));
        final Model base = create ? inScope : lastCommon.filter(e -> scope.contains(e.kind().file));
        final Merge merge = merge(base, source, inScope, sourceWins);
        final Model wanted = withOutside(merge.merged, target.model, scope);
        String after = before;
        SysmlModel result = target;
        if (!merge.changes.isEmpty()) {
            after = SysmlEditor.apply(target, wanted, workspace.namesInLibraries());
            result = reopen(after, libraries, target);
            // Ids are derived from names, so a new name may call for an explicit id. That one may in turn
            // be what a neighbour would have got so far.
            final Set<String> lostBefore = target.keysMissingInText();
            for (Set<String> lost = result.keysMissingInText(); !lostBefore.containsAll(lost); lost = result.keysMissingInText()) {
                lost.removeAll(lostBefore);
                after = SysmlEditor.writeIds(result, lost);
                result = reopen(after, libraries, target);
            }
        }

        // Nothing is written unless the result says exactly what it should.
        final List<String> differences = new ArrayList<>(wanted.differences(result.model));
        differences.addAll(target.redirectedReferences(result));
        if (!differences.isEmpty()) {
            throw new IllegalStateException("Internal error: the changed SysML file does not say what it should: " + differences);
        }
        return new Result(Map.of(), after, Trace.of(withOutside(merge.common, lastCommon, scope), result.known(), after).toJson(),
                merge.changes, merge.pending, notes, palladioOnly(source));
    }

    private SysmlModel reopen(String changed, List<Document> libraries, SysmlModel before) throws BridgeException {
        return new SysmlModel(workspace.open("the changed SysML file", changed, texts(libraries)), before.known());
    }

    private static Map<String, String> texts(Collection<Document> documents) {
        final Map<String, String> result = new LinkedHashMap<>();
        documents.forEach(d -> result.put(d.name(), d.text()));
        return result;
    }

    private static Merge merge(Model base, Model source, Model target, boolean sourceWins) throws BridgeException {
        final Merge merge = new Merge(base, source, target, sourceWins);
        if (!merge.conflicts.isEmpty()) {
            throw new Conflict(merge.conflicts);
        }
        return merge;
    }

    /** Elements whose ids are known: from the trace, or else from the models if names match. */
    private static List<Known> known(Trace trace, Model model) {
        return trace != null ? trace.known() : model.all().stream()
                .map(e -> new Known(e, e.kind().isRelation() ? null : e.name(), null)).toList();
    }

    private static Model withOutside(Model inside, Model all, Set<FileType> scope) {
        final Model result = new Model(inside.all());
        all.all().stream().filter(e -> !scope.contains(e.kind().file)).forEach(result::add);
        return result;
    }

    private static final Pattern REST_CHILD = Pattern.compile("(?m)^  <([A-Za-z]+)");

    /** What is embedded in SysML as Palladio content, by kind. */
    private static List<String> palladioOnly(Model model) {
        final Map<String, Integer> counts = new TreeMap<>();
        for (final Element element : model.all()) {
            final Matcher matcher = REST_CHILD.matcher(element.rest() == null ? "" : element.rest());
            while (matcher.find()) {
                counts.merge(matcher.group(1), 1, Integer::sum);
            }
        }
        return counts.entrySet().stream().map(e -> e.getValue() + " x " + e.getKey().replaceAll("_+[A-Za-z]+$", "")).toList();
    }
}
