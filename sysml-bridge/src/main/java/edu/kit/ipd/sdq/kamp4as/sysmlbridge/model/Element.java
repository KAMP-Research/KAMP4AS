package edu.kit.ipd.sdq.kamp4as.sysmlbridge.model;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HexFormat;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * One mapped element.
 *
 * @param key    its identity on both sides: the prefix of the {@link FileType} and the Palladio id
 * @param kind   what the element is
 * @param owner  key of the owning element, {@code null} for the root of a file
 * @param name   Palladio {@code entityName}
 * @param values its {@linkplain Kind#features features}; those that are not set are missing
 * @param rest   everything Palladio stores for the element that has no counterpart in SysML, as
 *               canonical XML; {@code null} if there is nothing. In the last common state only the
 *               {@linkplain #fingerprint(String) fingerprint} is kept.
 */
public record Element(String key, Kind kind, String owner, String name, Map<String, String> values, String rest) {

    /** Start of the id of elements that have none in Palladio. They are recognized by name and by the trace file. */
    public static final String NO_ID = "noid:";
    private static final String PREFIX = "sha256:";

    public Element {
        final Map<String, String> copy = new TreeMap<>(values);
        copy.values().removeIf(Objects::isNull);
        values = Collections.unmodifiableMap(copy);
    }

    public String value(String feature) {
        return values.get(feature);
    }

    /** Palladio id. */
    public String id() {
        return key.substring(kind.file.prefix.length());
    }

    public boolean hasId() {
        return !id().startsWith(NO_ID);
    }

    public boolean isRequired() {
        return "required".equals(value("type"));
    }

    public Element with(String newName, Map<String, String> newValues, String newRest) {
        return new Element(key, kind, owner, newName, newValues, newRest);
    }

    /** Equality that treats a rest and its fingerprint as the same thing. */
    public boolean sameAs(Element other) {
        return other != null && key.equals(other.key) && kind == other.kind && Objects.equals(owner, other.owner)
                && Objects.equals(name, other.name) && values.equals(other.values) && sameRest(rest, other.rest);
    }

    public static boolean sameRest(String a, String b) {
        return Objects.equals(fingerprint(a), fingerprint(b));
    }

    public static String fingerprint(String rest) {
        if (rest == null || rest.startsWith(PREFIX)) {
            return rest;
        }
        try {
            final byte[] hash = MessageDigest.getInstance("SHA-256").digest(rest.getBytes(StandardCharsets.UTF_8));
            return PREFIX + HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public String toString() {
        return kind.label() + " '" + name + "'";
    }
}
