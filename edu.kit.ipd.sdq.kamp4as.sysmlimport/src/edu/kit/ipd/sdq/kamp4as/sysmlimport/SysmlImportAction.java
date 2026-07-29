package edu.kit.ipd.sdq.kamp4as.sysmlimport;

import java.io.File;
import java.io.InputStream;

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

import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.ImportedModel;
import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlToHardwareConverter;
import edu.kit.ipd.sdq.kamp4as.arxmlimport.PcmSoftwareWriter;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;

/**
 * Popup action "Import SysML v2 into KAMP4AS" on a {@code *.sysml} file (SysML v2 textual
 * notation). Parses the file ({@link SysmlParser}) and converts it into a KAMP4AS hardware model
 * via the shared {@link ArxmlToHardwareConverter}; {@code hardware.xmi} is written to the same
 * folder (in a prepared example project the model is complete afterwards).
 */
public class SysmlImportAction implements IObjectActionDelegate {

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
            info("Please select exactly ONE .sysml file (SysML v2 textual notation).");
            return;
        }
        try {
            importFile(file);
        } catch (Exception e) {
            e.printStackTrace();
            error("SysML import failed:\n\n" + e + "\n\nSee the Error Log / console for details.");
        }
    }

    private void importFile(IFile file) throws Exception {
        final File source = file.getLocation().toFile();
        final String base = stripExtension(file.getName());

        final ImportedModel model;
        final InputStream in = file.getContents();
        try {
            model = SysmlParser.parse(in);
        } finally {
            in.close();
        }

        final ArxmlToHardwareConverter converter = new ArxmlToHardwareConverter();
        final EEArchitecture arch = converter.toModel(model, base);

        final File target = new File(source.getParentFile(), "hardware.xmi");
        converter.save(arch, target);

        // Write the software part (SWCs + interfaces) as PCM models.
        final PcmSoftwareWriter softwareWriter = new PcmSoftwareWriter();
        final boolean hasSoftware = softwareWriter.hasSoftware(model);
        if (hasSoftware) {
            softwareWriter.write(model, source.getParentFile(), base);
        }

        // Preserve roundtrip info (details not mapped) for the later export.
        final boolean hasRoundtrip = !model.roundtrip.isEmpty();
        if (hasRoundtrip) {
            model.roundtrip.sourceFile = file.getName();
            model.roundtrip.save(new File(source.getParentFile(), base + ".roundtrip"));
        }

        file.getParent().refreshLocal(IResource.DEPTH_INFINITE, null);

        info("SysML imported: " + file.getName() + "\n\n"
                + model.ecus.size() + " nodes, " + model.buses.size() + " buses, "
                + model.signals.size() + " signals, "
                + model.components.size() + " SW components, " + model.interfaces.size() + " interfaces\n\n"
                + "Created: hardware.xmi"
                + (hasSoftware ? " + software.repository + software.system" : "")
                + (hasRoundtrip ? " + " + base + ".roundtrip" : "")
                + " (in the same folder).\n\n"
                + "Draw the deployment (SWC->ECU) in the KAMP4AS deployment diagram, then\n"
                + "run 'Derive KAMP4AS Work Plan' on the folder.");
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
        box.setText("KAMP4AS SysML Import");
        box.setMessage(text);
        box.open();
    }
}
