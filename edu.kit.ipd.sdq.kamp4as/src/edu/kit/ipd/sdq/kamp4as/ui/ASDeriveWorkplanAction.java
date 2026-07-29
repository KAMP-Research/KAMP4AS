package edu.kit.ipd.sdq.kamp4as.ui;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.core.resources.IContainer;
import org.eclipse.core.resources.IFile;
import org.eclipse.core.resources.IProject;
import org.eclipse.core.resources.IResource;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.jface.action.IAction;
import org.eclipse.jface.viewers.ISelection;
import org.eclipse.jface.viewers.IStructuredSelection;
import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.MessageBox;
import org.eclipse.ui.IObjectActionDelegate;
import org.eclipse.ui.IWorkbenchPart;
import org.eclipse.ui.PlatformUI;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.ChangePropagationStep;
import edu.kit.ipd.sdq.kamp4is.model.modificationmarks.AbstractISModificationRepository;
import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.ASChangePropagationAnalysis;
import edu.kit.ipd.sdq.kamp4as.core.ASWorkplanEnrichment;
import edu.kit.ipd.sdq.kamp4as.export.PropagationGraphExporter;
import edu.kit.ipd.sdq.kamp4as.export.WorkplanExcelExporter;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASFieldOfActivityAnnotationRepository;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications;

/**
 * Popup action "Derive KAMP4AS Work Plan" on a SCENARIO folder (e.g.
 * {@code edu.kit.ipd.sdq.kamp4as.example.safety}).
 *
 * <p>Unlike the base/target-oriented KAMP base action, KAMP4AS works seed-based on ONE
 * folder containing the files {@code hardware.xmi}, {@code deployment.xmi},
 * {@code modificationmarks.xmi} (seed), optionally {@code fieldofactivity.xmi} as well as
 * the PCM models {@code *.repository} / {@code *.system}. Result:
 * {@code workplan-kamp4as.csv} (actions including field-of-activity artifacts) and
 * {@code modificationmarks-derived.xmi} (seed + derived marks) in the same folder.</p>
 *
 * <p>Every failure case reports through a dialog &mdash; nothing fails silently.</p>
 */
