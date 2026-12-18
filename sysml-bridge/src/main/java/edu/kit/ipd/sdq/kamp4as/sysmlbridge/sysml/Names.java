package edu.kit.ipd.sdq.kamp4as.sysmlbridge.sysml;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.antlr.v4.runtime.Vocabulary;
import org.eclipse.syson.sysml.parser.internal.SysMLLexer;

/** SysML v2 names and string literals. */
public final class Names {

    private static final Set<String> KEYWORDS = new HashSet<>();
    /** Elements with these names would hide the Palladio library. */
    private static final Set<String> RESERVED = Set.of("Palladio", "KAMP4AS", "BasicComponent", "OperationInterface", "PcmId");

    static {
        final Vocabulary vocabulary = SysMLLexer.VOCABULARY;
        for (int i = 0; i <= vocabulary.getMaxTokenType(); i++) {
            final String literal = vocabulary.getLiteralName(i);
            if (literal != null && literal.matches("'[a-z]+'")) {
                KEYWORDS.add(literal.substring(1, literal.length() - 1));
            }
        }
    }

    private Names() {
    }

    /** The name as it has to be written, in quotes if necessary. */
    public static String quote(String name) {
        return name.matches("[A-Za-z_][A-Za-z0-9_]*") && !KEYWORDS.contains(name) ? name : "'" + escape(name, '\'') + "'";
    }

    /** SysML name for a Palladio name: the same, or with a number appended if that name is taken or reserved. */
    public static String unique(String palladioName, Set<String> taken) {
        final String base = base(palladioName);
        String name = base;
        for (int i = 2; RESERVED.contains(name) || taken.contains(name); i++) {
            name = base + "_" + i;
        }
        return name;
    }

    private static String base(String palladioName) {
        // The SysON linker takes a leading "~" for a conjugation, even in quotes.
        return palladioName.isEmpty() ? "unnamed" : palladioName.startsWith("~") ? "_" + palladioName : palladioName;
    }

    /** Whether a SysML name was derived from a Palladio name by the bridge. */
    public static boolean isDerived(String sysmlName, String palladioName) {
        final String base = base(palladioName);
        return sysmlName.equals(base)
                || sysmlName.startsWith(base + "_") && sysmlName.substring(base.length() + 1).matches("\\d+");
    }

    public static String string(String value) {
        return '"' + escape(value, '"') + '"';
    }

    private static String escape(String text, char quote) {
        final StringBuilder out = new StringBuilder();
        for (final char c : text.toCharArray()) {
            switch (c) {
                case '\\' -> out.append("\\\\");
                case '\n' -> out.append("\\n");
                case '\r' -> out.append("\\r");
                case '\t' -> out.append("\\t");
                default -> {
                    if (c == quote) {
                        out.append('\\');
                    }
                    out.append(c);
                }
            }
        }
        return out.toString();
    }

    public static String unquote(String token) {
        if (token.length() < 2 || token.charAt(0) != '\'' || !token.endsWith("'")) {
            return token;
        }
        final StringBuilder out = new StringBuilder();
        for (int i = 1; i < token.length() - 1; i++) {
            char c = token.charAt(i);
            if (c == '\\' && i + 1 < token.length() - 1) {
                c = switch (token.charAt(++i)) {
                    case 'n' -> '\n';
                    case 'r' -> '\r';
                    case 't' -> '\t';
                    case 'b' -> '\b';
                    case 'f' -> '\f';
                    default -> token.charAt(i);
                };
            }
            out.append(c);
        }
        return out.toString();
    }

    /** Segments of a qualified name, without quotes and without the conjugation sign. */
    public static List<String> split(String qualifiedName) {
        final List<String> result = new ArrayList<>();
        final String text = qualifiedName.startsWith("~") ? qualifiedName.substring(1) : qualifiedName;
        int start = 0;
        boolean quoted = false;
        for (int i = 0; i < text.length(); i++) {
            final char c = text.charAt(i);
            if (quoted && c == '\\') {
                i++;
            } else if (c == '\'') {
                quoted = !quoted;
            } else if (!quoted && text.startsWith("::", i)) {
                result.add(unquote(text.substring(start, i)));
                start = i + 2;
                i++;
            }
        }
        result.add(unquote(text.substring(start)));
        return result;
    }
}
