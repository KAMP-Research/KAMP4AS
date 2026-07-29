package edu.kit.ipd.sdq.kamp4as.design.layout;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.gmf.runtime.diagram.ui.editparts.IGraphicalEditPart;
import org.eclipse.gmf.runtime.diagram.ui.services.layout.AbstractLayoutEditPartProvider;
import org.eclipse.gmf.runtime.notation.View;
import org.eclipse.sirius.diagram.DDiagram;
import org.eclipse.sirius.diagram.DDiagramElement;
import org.eclipse.sirius.diagram.description.DiagramDescription;
import org.eclipse.sirius.diagram.ui.tools.api.layout.provider.LayoutProvider;

/**
 * Sirius {@link LayoutProvider} that provides the custom column layout
 * ({@link DeploymentArrangeProvider}) exclusively for the KAMP4AS deployment diagram.
 *
 * <p>Registered via the extension point {@code org.eclipse.sirius.diagram.ui.layoutProvider} with
 * {@code priority="high"}, so that it overrides the default layout (priority "medium") for
 * "Arrange All" on this diagram. {@link #provides(IGraphicalEditPart)} checks the name of the
 * diagram description ("DeploymentDiagram" from {@code deployment.odesign}); on all other diagrams
 * (e.g. the hardware diagram) the default layout still applies.</p>
 */
public class DeploymentLayoutProvider implements LayoutProvider {

    /** Name of the DiagramDescription in deployment.odesign. */
    private static final String DEPLOYMENT_DIAGRAM = "DeploymentDiagram";

    private AbstractLayoutEditPartProvider nodeProvider;

    @Override
    public AbstractLayoutEditPartProvider getLayoutNodeProvider(final IGraphicalEditPart container) {
        if (nodeProvider == null) {
            nodeProvider = new DeploymentArrangeProvider();
        }
        return nodeProvider;
    }

    @Override
    public boolean provides(final IGraphicalEditPart container) {
        if (container == null) {
            return false;
        }
        return isDeploymentDiagram(container.getNotationView());
    }

    /** This provider lays out the entire diagram starting from the root EditPart. */
    @Override
    public boolean isDiagramLayoutProvider() {
        return true;
    }

    private boolean isDeploymentDiagram(final View notationView) {
        if (notationView == null) {
            return false;
        }
        final EObject element = notationView.getElement();
        DDiagram diagram = null;
        if (element instanceof DDiagram) {
            diagram = (DDiagram) element;
        } else if (element instanceof DDiagramElement) {
            diagram = ((DDiagramElement) element).getParentDiagram();
        }
        if (diagram == null) {
            return false;
        }
        final DiagramDescription description = diagram.getDescription();
        return description != null && DEPLOYMENT_DIAGRAM.equals(description.getName());
    }
}
