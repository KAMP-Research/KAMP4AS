package edu.kit.ipd.sdq.kamp4as.arxmlimport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * In-memory representation of the <b>roundtrip/auxiliary model</b> ({@code roundtrip.ecore}). It
 * holds the information discarded during import so that the exporter can reconstruct the source
 * file (ARXML/SysML) as faithfully as possible:
 * <ul>
 *   <li>{@link #attributes} &ndash; preserved scalar values per KAMP element ID (e.g. AR-PACKAGE
 *       path, original signal bit length, channel name);</li>
 *   <li>{@link #rawBlocks} &ndash; source subtrees preserved verbatim that KAMP does not model (as
 *       CDATA), re-inserted unchanged on export.</li>
 * </ul>
 *
 * <p>This model is irrelevant for the KAMP analysis and is never loaded into the change
 * propagation. Instances ({@code <base>.roundtrip}) are deliberately read/written via DOM &ndash;
 * without generated EMF code &ndash; analogous to the PCM output of {@link PcmSoftwareWriter}.</p>
 */
public class RoundtripModel {

    private static final String NS = "http://sdq.ipd.kit.edu/kamp4as/roundtrip/1.0";

    public String sourceFormat = "";
    public String sourceFile = "";
    /** Erhaltene Skalarwerte: {elementId, key, value}. */
    public final List<String[]> attributes = new ArrayList<String[]>();
    /** Woertlich erhaltene Teilbaeume: {anchor, content}. */
    public final List<String[]> rawBlocks = new ArrayList<String[]>();

    public void put(String elementId, String key, String value) {
        if (elementId != null && key != null && value != null) {
            attributes.add(new String[] {elementId, key, value});
        }
    }

    public String get(String elementId, String key) {
        for (final String[] a : attributes) {
            if (a[0].equals(elementId) && a[1].equals(key)) {
                return a[2];
            }
        }
        return null;
    }

    public void addRawBlock(String anchor, String content) {
        if (content != null && !content.isEmpty()) {
            rawBlocks.add(new String[] {anchor == null ? "" : anchor, content});
        }
    }

    /** All blocks preserved verbatim for an anchor (e.g. "AR-PACKAGES"). */
    public List<String> rawBlocksFor(String anchor) {
        final List<String> result = new ArrayList<String>();
        for (final String[] block : rawBlocks) {
            if (block[0].equals(anchor)) {
                result.add(block[1]);
            }
        }
        return result;
    }

    public boolean isEmpty() {
        return attributes.isEmpty() && rawBlocks.isEmpty();
    }

    // ------------------------------------------------------------ XMI (per DOM)

    public String toXml() {
        final StringBuilder b = new StringBuilder();
        b.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        b.append("<roundtrip:Roundtrip xmlns:roundtrip=\"").append(NS).append("\"\n");
        b.append("    sourceFormat=\"").append(esc(sourceFormat)).append("\" sourceFile=\"")
         .append(esc(sourceFile)).append("\">\n");
        for (final String[] a : attributes) {
            b.append("  <attributes elementId=\"").append(esc(a[0])).append("\" key=\"").append(esc(a[1]))
             .append("\" value=\"").append(esc(a[2])).append("\"/>\n");
        }
        for (final String[] block : rawBlocks) {
            b.append("  <rawBlocks anchor=\"").append(esc(block[0])).append("\"><![CDATA[")
             .append(block[1]).append("]]></rawBlocks>\n");
        }
        b.append("</roundtrip:Roundtrip>\n");
        return b.toString();
    }

    public void save(File file) throws Exception {
        final Writer writer = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8);
        try {
            writer.write(toXml());
        } finally {
            writer.close();
        }
    }

    public static RoundtripModel load(File file) throws Exception {
        final RoundtripModel model = new RoundtripModel();
        if (file == null || !file.exists()) {
            return model;
        }
        final DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(false);
        final Document doc = factory.newDocumentBuilder().parse(file);
        final Element root = doc.getDocumentElement();
        model.sourceFormat = root.getAttribute("sourceFormat");
        model.sourceFile = root.getAttribute("sourceFile");
        final NodeList attrs = root.getElementsByTagName("attributes");
        for (int i = 0; i < attrs.getLength(); i++) {
            final Element e = (Element) attrs.item(i);
            model.put(e.getAttribute("elementId"), e.getAttribute("key"), e.getAttribute("value"));
        }
        final NodeList blocks = root.getElementsByTagName("rawBlocks");
        for (int i = 0; i < blocks.getLength(); i++) {
            final Element e = (Element) blocks.item(i);
            model.addRawBlock(e.getAttribute("anchor"), e.getTextContent());
        }
        return model;
    }

    /** Serialises a DOM node (e.g. a preserved AR-PACKAGE) to XML text with minimal loss. */
    public static String serialize(Node node) {
        if (node == null) {
            return "";
        }
        try {
            stripWhitespace(node);
            final Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            final StringWriter out = new StringWriter();
            transformer.transform(new DOMSource(node), new StreamResult(out));
            return out.toString().trim();
        } catch (Exception e) {
            return "";
        }
    }

    /** Removes pure whitespace text nodes so the transformer indents cleanly (simply). */
    private static void stripWhitespace(Node node) {
        final NodeList children = node.getChildNodes();
        for (int i = children.getLength() - 1; i >= 0; i--) {
            final Node child = children.item(i);
            if (child.getNodeType() == Node.TEXT_NODE && child.getTextContent().trim().isEmpty()) {
                node.removeChild(child);
            } else if (child.getNodeType() == Node.ELEMENT_NODE) {
                stripWhitespace(child);
            }
        }
    }

    private static String esc(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}
