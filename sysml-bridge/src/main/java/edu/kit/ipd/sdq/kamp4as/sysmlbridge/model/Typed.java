package edu.kit.ipd.sdq.kamp4as.sysmlbridge.model;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * A parameter of a signature or a member of a composite data type. They have no identity of their own
 * in Palladio and are therefore handled as one value of their owner.
 *
 * @param modifier {@code none}, {@code in}, {@code out} or {@code inout}
 * @param name     its name
 * @param type     key of its data type or name of a primitive one
 */
public record Typed(String modifier, String name, String type) {

    public static final String NONE = "none";
    /** Data types that PCM predefines, in the order of its {@code PrimitiveTypes.repository}. */
    public static final List<String> PRIMITIVES = List.of("INT", "STRING", "BOOL", "DOUBLE", "CHAR", "BYTE", "LONG");
    /** Name of the SysML parameter that stands for the return type. */
    public static final String RESULT = "result";

    public static String write(List<Typed> list) {
        if (list.isEmpty()) {
            return null;
        }
        final List<String> result = new ArrayList<>();
        list.forEach(t -> result.add(t.modifier + ":" + URLEncoder.encode(t.name, StandardCharsets.UTF_8) + ":" + t.type));
        return String.join(" ", result);
    }

    public static List<Typed> read(String value) {
        final List<Typed> result = new ArrayList<>();
        if (value != null) {
            for (final String entry : value.split(" ")) {
                final String[] parts = entry.split(":", 3);
                result.add(new Typed(parts[0], URLDecoder.decode(parts[1], StandardCharsets.UTF_8), parts[2]));
            }
        }
        return result;
    }

    /** SysML needs distinct names. */
    public static boolean haveUsableNames(List<Typed> list) {
        final Set<String> names = new HashSet<>();
        return list.stream().allMatch(t -> t.name != null && !t.name.isBlank() && !t.name.startsWith("~")
                && !(t.modifier.equals("out") && t.name.equals(RESULT)) && names.add(t.name));
    }
}
