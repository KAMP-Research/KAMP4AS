package edu.kit.ipd.sdq.kamp4as.sysmlbridge.ui;

/**
 * Menu entry "Update SysML v2 from KAMP4AS and Palladio Models" on a scenario folder, one of its models
 * or its {@code *.sysml} file. Creates the SysML file if there is none.
 */
public final class ToSysmlHandler extends SynchronizeHandler {

    public ToSysmlHandler() {
        super(true);
    }
}
