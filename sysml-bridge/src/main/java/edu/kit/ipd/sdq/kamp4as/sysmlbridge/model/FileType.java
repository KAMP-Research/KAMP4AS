package edu.kit.ipd.sdq.kamp4as.sysmlbridge.model;

/** The model files that belong together. Ids are unique per file, so keys carry a prefix. */
public enum FileType {
    REPOSITORY("", "software.repository"),
    SYSTEM("system#", "software.system"),
    HARDWARE("hardware#", "hardware.xmi"),
    DEPLOYMENT("deployment#", "deployment.xmi");

    /** Start of the keys of all elements in such a file. */
    public final String prefix;
    /** Name that KAMP4AS uses. */
    public final String defaultName;

    FileType(String prefix, String defaultName) {
        this.prefix = prefix;
        this.defaultName = defaultName;
    }
}
