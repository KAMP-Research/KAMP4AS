package edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXParseException;

/** Small XML helpers: secure parsing and one canonical way of writing, so that texts can be compared. */
final class Xml {

    static final String XSI = XMLConstants.W3C_XML_SCHEMA_INSTANCE_NS_URI;
    static final String XMI = "http://www.omg.org/XMI";
    /** Namespace of the wrapper around Palladio-only content. */
    static final String REST = "http://sdq.ipd.kit.edu/kamp4as/sysmlbridge/rest/1.0";

    private Xml() {
    }

    static org.w3c.dom.Element parse(String text) throws Exception {
        final DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        factory.setIgnoringComments(true);
        factory.setCoalescing(true);
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        final DocumentBuilder builder = factory.newDocumentBuilder();
        builder.setErrorHandler(new ErrorHandler() {
            @Override
            public void warning(SAXParseException e) {
                // not relevant
            }

            @Override
            public void error(SAXParseException e) throws SAXParseException {
                throw e;
            }

            @Override
            public void fatalError(SAXParseException e) throws SAXParseException {
                throw e;
            }
        });
        final Document document = builder.parse(new InputSource(new StringReader(text)));
        return document.getDocumentElement();
    }

    static List<org.w3c.dom.Element> children(Node parent) {
        final List<org.w3c.dom.Element> result = new ArrayList<>();
        final NodeList nodes = parent.getChildNodes();
        for (int i = 0; i < nodes.getLength(); i++) {
            if (nodes.item(i) instanceof org.w3c.dom.Element element) {
                result.add(element);
            }
        }
        return result;
    }

    static List<org.w3c.dom.Element> children(Node parent, String name) {
        return children(parent).stream().filter(e -> name.equals(e.getLocalName())).toList();
    }

    /** Namespace and local name of {@code xsi:type}, or {@code null}. */
    static String[] type(org.w3c.dom.Element element) {
        final String value = element.getAttributeNS(XSI, "type");
        if (value.isEmpty()) {
            return null;
        }
        final int colon = value.indexOf(':');
        return new String[] { element.lookupNamespaceURI(colon < 0 ? null : value.substring(0, colon)),
                value.substring(colon + 1) };
    }

    /**
     * Writes an element with sorted attributes and PCM's usual prefixes.
     *
     * @param namespaces receives the namespaces that the text uses, by prefix
     */
    static void write(org.w3c.dom.Element element, String indent, StringBuilder out, Map<String, String> namespaces) {
        out.append(indent).append('<').append(name(element, namespaces));
        writeAttributes(element, out, namespaces);
        final List<org.w3c.dom.Element> children = children(element);
        final String text = children.isEmpty() ? element.getTextContent() : "";
        if (children.isEmpty() && text.isEmpty()) {
            out.append("/>\n");
            return;
        }
        out.append('>');
        if (children.isEmpty()) {
            out.append(escape(text));
        } else {
            out.append('\n');
            children.forEach(c -> write(c, indent + "  ", out, namespaces));
            out.append(indent);
        }
        out.append("</").append(name(element, namespaces)).append(">\n");
    }

    static void writeAttributes(org.w3c.dom.Element element, StringBuilder out, Map<String, String> namespaces) {
        final Map<String, String> sorted = new TreeMap<>((a, b) -> {
            final int byRank = Integer.compare(rank(a), rank(b));
            return byRank != 0 ? byRank : a.compareTo(b);
        });
        for (int i = 0; i < element.getAttributes().getLength(); i++) {
            final Node attribute = element.getAttributes().item(i);
            if (XMLConstants.XMLNS_ATTRIBUTE_NS_URI.equals(attribute.getNamespaceURI())) {
                continue;
            }
            String value = attribute.getNodeValue();
            if (XSI.equals(attribute.getNamespaceURI()) && "type".equals(attribute.getLocalName())) {
                final String[] type = type(element);
                value = (type[0] == null ? "" : prefix(type[0], value, namespaces) + ":") + type[1];
            }
            sorted.put(name(attribute, namespaces), value);
        }
        sorted.forEach((name, value) -> out.append(' ').append(name).append("=\"").append(escape(value)).append('"'));
    }

    private static int rank(String attribute) {
        return switch (attribute) {
            case "xsi:type" -> 0;
            case "id" -> 1;
            case "entityName" -> 2;
            default -> 3;
        };
    }

    private static String name(Node node, Map<String, String> namespaces) {
        return node.getNamespaceURI() == null ? node.getLocalName()
                : prefix(node.getNamespaceURI(), node.getNodeName(), namespaces) + ":" + node.getLocalName();
    }

    /** PCM's own prefix for PCM namespaces, otherwise the one from the document. */
    private static String prefix(String namespace, String qualifiedName, Map<String, String> namespaces) {
        String prefix = XSI.equals(namespace) ? "xsi" : XMI.equals(namespace) ? "xmi" : REST.equals(namespace) ? "bridge"
                : Metamodels.get().prefixOf(namespace);
        if (prefix == null) {
            final int colon = qualifiedName.indexOf(':');
            prefix = colon < 0 ? "ns" : qualifiedName.substring(0, colon);
        }
        final String known = namespaces.putIfAbsent(prefix, namespace);
        if (known != null && !known.equals(namespace)) {
            throw new IllegalStateException("Prefix " + prefix + " stands for both " + known + " and " + namespace);
        }
        return prefix;
    }

    static String escape(String text) {
        final StringBuilder out = new StringBuilder(text.length() + 16);
        for (int i = 0; i < text.length(); i++) {
            final char c = text.charAt(i);
            switch (c) {
                case '&' -> out.append("&amp;");
                case '<' -> out.append("&lt;");
                case '>' -> out.append("&gt;");
                case '"' -> out.append("&quot;");
                case '\n' -> out.append("&#xA;");
                case '\r' -> out.append("&#xD;");
                case '\t' -> out.append("&#x9;");
                default -> out.append(c);
            }
        }
        return out.toString();
    }
}
