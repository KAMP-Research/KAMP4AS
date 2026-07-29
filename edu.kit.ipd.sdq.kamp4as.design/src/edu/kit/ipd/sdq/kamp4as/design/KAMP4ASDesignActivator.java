package edu.kit.ipd.sdq.kamp4as.design;

import java.util.HashSet;
import java.util.Set;

import org.eclipse.core.runtime.Plugin;
import org.eclipse.sirius.business.api.componentization.ViewpointRegistry;
import org.eclipse.sirius.viewpoint.description.Viewpoint;
import org.osgi.framework.BundleContext;

/**
 * Bundle activator of the KAMP4AS hardware viewpoint.
 *
 * <p>Registers {@code description/kamp4as.odesign} at bundle start via
 * {@link ViewpointRegistry#registerFromPlugin(String)} (the way Sirius intends for viewpoints
 * shipped as a plug-in, cf. extension point {@code org.eclipse.sirius.componentization}). This
 * makes the "KAMP4AS Hardware" viewpoint available everywhere this bundle is active &ndash; in
 * particular in the launched (inner) Eclipse &ndash; without the viewpoint project itself having to
 * be imported into the respective runtime workspace.</p>
 *
 * <p>Must extend {@link Plugin} (required by the extension point: {@code class} is based on
 * {@code org.eclipse.core.runtime.Plugin}) and be activated lazily
 * ({@code Bundle-ActivationPolicy: lazy}).</p>
 */
public class KAMP4ASDesignActivator extends Plugin {

    /** Must match the Bundle-SymbolicName. */
    public static final String PLUGIN_ID = "edu.kit.ipd.sdq.kamp4as.design";

    /** Path of the hardware viewpoint specification relative to the plug-in root. */
    private static final String ODESIGN_PATH = PLUGIN_ID + "/description/kamp4as.odesign";

    /** Path of the deployment viewpoint specification (SW->HW assignment). */
    private static final String DEPLOYMENT_ODESIGN_PATH = PLUGIN_ID + "/description/deployment.odesign";

    private Set<Viewpoint> registeredViewpoints;

    @Override
    public void start(final BundleContext context) throws Exception {
        super.start(context);
        registeredViewpoints = new HashSet<Viewpoint>();
        registeredViewpoints.addAll(ViewpointRegistry.getInstance().registerFromPlugin(ODESIGN_PATH));
        registeredViewpoints.addAll(ViewpointRegistry.getInstance().registerFromPlugin(DEPLOYMENT_ODESIGN_PATH));
    }

    @Override
    public void stop(final BundleContext context) throws Exception {
        if (registeredViewpoints != null) {
            for (final Viewpoint viewpoint : registeredViewpoints) {
                ViewpointRegistry.getInstance().disposeFromPlugin(viewpoint);
            }
            registeredViewpoints.clear();
            registeredViewpoints = null;
        }
        super.stop(context);
    }
}
