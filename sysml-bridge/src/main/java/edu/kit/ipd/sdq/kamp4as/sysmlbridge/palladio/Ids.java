package edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio;

import java.util.Set;

/** Readable ids in the style KAMP4AS already uses, e.g. {@code CMP_BrakeSW}. */
public final class Ids {

    private Ids() {
    }

    public static String clean(String name) {
        return name.isEmpty() ? "unnamed" : name.replaceAll("[^\\p{L}\\p{N}_.-]", "_");
    }

    public static String unique(String candidate, Set<String> taken) {
        String result = candidate;
        for (int i = 2; taken.contains(result); i++) {
            result = candidate + "_" + i;
        }
        return result;
    }
}
