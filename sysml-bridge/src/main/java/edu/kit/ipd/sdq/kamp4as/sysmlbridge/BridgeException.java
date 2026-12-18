package edu.kit.ipd.sdq.kamp4as.sysmlbridge;

import java.util.List;

/** A problem the user has to resolve. Whenever it is thrown, no file has been written. */
public class BridgeException extends Exception {

    private static final long serialVersionUID = 1L;

    private final List<String> details;

    public BridgeException(String message, List<String> details) {
        super(message);
        this.details = List.copyOf(details);
    }

    public BridgeException(String message) {
        this(message, List.of());
    }

    public List<String> details() {
        return details;
    }

    @Override
    public String toString() {
        return super.toString() + (details.isEmpty() ? "" : " " + details);
    }
}
