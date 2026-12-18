package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Command line of sysml-bridge. Exit codes: 0 done, 1 wrong usage or I/O error, 2 nothing written
 * because of a problem in the models, 3 nothing written because both sides contradict each other.
 */
public final class Main {

    private static final String USAGE = """
            Translates between SysML v2 and the models of Palladio and KAMP4AS without losing what only one of them can express.

              sysml-bridge to-palladio <model.sysml> [<folder>] [--lib <file.sysml>]... [--source-wins]
              sysml-bridge to-sysml <folder> [<model.sysml>] [--lib <file.sysml>]... [--source-wins]

            <folder> holds software.repository, software.system, hardware.xmi and deployment.xmi, or some of them.
            Instead of the folder, a PCM repository can be given. By default it is the folder of the SysML file.
            An existing target is updated: changes made on both sides are merged. With --source-wins, the first
            file decides where they contradict each other.
            The trace file *.bridge.json belongs to the models; keep and version it with them.
            """;

    private Main() {
    }

    public static void main(String[] args) {
        System.exit(run(args, new PrintStream(System.out, true, StandardCharsets.UTF_8),
                new PrintStream(System.err, true, StandardCharsets.UTF_8)));
    }

    static int run(String[] args, PrintStream out, PrintStream err) {
        final List<Path> files = new ArrayList<>();
        final List<Path> libraries = new ArrayList<>();
        boolean sourceWins = false;
        boolean wrong = false;
        for (int i = 1; i < args.length; i++) {
            if ("--lib".equals(args[i]) && i + 1 < args.length) {
                libraries.add(Path.of(args[++i]));
            } else if ("--source-wins".equals(args[i])) {
                sourceWins = true;
            } else if (args[i].startsWith("--")) {
                wrong = true;
            } else {
                files.add(Path.of(args[i]).toAbsolutePath().normalize());
            }
        }
        final boolean toPalladio = args.length > 0 && "to-palladio".equals(args[0]);
        if (wrong || !toPalladio && !(args.length > 0 && "to-sysml".equals(args[0])) || files.isEmpty() || files.size() > 2) {
            err.print(USAGE);
            return 1;
        }
        try {
            final Folder.Report report;
            if (toPalladio) {
                final Path sysml = files.get(0);
                final Path location = files.size() > 1 ? files.get(1) : sysml.getParent();
                Files.createDirectories(location.getFileName().toString().endsWith(".repository") ? location.getParent() : location);
                report = new Folder(location).toPalladio(new Bridge(), sysml, libraries, sourceWins);
            } else {
                final Folder folder = new Folder(files.get(0));
                final Path known = folder.knownSysmlFile();
                report = folder.toSysml(new Bridge(), files.size() > 1 ? files.get(1) : known != null ? known : folder.usualSysmlFile(),
                        libraries, sourceWins);
            }
            print(report, out);
            return 0;
        } catch (BridgeException e) {
            err.println("Nothing written. " + e.getMessage() + (e.details().isEmpty() ? "" : ":"));
            e.details().forEach(d -> err.println("  - " + d));
            if (e instanceof Conflict) {
                err.println("Change one side, or repeat with --source-wins to let the first file decide.");
            }
            return e instanceof Conflict ? 3 : 2;
        } catch (IOException e) {
            err.println("Cannot read or write: " + e);
            return 1;
        } catch (RuntimeException e) {
            err.println("Nothing written. This is an error in sysml-bridge, please report it:");
            e.printStackTrace(err);
            return 1;
        }
    }

    private static void print(Folder.Report report, PrintStream out) {
        if (report.written().isEmpty()) {
            out.println("Already up to date");
        }
        report.written().forEach(f -> out.println((report.created().contains(f) ? "Created " : "Updated ") + f));
        // For new files, "added" lines for every element would only be noise.
        final List<String> changes = report.written().equals(report.created()) ? List.of() : report.result().changes();
        print(out, "Changes", changes);
        print(out, "Not yet in the source, run the other direction to transfer", report.result().pending());
        print(out, "Notes", report.notes());
        print(out, "Without counterpart in the target language, preserved for the way back", report.result().kept());
    }

    private static void print(PrintStream out, String title, List<String> lines) {
        if (!lines.isEmpty()) {
            out.println(title + ":");
            lines.forEach(l -> out.println("  - " + l));
        }
    }
}
