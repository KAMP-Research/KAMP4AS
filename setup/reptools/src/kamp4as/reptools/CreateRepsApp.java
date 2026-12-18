package kamp4as.reptools;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.eclipse.core.resources.IProject;
import org.eclipse.core.resources.IProjectDescription;
import org.eclipse.core.resources.IResource;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.NullProgressMonitor;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.transaction.RecordingCommand;
import org.eclipse.emf.transaction.TransactionalEditingDomain;
import org.eclipse.equinox.app.IApplication;
import org.eclipse.equinox.app.IApplicationContext;
import org.eclipse.gmf.runtime.notation.Bounds;
import org.eclipse.gmf.runtime.notation.Diagram;
import org.eclipse.gmf.runtime.notation.LayoutConstraint;
import org.eclipse.gmf.runtime.notation.NotationFactory;
import org.eclipse.gmf.runtime.notation.Node;
import org.eclipse.sirius.business.api.componentization.ViewpointRegistry;
import org.eclipse.sirius.business.api.dialect.DialectManager;
import org.eclipse.sirius.business.api.session.Session;
import org.eclipse.sirius.business.api.session.SessionManager;
import org.eclipse.sirius.business.api.session.factory.SessionFactory;
import org.eclipse.sirius.diagram.DDiagram;
import org.eclipse.sirius.diagram.DDiagramElement;
import org.eclipse.sirius.diagram.description.DiagramElementMapping;
import org.eclipse.sirius.diagram.ui.business.api.view.SiriusGMFHelper;
import org.eclipse.sirius.ui.business.api.viewpoint.ViewpointSelectionCallback;
import org.eclipse.sirius.viewpoint.DRepresentation;
import org.eclipse.sirius.viewpoint.description.RepresentationDescription;
import org.eclipse.sirius.viewpoint.description.Viewpoint;

/**
 * Headless-Erzeugung der KAMP4AS-Diagramme (representations.aird) inkl. einfacher Anordnung, in allen
 * Workspace-Projekten mit hardware.xmi (und optional deployment.xmi). Projekte, die schon eine
 * representations.aird mitbringen, bleiben unveraendert.
 * Aufruf: eclipsec -nosplash -application kamp4as.reptools.create -data &lt;workspace&gt;
 */
public class CreateRepsApp implements IApplication {

    private final NullProgressMonitor monitor = new NullProgressMonitor();

    private static final String MODELING_NATURE = "org.eclipse.sirius.nature.modelingproject";

    @Override
    public Object start(IApplicationContext context) throws Exception {
        final List<IProject> targets = new ArrayList<>();
        for (final IProject project : ResourcesPlugin.getWorkspace().getRoot().getProjects()) {
            if (!project.isOpen()) {
                continue;
            }
            project.refreshLocal(IResource.DEPTH_ONE, monitor);
            if (project.findMember("hardware.xmi") == null) {
                continue;
            }
            if (project.findMember("representations.aird") != null) {
                System.out.println("Diagramme vorhanden, bleiben unveraendert: " + project.getName());
                continue;
            }
            targets.add(project);
        }

        // Modeling-Natur voruebergehend entfernen: sonst reagiert der Sirius-UI-Resource-Listener der
        // Modeling-Projekte auf das Schreiben der .aird und ruft headless PlatformUI.getWorkbench() auf
        // (IllegalStateException / Haenger). Am Ende wird die Natur wiederhergestellt.
        final Set<IProject> hadNature = new HashSet<>();
        for (final IProject project : targets) {
            try {
                if (removeModelingNature(project)) {
                    hadNature.add(project);
                }
            } catch (final Exception e) {
                System.out.println("  Natur-Entfernen fehlgeschlagen (" + project.getName() + "): " + e);
            }
        }

        int ok = 0, fail = 0;
        for (final IProject project : targets) {
            try {
                process(project);
                ok++;
            } catch (final Exception e) {
                fail++;
                System.out.println("FEHLER in " + project.getName() + ": " + e);
                e.printStackTrace(System.out);
            }
        }

        for (final IProject project : hadNature) {
            try {
                addModelingNature(project);
            } catch (final Exception ignored) {
                // nicht kritisch - Natur steht im ausgelieferten .project ohnehin
            }
        }
        System.out.println("Fertig: " + ok + " Projekte bearbeitet, " + fail + " mit Fehler.");
        return IApplication.EXIT_OK;
    }

