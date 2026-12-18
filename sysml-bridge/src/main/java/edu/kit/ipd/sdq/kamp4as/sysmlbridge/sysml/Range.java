package edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml;

/** A piece of the source text: {@code start} inclusive, {@code end} exclusive. */
public record Range(int start, int end) {

    public String in(String text) {
        return text.substring(start, end);
    }
}