public class ASDeriveWorkplanAction implements IObjectActionDelegate {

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
        try {
            final IContainer folder = selectedContainer();
            if (folder == null) {
                info("Please select exactly ONE scenario folder (e.g. edu.kit.ipd.sdq.kamp4as.example.safety)\n"
                        + "containing hardware.xmi, deployment.xmi and modificationmarks.xmi.");
                return;
            }
            derive(folder);
        } catch (Exception e) {
            e.printStackTrace();
            error("KAMP4AS work plan derivation failed:\n\n" + e + "\n\nSee the Error Log / console for details.");
        }
    }

    // ------------------------------------------------------------------ Core

    private void derive(IContainer folder) throws Exception {
        // 1) Collect files
        final IFile hardwareFile = fileByName(folder, "hardware.xmi");
        final IFile deploymentFile = fileByName(folder, "deployment.xmi");
        final IFile marksFile = fileByName(folder, "modificationmarks.xmi");
        final IFile foaFile = fileByName(folder, "fieldofactivity.xmi");
        final IFile repositoryFile = fileByExtension(folder, "repository");
        final IFile systemFile = fileByExtension(folder, "system");
        // Optional user-defined SOFTWARE seeds in KAMP4IS format (extension
        // ".modificationmarks" per KAMP convention, e.g. software.modificationmarks)
        final IFile swMarksFile = fileByExtension(folder, "modificationmarks");

        final List<String> missing = new ArrayList<String>();
        if (hardwareFile == null) {
            missing.add("hardware.xmi");
        }
        if (marksFile == null) {
            missing.add("modificationmarks.xmi (seed)");
        }
        if (!missing.isEmpty()) {
            info("Missing in folder '" + folder.getName() + "': " + missing
                    + "\n\nPlease select a scenario folder of the example project.");
            return;
        }

        // 2) Load models in ONE ResourceSet (cross references hardware.xmi#...,
        //    software.system#... resolve via relative platform:/resource URIs)
        final ResourceSet rs = new ResourceSetImpl();
        rs.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());

        final EEArchitecture hardware = (EEArchitecture) root(rs, hardwareFile);
        final ASModificationRepository marks = (ASModificationRepository) root(rs, marksFile);
        final ASDeployment deployment = deploymentFile != null ? (ASDeployment) root(rs, deploymentFile) : null;
        final ASFieldOfActivityAnnotationRepository foa =
                foaFile != null ? (ASFieldOfActivityAnnotationRepository) root(rs, foaFile) : null;
        final org.palladiosimulator.pcm.repository.Repository pcmRepository = repositoryFile != null
                ? (org.palladiosimulator.pcm.repository.Repository) root(rs, repositoryFile) : null;
        final org.palladiosimulator.pcm.system.System pcmSystem = systemFile != null
                ? (org.palladiosimulator.pcm.system.System) root(rs, systemFile) : null;
        final AbstractISModificationRepository<?> softwareMarks = swMarksFile != null
                ? (AbstractISModificationRepository<?>) root(rs, swMarksFile) : null;
        EcoreUtil.resolveAll(rs);

        // 3) Build version + propagate to fixpoint (software seeds are propagated
        //    SW-internally beforehand by the analysis, if present)
        final ASArchitectureVersion version = new ASArchitectureVersion(folder.getName(),
                pcmRepository, pcmSystem, softwareMarks, hardware, deployment, marks, foa);
        new ASChangePropagationAnalysis().runChangePropagationAnalysis(version);

        // 4) Derive work plan (marks -> activities, enriched with FoA artifacts)
        final ASWorkplanEnrichment enrichment = new ASWorkplanEnrichment(foa);
        final List<String[]> rows = new ArrayList<String[]>();
        int hwMarks = collectHardwareRows(marks, enrichment, rows);
        int swMarks = collectSoftwareRows(version, rows);

        // 5) Write results + refresh folder
        final File dir = folder.getLocation().toFile();
        final File out = new File(dir, "workplan-kamp4as.csv");
        writeCsv(out, rows);
        saveDerivedMarks(rs, folder, marks);
        final String exportNote = writeExports(dir, rows, hardware, marks);
        folder.refreshLocal(IResource.DEPTH_ONE, null);

        info("KAMP4AS work plan derived for '" + folder.getName() + "'.\n\n"
                + "Hardware/deployment marks: " + hwMarks + "\n"
                + "Software marks (KAMP4IS):  " + swMarks + "\n\n"
                + "Results in folder:\n"
                + "  workplan-kamp4as.csv\n"
                + "  workplan-kamp4as.xlsx\n"
                + "  propagation.dot / propagation.puml\n"
                + "  modificationmarks-derived.xmi (seed + derived marks)" + exportNote);
    }

    /** Work plan column header (identical to the CSV) for the Excel export. */
    private static final String[] WORKPLAN_HEADER =
            { "Domain", "Action", "Element", "Details", "Artifact", "Role", "Toolchain" };

    /**
     * Additional outputs via the export plugin: work plan as {@code .xlsx} plus the
     * propagation topology as Graphviz {@code .dot} and {@code .puml}. Best effort &mdash; a
     * failure here does not invalidate the CSV/XMI already written.
     */
    private String writeExports(File dir, List<String[]> rows, EEArchitecture hardware,
            ASModificationRepository marks) {
        try {
            new WorkplanExcelExporter().write(new File(dir, "workplan-kamp4as.xlsx"), WORKPLAN_HEADER, rows);
            new PropagationGraphExporter().export(hardware, marks,
                    new File(dir, "propagation.dot"), new File(dir, "propagation.puml"));
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "\n\n(Note: Excel/graph export skipped: " + e + ")";
        }
    }

    /** All HW marks (seed + propagation steps) as CSV rows, including FoA artifacts. */
    private int collectHardwareRows(ASModificationRepository marks, ASWorkplanEnrichment enrichment,
            List<String[]> rows) {
        final List<EObject> allMarks = new ArrayList<EObject>();
        final ASSeedModifications seed = marks.getSeedModifications();
        if (seed != null) {
            allMarks.addAll(seed.eContents());
        }
        for (final ChangePropagationStep step : marks.getChangePropagationSteps()) {
            allMarks.addAll(step.eContents());
        }
        for (final EObject mark : allMarks) {
            final EObject element = affectedElement(mark);
            final String elementLabel = label(element);
            rows.add(new String[] { "Hardware", mark.eClass().getName(), elementLabel,
                    flags(mark), "", "", "" });
            for (final ActivityArtifact artifact : enrichment.artifactsFor(element)) {
                rows.add(new String[] { "Hardware", "  -> Artifact", elementLabel, "",
                        artifact.eClass().getName() + ": " + nullSafe(artifact.getEntityName()),
                        String.valueOf(artifact.getResponsibleRole()),
                        nullSafe(artifact.getToolChain()) });
            }
        }
        return allMarks.size();
    }

    /** SW marks from the inherited KAMP4IS repository (after delegation through the bridge). */
    private int collectSoftwareRows(ASArchitectureVersion version, List<String[]> rows) {
        int count = 0;
        if (version.getModificationMarkRepository() == null) {
            return 0;
        }
        // User-defined SW seeds (ISSeedModifications) first ...
        if (version.getModificationMarkRepository().getSeedModifications() != null) {
            for (final EObject mark : version.getModificationMarkRepository()
                    .getSeedModifications().eContents()) {
                rows.add(new String[] { "Software", mark.eClass().getName() + " (seed)",
                        label(affectedElement(mark)), flags(mark), "", "", "" });
                count++;
            }
        }
        // ... then the derived marks of the IS propagation steps
        for (final ChangePropagationStep step : version.getModificationMarkRepository()
                .getChangePropagationSteps()) {
            for (final EObject mark : step.eContents()) {
                rows.add(new String[] { "Software", mark.eClass().getName(),
                        label(affectedElement(mark)), flags(mark), "", "", "" });
                count++;
            }
        }
        return count;
    }

    // ----------------------------------------------------------- EMF helpers

    private EObject root(ResourceSet rs, IFile file) {
        final URI uri = URI.createPlatformResourceURI(file.getFullPath().toString(), true);
        final Resource resource = rs.getResource(uri, true);
        if (resource.getContents().isEmpty()) {
            throw new IllegalStateException("Empty model file: " + file.getFullPath());
        }
        return resource.getContents().get(0);
    }

    /** Save seed + derived marks as a separate file (the original seed stays unchanged). */
    private void saveDerivedMarks(ResourceSet rs, IContainer folder, ASModificationRepository marks)
            throws Exception {
        final URI uri = URI.createPlatformResourceURI(
                folder.getFullPath().append("modificationmarks-derived.xmi").toString(), true);
        final Resource derived = rs.createResource(uri);
        derived.getContents().add(marks); // re-hangs the repo (in memory) into the new resource
        final Map<Object, Object> options = new LinkedHashMap<Object, Object>();
        options.put(org.eclipse.emf.ecore.xmi.XMLResource.OPTION_ENCODING, "UTF-8");
        derived.save(options);
    }

    private EObject affectedElement(EObject mark) {
        final EStructuralFeature feature = mark.eClass().getEStructuralFeature("affectedElement");
        return feature != null ? (EObject) mark.eGet(feature) : null;
    }

    /** Set boolean flags + non-NONE enums of a mark as short text. */
    private String flags(EObject mark) {
        final StringBuilder sb = new StringBuilder();
        for (final EAttribute attr : mark.eClass().getEAllAttributes()) {
            final Object value = mark.eGet(attr);
            if (value instanceof Boolean && ((Boolean) value).booleanValue()) {
                append(sb, attr.getName());
            } else if (value instanceof Enumerator && !"NONE".equals(value.toString())
                    && !"NODECISION".equals(value.toString())) {
                append(sb, attr.getName() + "=" + value);
            }
        }
        return sb.toString();
    }

    private String label(EObject element) {
        if (element == null) {
            return "(no element)";
        }
        for (final String featureName : new String[] { "entityName", "id" }) {
            final EStructuralFeature feature = element.eClass().getEStructuralFeature(featureName);
            if (feature != null) {
                final Object value = element.eGet(feature);
                if (value != null && !value.toString().isEmpty()) {
                    return value + " [" + element.eClass().getName() + "]";
                }
            }
        }
        return "[" + element.eClass().getName() + "]";
    }

    // ------------------------------------------------------------ IO/UI helpers

    private void writeCsv(File out, List<String[]> rows) throws Exception {
        final Writer writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(out), StandardCharsets.UTF_8));
        try {
            writer.write("Domain;Action;Element;Details;Artifact;Role;Toolchain\r\n");
            for (final String[] row : rows) {
                final StringBuilder line = new StringBuilder();
                for (int i = 0; i < row.length; i++) {
                    if (i > 0) {
                        line.append(';');
                    }
                    line.append(row[i] == null ? "" : row[i].replace(';', ','));
                }
                writer.write(line.toString());
                writer.write("\r\n");
            }
        } finally {
            writer.close();
        }
    }

    private IContainer selectedContainer() {
        if (!(selection instanceof IStructuredSelection)) {
            return null;
        }
        final IStructuredSelection structured = (IStructuredSelection) selection;
        if (structured.size() != 1) {
            return null;
        }
        final Object first = structured.getFirstElement();
        if (first instanceof IContainer) {
            return (IContainer) first;
        }
        if (first instanceof IProject) {
            return (IProject) first;
        }
        return null;
    }

    private IFile fileByName(IContainer folder, String name) throws Exception {
        for (final IResource member : folder.members()) {
            if (member instanceof IFile && member.getName().equals(name)) {
                return (IFile) member;
            }
        }
        return null;
    }

    private IFile fileByExtension(IContainer folder, String extension) throws Exception {
        for (final IResource member : folder.members()) {
            if (member instanceof IFile && extension.equals(member.getFileExtension())) {
                return (IFile) member;
            }
        }
        return null;
    }

    private void append(StringBuilder sb, String text) {
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(text);
    }

    private String nullSafe(String value) {
        return value == null ? "" : value;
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
        box.setText("KAMP4AS");
        box.setMessage(text);
        box.open();
    }
}
