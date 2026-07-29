package edu.kit.ipd.sdq.kamp4as.design.layout;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.eclipse.core.runtime.IAdaptable;
import org.eclipse.draw2d.geometry.Dimension;
import org.eclipse.draw2d.geometry.Point;
import org.eclipse.draw2d.geometry.PrecisionPoint;
import org.eclipse.draw2d.geometry.Rectangle;
import org.eclipse.gef.EditPart;
import org.eclipse.gef.RequestConstants;
import org.eclipse.gef.commands.Command;
import org.eclipse.gef.commands.CompoundCommand;
import org.eclipse.gef.editparts.ZoomManager;
import org.eclipse.gef.requests.ChangeBoundsRequest;
import org.eclipse.gmf.runtime.common.core.service.IOperation;
import org.eclipse.gmf.runtime.diagram.ui.editparts.DiagramRootEditPart;
import org.eclipse.gmf.runtime.diagram.ui.editparts.IBorderItemEditPart;
import org.eclipse.gmf.runtime.diagram.ui.editparts.ShapeEditPart;
import org.eclipse.gmf.runtime.diagram.ui.services.layout.ILayoutNodeOperation;
import org.eclipse.gmf.runtime.notation.View;
import org.eclipse.sirius.diagram.DDiagramElement;
import org.eclipse.sirius.diagram.description.DiagramElementMapping;
import org.eclipse.sirius.diagram.ui.tools.api.layout.provider.AbstractLayoutProvider;

/**
 * Custom "Arrange All" algorithm for the KAMP4AS deployment diagram.
 *
 * <p>Arranges the nodes in three clean columns following the edge flow, each starting at the top
 * and sorted by label:</p>
 * <pre>
 *   Column 0             Column 1           Column 2
 *   Signals/services  |  SWC components  |  Hosts (ECU/DCU)
 * </pre>
 * <p>Kept robust: {@link #allNodes(List)} pulls in the complete diagram content via the sibling
 * nodes, so that "Arrange All" really repositions every node and none stays overlapping at its old
 * place. The columns are stacked independently of each other (no dependency on edge EditParts,
 * which need not be linked yet at layout time).</p>
 */
public class DeploymentArrangeProvider extends AbstractLayoutProvider {

    /** Left margin of the first column. */
    private static final int COL_PAD_LEFT = 40;
    /** Horizontal spacing between two columns. */
    private static final int COL_GAP = 90;
    /** Minimum width of a column. */
    private static final int MIN_COL_WIDTH = 150;
    /** Top margin. */
    private static final int ROW_PAD_TOP = 40;
    /** Vertical spacing between two nodes. */
    private static final int ROW_GAP = 26;
    /** Fallback height if the figure has no size (yet). */
    private static final int DEFAULT_HEIGHT = 60;

    private static final String M_HOST = "Host";
    private static final String M_SIGNAL = "Signal";
    private static final String M_SERVICE = "Service";

    /**
     * Returns the complete diagram content (all sibling nodes) starting from the given selection.
     * This guarantees that "Arrange All" repositions every node, even if Sirius only passes a
     * subset.
     */
    @SuppressWarnings("rawtypes")
    private List allNodes(final List selectedObjects) {
        if (selectedObjects != null) {
            for (final Object o : selectedObjects) {
                if (o instanceof EditPart) {
                    final EditPart parent = ((EditPart) o).getParent();
                    if (parent != null && parent.getChildren() != null && !parent.getChildren().isEmpty()) {
                        return new ArrayList(parent.getChildren());
                    }
                }
            }
        }
        return selectedObjects;
    }

    @Override
    @SuppressWarnings("rawtypes")
    public Command layoutEditParts(final List selectedObjects, final IAdaptable layoutHint) {
        final List<ShapeEditPart> hosts = new ArrayList<>();
        final List<ShapeEditPart> comps = new ArrayList<>();
        final List<ShapeEditPart> others = new ArrayList<>();
        for (final Object o : allNodes(selectedObjects)) {
            if (!(o instanceof ShapeEditPart) || o instanceof IBorderItemEditPart) {
                continue;
            }
            final ShapeEditPart ep = (ShapeEditPart) o;
            final String mapping = mappingName(ep);
            if (M_HOST.equals(mapping)) {
                hosts.add(ep);
            } else if (M_SIGNAL.equals(mapping) || M_SERVICE.equals(mapping)) {
                others.add(ep);
            } else {
                // "Component" and anything unknown goes into the middle column.
                comps.add(ep);
            }
        }

        final CompoundCommand result = new CompoundCommand();
        if (hosts.isEmpty() && comps.isEmpty() && others.isEmpty()) {
            return result;
        }

        final Comparator<ShapeEditPart> byLabel = new Comparator<ShapeEditPart>() {
            @Override
            public int compare(final ShapeEditPart a, final ShapeEditPart b) {
                return labelOf(a).compareToIgnoreCase(labelOf(b));
            }
        };
        hosts.sort(byLabel);
        comps.sort(byLabel);
        others.sort(byLabel);

        final int[] colX = columnX(others, comps, hosts);
        stackColumn(result, others, colX[0]);
        stackColumn(result, comps, colX[1]);
        stackColumn(result, hosts, colX[2]);
        return result;
    }

