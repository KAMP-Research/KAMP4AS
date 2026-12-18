package edu.kit.ipd.sdq.kamp4as.sysmlbridge.ui;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.core.resources.IContainer;
import org.eclipse.core.resources.IFile;
import org.eclipse.core.resources.IResource;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.OperationCanceledException;
import org.eclipse.core.runtime.Status;
import org.eclipse.core.runtime.jobs.Job;
import org.eclipse.swt.widgets.Display;

/** Synchronizes the models of a folder with a SysML file in one direction and shows the result. */
final class BridgeJob extends Job {

    private final IContainer folder;
    /** The SysML file; {@code null} for the one that belongs to the models. */
    private final IFile sysml;
    private final boolean toSysml;
    private final boolean sourceWins;

    BridgeJob(IContainer folder, IFile sysml, boolean toSysml, boolean sourceWins) {
        super(toSysml ? "Updating SysML v2 from the models in " + folder.getName()
                : "Updating the models in " + folder.getName() + " from " + sysml.getName());
        this.folder = folder;
        this.sysml = sysml;
        this.toSysml = toSysml;
        this.sourceWins = sourceWins;
        setUser(true);
        setRule(folder);
    }

    @Override
    protected IStatus run(IProgressMonitor monitor) {
        monitor.beginTask("Loading the SysML v2 library and translating", IProgressMonitor.UNKNOWN);
        final File directory = folder.getLocation().toFile();
        final List<String> arguments = new ArrayList<>();
        arguments.add(toSysml ? "to-sysml" : "to-palladio");
        if (!toSysml) {
            arguments.add(sysml.getLocation().toOSString());
        }
        arguments.add(directory.getPath());
        if (toSysml && sysml != null) {
            arguments.add(sysml.getLocation().toOSString());
        }
        if (sourceWins) {
            arguments.add("--source-wins");
        }
        try {
            final BridgeProcess.Result result = BridgeProcess.run(directory, arguments, monitor);
            folder.refreshLocal(IResource.DEPTH_INFINITE, null);
            final String output = result.output().replace(directory.getPath() + File.separator, "");
            Display.getDefault().asyncExec(() -> show(result.exitCode(), output));
            return Status.OK_STATUS;
        } catch (OperationCanceledException e) {
            return Status.CANCEL_STATUS;
        } catch (IOException | CoreException e) {
            return Status.error("sysml-bridge could not be run", e);
        } finally {
            monitor.done();
        }
    }

    private void show(int exitCode, String output) {
        if (exitCode == BridgeProcess.CONFLICT) {
            if (ResultDialog.askForWinner(output, toSysml)) {
                new BridgeJob(folder, sysml, toSysml, true).schedule();
            }
        } else {
            ResultDialog.show(output, exitCode == BridgeProcess.DONE, toSysml);
        }
    }
}
