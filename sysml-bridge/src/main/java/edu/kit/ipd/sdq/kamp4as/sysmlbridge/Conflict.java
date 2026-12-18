package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import java.util.List;

/** Both sides were changed in ways that contradict each other. The user may decide that one side wins. */
public final class Conflict extends BridgeException {

    private static final long serialVersionUID = 1L;

    public Conflict(List<String> details) {
        super("Both sides were changed in ways that contradict each other", details);
    }
}