    /** Stacks a column from top to bottom at X position {@code x}. */
    private void stackColumn(final CompoundCommand result, final List<ShapeEditPart> parts, final int x) {
        int y = ROW_PAD_TOP;
        for (final ShapeEditPart ep : parts) {
            addMove(result, ep, x, y);
            y += heightOf(ep) + ROW_GAP;
        }
    }

    /** Creates the move command for ep to the logical target position (x, y) and collects it. */
    private void addMove(final CompoundCommand result, final ShapeEditPart ep, final int x, final int y) {
        final Command cmd = moveTo(ep, x, y);
        if (cmd != null && cmd.canExecute()) {
            result.add(cmd);
        }
    }

    private Command moveTo(final ShapeEditPart ep, final int x, final int y) {
        double scale = 1.0;
        if (ep.getRoot() instanceof DiagramRootEditPart) {
            final ZoomManager zoom = ((DiagramRootEditPart) ep.getRoot()).getZoomManager();
            if (zoom != null) {
                scale = zoom.getZoom();
            }
        }
        final Point oldLocation = ep.getFigure().getBounds().getLocation();
        final Point target = new Point(x, y);
        final Dimension delta = target.getDifference(oldLocation);

        final ChangeBoundsRequest request = new ChangeBoundsRequest(RequestConstants.REQ_MOVE);
        request.setEditParts(ep);
        request.setMoveDelta(new PrecisionPoint(delta.width * scale, delta.height * scale));
        request.setLocation(new PrecisionPoint(target.x * scale, target.y * scale));
        return buildCommandWrapper(request, ep);
    }

    private String mappingName(final ShapeEditPart ep) {
        final View view = ep.getNotationView();
        if (view != null && view.getElement() instanceof DDiagramElement) {
            final DiagramElementMapping mapping = ((DDiagramElement) view.getElement()).getDiagramElementMapping();
            if (mapping != null && mapping.getName() != null) {
                return mapping.getName();
            }
        }
        return "";
    }

    private String labelOf(final ShapeEditPart ep) {
        final View view = ep.getNotationView();
        if (view != null && view.getElement() instanceof DDiagramElement) {
            final String name = ((DDiagramElement) view.getElement()).getName();
            if (name != null) {
                return name;
            }
        }
        return "";
    }

    private int[] columnX(final List<ShapeEditPart> col0, final List<ShapeEditPart> col1, final List<ShapeEditPart> col2) {
        final int[] x = new int[3];
        int cur = COL_PAD_LEFT;
        x[0] = cur;
        cur += Math.max(MIN_COL_WIDTH, maxWidth(col0)) + COL_GAP;
        x[1] = cur;
        cur += Math.max(MIN_COL_WIDTH, maxWidth(col1)) + COL_GAP;
        x[2] = cur;
        return x;
    }

    private int maxWidth(final List<ShapeEditPart> parts) {
        int max = 0;
        for (final ShapeEditPart ep : parts) {
            final int w = ep.getFigure().getBounds().width;
            if (w > max) {
                max = w;
            }
        }
        return max;
    }

    private int heightOf(final ShapeEditPart ep) {
        final Rectangle bounds = ep.getFigure().getBounds();
        return bounds.height > 0 ? bounds.height : DEFAULT_HEIGHT;
    }

    @Override
    public boolean provides(final IOperation operation) {
        if (!(operation instanceof ILayoutNodeOperation)) {
            return false;
        }
        // Only serve the default layout ("Arrange All"). The comparison value equals the GMF
        // constant org.eclipse.gmf.runtime.diagram.ui.services.layout.LayoutType.DEFAULT
        // ("DEFAULT"); compared as a plain string to avoid importing an extra class.
        final IAdaptable layoutHint = ((ILayoutNodeOperation) operation).getLayoutHint();
        if (layoutHint == null) {
            return true;
        }
        final Object layoutType = layoutHint.getAdapter(String.class);
        return layoutType == null || "DEFAULT".equals(layoutType);
    }
}
