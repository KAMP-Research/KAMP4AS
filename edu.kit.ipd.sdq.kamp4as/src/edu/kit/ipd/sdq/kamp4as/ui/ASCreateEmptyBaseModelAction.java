package edu.kit.ipd.sdq.kamp4as.ui;

import org.eclipse.jface.action.IAction;
import org.eclipse.jface.viewers.ISelection;
import org.eclipse.ui.IObjectActionDelegate;
import org.eclipse.ui.IWorkbenchPart;

/**
 * Popup action "Create Empty KAMP4AS Architecture" (analogous to
 * {@code ISCreateEmptyBaseModelAction}). Creates the empty initial models (hardware,
 * deployment, modification marks).
 */
public class ASCreateEmptyBaseModelAction implements IObjectActionDelegate {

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
        // TODO: create empty EEArchitecture, ASDeployment and ASModificationRepository
        //       models in the selected folder (analogous to KAMP4IS).
    }
}
