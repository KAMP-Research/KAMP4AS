package edu.kit.ipd.sdq.kamp4as.sysmlbridge.ui;

import org.eclipse.core.commands.AbstractHandler;
import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.resources.IContainer;
import org.eclipse.core.resources.IFile;
import org.eclipse.core.resources.IResource;
import org.eclipse.core.runtime.Adapters;
import org.eclipse.jface.viewers.IStructuredSelection;
import org.eclipse.ui.handlers.HandlerUtil;
import org.eclipse.ui.ide.IDE;

/** Finds the scenario folder and the SysML file for the selected element and starts the translation. */
abstract class SynchronizeHandler extends AbstractHandler {

    private final boolean toSysml;

    SynchronizeHandler(boolean toSysml) {
        this.toSysml = toSysml;
    }

    @Override
    public Object execute(ExecutionEvent event) {
        final IStructuredSelection selection = HandlerUtil.getCurrentStructuredSelection(event);
        final IResource selected = Adapters.adapt(selection.getFirstElement(), IResource.class);
        if (selected == null) {
            return null;
        }
        final IContainer folder = selected instanceof IContainer container ? container : selected.getParent();
        final IFile sysml = selected instanceof IFile file && "sysml".equals(file.getFileExtension()) ? file : null;
        // The translation works on the files, so open editors have to be saved first.
        if ((toSysml || sysml != null) && IDE.saveAllEditors(new IResource[] { folder }, true)) {
            new BridgeJob(folder, sysml, toSysml, false).schedule();
        }
        return null;
    }
}