    private boolean removeModelingNature(final IProject project) throws Exception {
        final IProjectDescription d = project.getDescription();
        final List<String> natures = new ArrayList<>(Arrays.asList(d.getNatureIds()));
        final boolean had = natures.remove(MODELING_NATURE);
        if (had) {
            d.setNatureIds(natures.toArray(new String[0]));
            project.setDescription(d, monitor);
        }
        return had;
    }

    private void addModelingNature(final IProject project) throws Exception {
        final IProjectDescription d = project.getDescription();
        final List<String> natures = new ArrayList<>(Arrays.asList(d.getNatureIds()));
        if (!natures.contains(MODELING_NATURE)) {
            natures.add(MODELING_NATURE);
            d.setNatureIds(natures.toArray(new String[0]));
            project.setDescription(d, monitor);
        }
    }

    private void process(final IProject project) throws Exception {
        final String name = project.getName();
        final boolean hasDeployment = project.findMember("deployment.xmi") != null;

        final URI airdURI = URI.createPlatformResourceURI(name + "/representations.aird", true);
        Session session = SessionManager.INSTANCE.getSession(airdURI, monitor);
        if (session == null) {
            session = SessionFactory.INSTANCE.createSession(airdURI, monitor);
        }
        session.open(monitor);
        final Session s = session;
        final TransactionalEditingDomain ted = session.getTransactionalEditingDomain();

        final URI hwURI = URI.createPlatformResourceURI(name + "/hardware.xmi", true);
        final URI depURI = hasDeployment ? URI.createPlatformResourceURI(name + "/deployment.xmi", true) : null;
        ted.getCommandStack().execute(new RecordingCommand(ted) {
            @Override
            protected void doExecute() {
                s.addSemanticResource(hwURI, monitor);
                if (depURI != null) {
                    s.addSemanticResource(depURI, monitor);
                }
            }
        });

        activate(s, "KAMP4AS Hardware");
        create(s, "hardware", "EEArchitecture", "KAMP4AS Hardware", name + " Hardware");

        // Deployment-Diagramm nur bei nicht-leerem Deployment (Import-Demos wie arxml liefern ein
        // leeres deployment.xmi - ein Diagramm darauf ist sinnlos und fuehrt zu einer defekten aird).
        if (hasDeployment) {
            final EObject depRoot = findRoot(s, "deployment", "ASDeployment");
            if (depRoot != null && !depRoot.eContents().isEmpty()) {
                activate(s, "KAMP4AS Deployment");
                create(s, "deployment", "ASDeployment", "KAMP4AS Deployment", name + " Deployment");
            } else {
                System.out.println("  (leeres Deployment - Diagramm uebersprungen)");
            }
        }

        s.save(monitor);
        s.close(monitor);
        System.out.println("OK: " + name);
    }

    private void activate(final Session session, final String viewpointName) {
        final Viewpoint vp = findViewpoint(viewpointName);
        if (vp == null) {
            System.out.println("  Viewpoint nicht gefunden: " + viewpointName);
            return;
        }
        final TransactionalEditingDomain ted = session.getTransactionalEditingDomain();
        ted.getCommandStack().execute(new RecordingCommand(ted) {
            @Override
            protected void doExecute() {
                new ViewpointSelectionCallback().selectViewpoint(vp, session, monitor);
            }
        });
    }

    private Viewpoint findViewpoint(final String name) {
        for (final Viewpoint vp : ViewpointRegistry.getInstance().getViewpoints()) {
            if (name.equals(vp.getName())) {
                return vp;
            }
        }
        return null;
    }

    private void create(final Session session, final String pkg, final String eClassName,
            final String viewpointName, final String repName) {
        final EObject root = findRoot(session, pkg, eClassName);
        if (root == null) {
            System.out.println("  kein Wurzelelement " + pkg + "::" + eClassName);
            return;
        }
        RepresentationDescription desc = null;
        for (final Viewpoint vp : session.getSelectedViewpoints(false)) {
            if (!viewpointName.equals(vp.getName())) {
                continue;
            }
            for (final RepresentationDescription d
                    : DialectManager.INSTANCE.getAvailableRepresentationDescriptions(Collections.singleton(vp), root)) {
                desc = d;
                break;
            }
        }
        if (desc == null) {
            System.out.println("  keine RepresentationDescription in " + viewpointName);
            return;
        }
        final RepresentationDescription fdesc = desc;
        final TransactionalEditingDomain ted = session.getTransactionalEditingDomain();
        final DRepresentation[] created = new DRepresentation[1];
        ted.getCommandStack().execute(new RecordingCommand(ted) {
            @Override
            protected void doExecute() {
                created[0] = DialectManager.INSTANCE.createRepresentation(repName, root, fdesc, session, monitor);
            }
        });
        System.out.println("  Diagramm erstellt: " + repName);

        if (created[0] instanceof DDiagram) {
            final DDiagram dd = (DDiagram) created[0];
            ted.getCommandStack().execute(new RecordingCommand(ted) {
                @Override
                protected void doExecute() {
                    layout(dd);
                }
            });
        }
    }

