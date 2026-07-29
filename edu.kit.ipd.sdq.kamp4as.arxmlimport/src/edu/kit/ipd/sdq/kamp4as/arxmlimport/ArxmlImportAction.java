package edu.kit.ipd.sdq.kamp4as.arxmlimport;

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
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;

/**
 * Popup action "Import ARXML into KAMP4AS" on a {@code *.arxml} file (AUTOSAR System
 * Description). Parses the file ({@link ArxmlParser}), converts it into a KAMP4AS hardware model
 * ({@link ArxmlToHardwareConverter}) and writes {@code hardware.xmi} next to the ARXML file
 * &mdash; as the starting point for a KAMP4AS scenario folder.
 *
 * <p>Every failure case reports through a dialog; nothing fails silently.</p>
 */
public class ArxmlImportAction implements IObjectActionDelegate {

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
        final IFile file = selectedArxml();
        if (file == null) {
            info("Please select exactly ONE .arxml file (AUTOSAR System Description).");
            return;
        }
        try {
            importFile(file);
        } catch (Exception e) {
            e.printStackTrace();
            error("ARXML import failed:\n\n" + e + "\n\nSee the Error Log / console for details.");
        }
    }

    private void importFile(IFile file) throws Exception {
        final File source = file.getLocation().toFile();
        final String base = stripExtension(file.getName());

        final ImportedModel model;
        final InputStream in = file.getContents();
        try {
            model = ArxmlParser.parse(in);
        } finally {
            in.close();
        }

        final ArxmlToHardwareConverter converter = new ArxmlToHardwareConverter();
        final EEArchitecture arch = converter.toModel(model, base);

        // Place hardware.xmi into the source folder -> in a prepared example project
        // (deployment.xmi/modificationmarks.xmi present) the model is complete afterwards.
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

        info("ARXML imported: " + file.getName() + "\n\n"
                + model.ecus.size() + " ECUs, " + model.buses.size() + " buses, "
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

    private IFile selectedArxml() {
        if (!(selection instanceof IStructuredSelection)) {
            return null;
        }
        final IStructuredSelection structured = (IStructuredSelection) selection;
        if (structured.size() != 1) {
            return null;
        }
        final Object first = structured.getFirstElement();
        if (first instanceof IFile && "arxml".equalsIgnoreCase(((IFile) first).getFileExtension())) {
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
        box.setText("KAMP4AS ARXML Import");
        box.setMessage(text);
        box.open();
    }
}
