package edu.kit.ipd.sdq.kamp4as.sysmlbridge.model;

import java.util.Objects;
import java.util.Set;

/**
 * A property of a {@link Kind} that both languages can express.
 *
 * @param name         name in the model; for KAMP4AS also the name in the metamodel and in the SysML library
 * @param type         what its values look like
 * @param defaultValue value that counts as "not set", or {@code null}
 * @param literals     allowed values of a {@link Type#VARIANT} or {@link Type#ENUM}
 * @param targetName   {@link Kind} that a reference leads to
 */
public record Feature(String name, Type type, String defaultValue, Set<String> literals, String targetName) {

    /** Kinds of values and how they are written in {@link Element#values()}. */
    public enum Type {
        TEXT,
        INTEGER,
        REAL,
        BOOLEAN,
        ENUM,
        /** Which of several metamodel classes an element is an instance of. */
        VARIANT,
        /** Key of another element. */
        REFERENCE,
        /** Keys of other elements, separated by spaces. */
        REFERENCES,
        /** A role, either of an assembly context (two keys, separated by a space) or of the system (one key). */
        ROLE_PATH,
        /** Key of a data type or name of a primitive one. */
        DATA_TYPE,
        /** A list of {@link Typed}. */
        TYPED_LIST
    }

    static Feature of(String name, Type type) {
        return new Feature(name, type, null, Set.of(), null);
    }

    static Feature of(String name, Type type, String defaultValue) {
        return new Feature(name, type, defaultValue, Set.of(), null);
    }

    static Feature variant(String... literals) {
        return new Feature("type", Type.VARIANT, null, Set.of(literals), null);
    }

    static Feature enumeration(String name, String... literals) {
        return new Feature(name, Type.ENUM, literals[0], Set.of(literals), null);
    }

    static Feature reference(String name, String target) {
        return new Feature(name, Type.REFERENCE, null, Set.of(), target);
    }

    static Feature references(String name, String target) {
        return new Feature(name, Type.REFERENCES, null, Set.of(), target);
    }

    public Kind target() {
        return Kind.valueOf(targetName);
    }

    public boolean isReference() {
        return type == Type.REFERENCE || type == Type.REFERENCES;
    }

    /** One spelling for equal values; {@code null} for the default. */
    public String canonical(String value) {
        if (value == null) {
            return null;
        }
        final String result = switch (type) {
            case REAL -> Double.toString(Double.parseDouble(value.trim()));
            case INTEGER -> Integer.toString(Integer.parseInt(value.trim()));
            case BOOLEAN -> Boolean.toString(Boolean.parseBoolean(value.trim()));
            default -> value;
        };
        return Objects.equals(result, defaultValue) ? null : result;
    }
}
