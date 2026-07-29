package edu.kit.ipd.sdq.kamp4as;

import org.eclipse.ui.plugin.AbstractUIPlugin;
import org.osgi.framework.BundleContext;

/** Bundle activator of the KAMP4AS analysis plug-in. */
public class Activator extends AbstractUIPlugin {

    public static final String PLUGIN_ID = "edu.kit.ipd.sdq.kamp4as";
    private static Activator plugin;

    @Override
    public void start(BundleContext context) throws Exception {
        super.start(context);
        plugin = this;
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        plugin = null;
        super.stop(context);
    }

    public static Activator getDefault() {
        return plugin;
    }
}
