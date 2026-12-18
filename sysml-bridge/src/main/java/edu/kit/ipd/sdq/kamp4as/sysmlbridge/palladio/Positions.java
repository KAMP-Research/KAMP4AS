package edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.w3c.dom.Element;
import org.w3c.dom.Node;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.FileType;

/**
 * XMI refers to elements without an id by position, e.g.
 * {@code //@components__Repository.5/@steps.2}. Such a reference silently points elsewhere as soon as
 * a list changes. While the bridge works on a model, references are therefore kept relative to the
 * closest element with an id: {@code bridge-ref:<id>/@steps.2}. References to another file have the
 * prefix of its {@link FileType} before the id.
 */
public final class Positions {

    static final String STABLE = "bridge-ref:";
    private static final Pattern STABLE_REFERENCE = Pattern.compile(STABLE + "([^\\s\"]+?)((?:/@[^\\s\"/]+)*)(?=[\\s\"])");
    private static final Pattern STEP = Pattern.compile("/@([^./]+)(?:\\.(\\d+))?");
    private static final Pattern REFERENCE = Pattern.compile("(?:[^\\s\"]*#)?//@[^\\s\"]+");
    /** Elements without an id have a key while the bridge works on them. It is not written. */
    private static final Pattern KEY_WITHOUT_ID = Pattern.compile(
            " id=\"" + edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element.NO_ID + "[^\"]*\"");

    private Positions() {
    }

    /** The references by position in an XMI text, in their order. */
    public static List<String> in(String text) {
        return REFERENCE.matcher(text).results().map(MatchResult::group).toList();
    }

    static void makeStable(Element root) {
        for (int i = 0; i < root.getAttributes().getLength(); i++) {
            final Node attribute = root.getAttributes().item(i);
            if (attribute.getNodeValue().contains("//@") && !attribute.getNodeValue().contains("#")) {
                final List<String> tokens = new ArrayList<>();
                for (final String token : attribute.getNodeValue().split(" ")) {
                    tokens.add(token.startsWith("//@") ? stable(root.getOwnerDocument().getDocumentElement(), token) : token);
                }
                attribute.setNodeValue(String.join(" ", tokens));
            }
        }
        Xml.children(root).forEach(Positions::makeStable);
    }

    private static String stable(Element root, String reference) {
        Element current = root;
        String result = reference;
        final Matcher step = STEP.matcher(reference);
        while (step.find()) {
            current = next(current, step);
            if (current == null) {
                return reference;
            }
            if (!current.getAttribute("id").isEmpty()) {
                result = STABLE + current.getAttribute("id") + reference.substring(step.end());
            }
        }
        return result;
    }

    /** Element at a position such as {@code //@nodeRepository/@nodes.0}, or {@code null}. */
    static Element find(Element root, String fragment) {
        Element current = root;
        final Matcher step = STEP.matcher(fragment);
        while (current != null && step.find()) {
            current = next(current, step);
        }
        return current;
    }

    private static Element next(Element current, Matcher step) {
        final List<Element> list = Xml.children(current, step.group(1));
        final int index = step.group(2) == null ? 0 : Integer.parseInt(step.group(2));
        return index < list.size() ? list.get(index) : null;
    }

    /** Back to positions, which are the ones in the new texts. Returns the references that lead nowhere. */
    static List<String> restore(Map<FileType, StringBuilder> texts) {
        final List<String> missing = new ArrayList<>();
        final Map<FileType, Element> roots = new EnumMap<>(FileType.class);
        for (final Map.Entry<FileType, StringBuilder> text : texts.entrySet()) {
            roots.put(text.getKey(), Rest.parse(text.getValue().toString()));
        }
        for (final Map.Entry<FileType, StringBuilder> entry : texts.entrySet()) {
            final Matcher matcher = STABLE_REFERENCE.matcher(entry.getValue().toString());
            final StringBuilder out = new StringBuilder();
            while (matcher.find()) {
                FileType file = entry.getKey();
                String id = matcher.group(1);
                for (final FileType other : FileType.values()) {
                    if (!other.prefix.isEmpty() && id.startsWith(other.prefix)) {
                        file = other;
                        id = id.substring(other.prefix.length());
                    }
                }
                final Element target = roots.containsKey(file) ? findId(roots.get(file), id) : null;
                if (target == null) {
                    missing.add(id);
                }
                matcher.appendReplacement(out, Matcher.quoteReplacement(target == null ? matcher.group()
                        : "/" + position(target) + matcher.group(2)));
            }
            matcher.appendTail(out);
            entry.getValue().setLength(0);
            entry.getValue().append(KEY_WITHOUT_ID.matcher(out).replaceAll(""));
        }
        return missing;
    }

    private static Element findId(Element element, String id) {
        if (id.equals(element.getAttribute("id"))) {
            return element;
        }
        for (final Element child : Xml.children(element)) {
            final Element found = findId(child, id);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    private static String position(Element element) {
        if (!(element.getParentNode() instanceof Element parent)) {
            return "";
        }
        final String name = element.getLocalName();
        return position(parent) + "/@" + name
                + (Metamodels.get().isList(name) ? "." + Xml.children(parent, name).indexOf(element) : "");
    }
}
