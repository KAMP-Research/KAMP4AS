package edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio;

import java.util.Map;
import java.util.TreeMap;

import org.w3c.dom.Element;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.BridgeException;

/**
 * Palladio content that has no counterpart in SysML, as canonical XML. Children that share a list
 * with mapped elements remember in {@code bridge:after} which of those they followed.
 */
public final class Rest {

    static final String AFTER = "after";

    private Rest() {
    }

    /** Attributes of the node and the given children; {@code null} if there is nothing. */
    static String of(Element attributesOf, Iterable<Element> children) {
        final Map<String, String> namespaces = new TreeMap<>();
        final StringBuilder attributes = new StringBuilder();
        Xml.writeAttributes(attributesOf, attributes, namespaces);
        final StringBuilder body = new StringBuilder();
        children.forEach(child -> Xml.write(child, "  ", body, namespaces));
        if (attributes.isEmpty() && body.isEmpty()) {
            return null;
        }
        final StringBuilder out = new StringBuilder("<bridge:rest xmlns:bridge=\"" + Xml.REST + "\"").append(declarations(namespaces))
                .append(attributes);
        return body.isEmpty() ? out.append("/>\n").toString()
                : out.append(">\n").append(body).append("</bridge:rest>\n").toString();
    }

    static String declarations(Map<String, String> namespaces) {
        final StringBuilder out = new StringBuilder();
        namespaces.forEach((prefix, uri) -> {
            if (!Xml.REST.equals(uri)) {
                out.append(" xmlns:").append(prefix).append("=\"").append(Xml.escape(uri)).append('"');
            }
        });
        return out.toString();
    }

    static Element parse(String rest) {
        try {
            return Xml.parse(rest);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /** Brings a rest that was embedded in SysML back into its canonical form. */
    public static String canonical(String text, String where) throws BridgeException {
        try {
            final Element root = Xml.parse(text);
            if (!Xml.REST.equals(root.getNamespaceURI())) {
                throw new IllegalArgumentException("unexpected root element " + root.getNodeName());
            }
            return of(root, Xml.children(root));
        } catch (Exception e) {
            throw new BridgeException("The embedded Palladio content of " + where + " is damaged: " + e.getMessage());
        }
    }
}
