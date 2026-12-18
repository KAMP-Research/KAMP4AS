package edu.kit.ipd.sdq.kamp4as.sysmlbridge.ui;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.eclipse.core.runtime.FileLocator;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.OperationCanceledException;
import org.eclipse.core.runtime.URIUtil;
import org.osgi.framework.Bundle;
import org.osgi.framework.FrameworkUtil;

/**
 * Runs the stand-alone program sysml-bridge ({@code lib/sysml-bridge.jar}) with the Java that Eclipse
 * runs on. A process of its own keeps its EMF version and its memory apart from Eclipse.
 */
final class BridgeProcess {

    /** Exit codes of sysml-bridge, see {@code Main} there. */
    static final int DONE = 0;
    static final int CONFLICT = 3;

    private static final String JAR = "lib/sysml-bridge.jar";

    /** What the program printed and how it ended. */
    record Result(int exitCode, String output) {
    }

    private BridgeProcess() {
    }

    static Result run(File folder, List<String> arguments, IProgressMonitor monitor) throws IOException {
        final List<String> command = new ArrayList<>(List.of(java().getPath(), "-Xmx2g", "-jar", jar().getPath()));
        command.addAll(arguments);
        final Process process = new ProcessBuilder(command).directory(folder).redirectErrorStream(true).start();
        process.getOutputStream().close();
        final StringBuilder output = new StringBuilder();
        final Thread reader = new Thread(() -> collect(process, output), "sysml-bridge output");
        reader.start();
        try {
            while (!process.waitFor(200, TimeUnit.MILLISECONDS)) {
                if (monitor.isCanceled()) {
                    process.destroyForcibly();
                    throw new OperationCanceledException();
                }
            }
            reader.join();
        } catch (InterruptedException e) {
            process.destroyForcibly();
            throw new OperationCanceledException();
        }
        return new Result(process.exitValue(), output.toString().strip());
    }

    private static void collect(Process process, StringBuilder output) {
        try (BufferedReader in = process.inputReader(StandardCharsets.UTF_8)) {
            for (String line = in.readLine(); line != null; line = in.readLine()) {
                // Java reports variables such as JAVA_TOOL_OPTIONS on the same stream.
                if (!line.startsWith("Picked up ")) {
                    output.append(line).append('\n');
                }
            }
        } catch (IOException e) {
            output.append(e).append('\n');
        }
    }

    private static File java() {
        final File bin = new File(System.getProperty("java.home"), "bin");
        final File windows = new File(bin, "java.exe");
        return windows.exists() ? windows : new File(bin, "java");
    }

    private static File jar() throws IOException {
        final Bundle bundle = FrameworkUtil.getBundle(BridgeProcess.class);
        final URL entry = bundle.getEntry(JAR);
        if (entry == null) {
            throw new IOException(JAR + " is missing in " + bundle.getSymbolicName()
                    + ". Build the project sysml-bridge and copy its jar there.");
        }
        try {
            return URIUtil.toFile(URIUtil.toURI(FileLocator.toFileURL(entry)));
        } catch (URISyntaxException e) {
            throw new IOException(e);
        }
    }
}