    private EObject findRoot(final Session session, final String pkg, final String eClassName) {
        for (final Resource r : session.getSemanticResources()) {
            if (r.getContents().isEmpty()) {
                continue;
            }
            final EObject c = r.getContents().get(0);
            final EClass ec = c.eClass();
            if (eClassName.equals(ec.getName()) && pkg.equals(ec.getEPackage().getName())) {
                return c;
            }
        }
        return null;
    }

    // ------------------------------------------------------------------------
    // Einfaches Headless-Layout: setzt die GMF-Bounds direkt (Sirius behaelt gespeicherte Positionen
    // beim Oeffnen bei). Deployment: 3 Spalten (Signale/Dienste -> SWCs -> Hosts); sonst ein Gitter.
    // Danach kann der Nutzer bei Bedarf "Arrange All" fuer die Feinanordnung nutzen.
    // ------------------------------------------------------------------------
    private void layout(final DDiagram dDiagram) {
        final Diagram gmf = SiriusGMFHelper.getGmfDiagram(dDiagram);
        if (gmf == null) {
            System.out.println("  (kein GMF-Diagramm - Layout uebersprungen)");
            return;
        }
        final List<Node> nodes = new ArrayList<>();
        for (final Object o : gmf.getChildren()) {
            if (o instanceof Node && ((Node) o).getElement() instanceof DDiagramElement) {
                nodes.add((Node) o);
            }
        }
        if (nodes.isEmpty()) {
            return;
        }
        nodes.sort(Comparator.comparing(this::labelOf));
        boolean deployment = false;
        for (final Node n : nodes) {
            final String m = mappingName(n);
            if ("Host".equals(m) || "Component".equals(m)) {
                deployment = true;
                break;
            }
        }
        if (deployment) {
            layoutColumns(nodes);
        } else {
            layoutGrid(nodes);
        }
    }

    private void layoutColumns(final List<Node> nodes) {
        final int[] colX = { 40, 320, 620 };
        final int[] colY = { 40, 40, 40 };
        for (final Node n : nodes) {
            final String m = mappingName(n);
            final int c = "Host".equals(m) ? 2 : ("Component".equals(m) ? 1 : 0);
            setBounds(n, colX[c], colY[c]);
            colY[c] += 92;
        }
    }

    private void layoutGrid(final List<Node> nodes) {
        int cols = (int) Math.ceil(Math.sqrt(nodes.size()));
        if (cols < 1) {
            cols = 1;
        }
        int i = 0;
        for (final Node n : nodes) {
            setBounds(n, 40 + (i % cols) * 250, 40 + (i / cols) * 150);
            i++;
        }
    }

    private void setBounds(final Node n, final int x, final int y) {
        final LayoutConstraint lc = n.getLayoutConstraint();
        Bounds b;
        if (lc instanceof Bounds) {
            b = (Bounds) lc;
        } else {
            b = NotationFactory.eINSTANCE.createBounds();
            n.setLayoutConstraint(b);
        }
        b.setX(x);
        b.setY(y);
    }

    private String mappingName(final Node n) {
        if (n.getElement() instanceof DDiagramElement) {
            final DiagramElementMapping m = ((DDiagramElement) n.getElement()).getDiagramElementMapping();
            if (m != null && m.getName() != null) {
                return m.getName();
            }
        }
        return "";
    }

    private String labelOf(final Node n) {
        if (n.getElement() instanceof DDiagramElement) {
            final String s = ((DDiagramElement) n.getElement()).getName();
            if (s != null) {
                return s;
            }
        }
        return "";
    }

    @Override
    public void stop() {
    }
}
