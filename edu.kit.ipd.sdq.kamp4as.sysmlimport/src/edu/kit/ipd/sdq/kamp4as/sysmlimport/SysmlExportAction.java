package edu.kit.ipd.sdq.kamp4as.sysmlimport;

import java.io.File;

import org.eclipse.core.resources.IFile;
import org.eclipse.core.resources.IResource;
import org.eclipse.jface.action.IAction;
import org.eclipse.jface.viewers.ISelection;
import org.eclipse.jface.viewers.IStructuredSelection;
import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.MessageBox;
import org.eclipse.ui.IObjectActionDelegate;
import org.eclipse.ui.IWorkbenchPart;
import org.eclipse.ui.PlatformUI;

/**
 * Popup action "Export KAMP4AS to SysML v2" on a {@code *.sysml} file. Reads the KAMP4AS models
 * of the folder and writes a {@code <base>-export.sysml} via {@link SysmlExporter} &mdash;
 * including the deployment ({@code Allocation} parts) and the additional information preserved
 * in the {@code .roundtrip} file.
 */
public class SysmlExportAction implements IObjectActionDelegate {

    private ISelection selection;

    @Override
    public void setActivePart(IAction action, IWorkbenchPart targetPart) {
        // no state required
    }

    @Override
    public void selectionChanged(IAction action, ISelection selection) {
        this.selection = selection;
    }

    @Override
    public void run(IAction action) {
        final IFile file = selectedSysml();
        if (file == null) {
            info("Please select exactly ONE .sysml file in the scenario folder.");
            return;
        }
        try {
            final File folder = file.getLocation().toFile().getParentFile();
            final String base = stripExtension(file.getName());
            final File target = new SysmlExporter().exportToFile(folder, base);
            file.getParent().refreshLocal(IResource.DEPTH_INFINITE, null);
            info("SysML exported (incl. deployment): " + target.getName() + "\n\n"
                    + "Contains nodes, buses, signals, software (SwComponent/SwInterface) and the\n"
                    + "deployment as Allocation parts, plus the preserved additional parts.");
        } catch (Exception e) {
            e.printStackTrace();
            error("SysML export failed:\n\n" + e + "\n\nSee the Error Log / console for details.");
        }
    }

    // ------------------------------------------------------------ Helpers

    private IFile selectedSysml() {
        if (!(selection instanceof IStructuredSelection)) {
            return null;
        }
        final IStructuredSelection structured = (IStructuredSelection) selection;
        if (structured.size() != 1) {
            return null;
        }
        final Object first = structured.getFirstElement();
        if (first instanceof IFile && "sysml".equalsIgnoreCase(((IFile) first).getFileExtension())) {
            return (IFile) first;
        }
        return null;
    }

    private String stripExtension(String fileName) {
        final int dot = fileName.lastIndexOf('.');
        return dot > 0 ? fileName.substring(0, dot) : fileName;
    }

    private void info(String text) {
        message(text, SWT.ICON_INFORMATION);
    }

    private void error(String text) {
        message(text, SWT.ICON_ERROR);
    }

    private void message(String text, int style) {
        final MessageBox box = new MessageBox(
                PlatformUI.getWorkbench().getActiveWorkbenchWindow().getShell(), style);
        box.setText("KAMP4AS SysML Export");
        box.setMessage(text);
        box.open();
    }
}
