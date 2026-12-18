package edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

import edu.kit.ipd.sdq.kamp4as.sysmlbridge.Bridge.Document;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.BridgeException;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Element;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Feature;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.FileType;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Kind;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Model;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.model.Typed;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.Schema.Container;
import edu.kit.ipd.sdq.kamp4as.sysmlbridge.palladio.Schema.Place;

/** Writes the model files and makes sure that Eclipse can load the result and that nothing got lost. */
public final class ModelWriter {

    private static final String PRIMITIVES = "pathmap://PCM_MODELS/PrimitiveTypes.repository#//@dataTypes__Repository.";

    private final Model model;
    private final Map<FileType, String> names;
    private final FileType file;
    private final Map<String, String> namespaces = new TreeMap<>();

    private ModelWriter(Model model, Map<FileType, String> names, FileType file) {
        this.model = model;
        this.names = names;
        this.file = file;
    }

    /**
     * @param names names of the files, for references between them
     * @return the texts of all files that have a root element
     */
    public static Map<FileType, String> write(Model model, Map<FileType, String> names) throws BridgeException {
        final List<String> problems = danglingReferences(model);
        final Model prepared = withValidAnchors(model);
        final Map<FileType, StringBuilder> texts = new EnumMap<>(FileType.class);
        if (problems.isEmpty()) {
            for (final FileType file : model.files()) {
                texts.put(file, new StringBuilder(new ModelWriter(prepared, names, file).write()));
            }
            Positions.restore(texts).forEach(id -> problems.add("There is still a reference to a part of the missing element " + id));
        }
        final Map<FileType, String> result = new EnumMap<>(FileType.class);
        final Map<FileType, Document> documents = new EnumMap<>(FileType.class);
        texts.forEach((file, text) -> {
            result.put(file, text.toString());
            documents.put(file, new Document(names.get(file), text.toString()));
            problems.addAll(Metamodels.get().problems(text.toString(), names.get(file)));
        });
        if (!problems.isEmpty()) {
            throw new BridgeException("The result would not be a valid model", problems);
        }
        final List<String> differences = prepared.differences(ModelReader.read(documents, prepared.all()));
        if (!differences.isEmpty()) {
            throw new IllegalStateException("Internal error: the new model files do not say what they should: " + differences);
        }
        return result;
    }

    private static List<String> danglingReferences(Model model) {
        final List<String> problems = new ArrayList<>();
        for (final Element element : model.all()) {
            for (final Feature feature : element.kind().features) {
                for (final String key : keysIn(feature, element.value(feature.name()))) {
                    if (!model.contains(key)) {
                        problems.add(element.kind().label() + " " + model.path(element) + " refers to the missing element " + key
                                + " (" + feature.name() + ")");
                    }
                }
            }
        }
        return problems;
    }

    private static List<String> keysIn(Feature feature, String value) {
        if (value == null || value.isEmpty()) {
            return List.of();
        }
        return switch (feature.type()) {
            case REFERENCE, REFERENCES, ROLE_PATH -> List.of(value.split(" "));
            case DATA_TYPE -> Typed.PRIMITIVES.contains(value) ? List.of() : List.of(value);
            case TYPED_LIST -> Typed.read(value).stream().map(Typed::type).filter(t -> !Typed.PRIMITIVES.contains(t)).toList();
            default -> List.of();
        };
    }

    // --------------------------------------------------------------------------------------- Anchors

    /** An anchor may have been removed or moved to another list; then the last element of the list counts. */
    private static Model withValidAnchors(Model model) {
        final Model result = new Model();
        for (final Element element : model.all()) {
            String rest = element.rest();
            if (rest != null && rest.contains("bridge:" + Rest.AFTER + "=")) {
                final org.w3c.dom.Element root = Rest.parse(rest);
                for (final org.w3c.dom.Element child : Xml.children(root)) {
                    if (element.kind() == Kind.ARCHITECTURE && Schema.container(child.getLocalName()) != null) {
                        Xml.children(child).forEach(c -> repairAnchor(c, element, child.getLocalName(), model));
                    } else {
                        repairAnchor(child, element, null, model);
                    }
                }
                rest = Rest.of(root, Xml.children(root));
            }
            result.add(element.with(element.name(), element.values(), rest));
        }
        return result;
    }

    private static void repairAnchor(org.w3c.dom.Element child, Element owner, String container, Model model) {
        final String after = child.getAttributeNS(Xml.REST, Rest.AFTER);
        final List<Element> list = Schema.placesIn(owner.kind()).stream()
                .filter(p -> p.list().equals(child.getLocalName()) && java.util.Objects.equals(p.container(), container))
                .findFirst().map(p -> members(model, owner, p)).orElse(List.of());
        if (!after.isEmpty() && list.stream().noneMatch(e -> e.id().equals(after))) {
            if (list.isEmpty()) {
                child.removeAttributeNS(Xml.REST, Rest.AFTER);
            } else {
                child.setAttributeNS(Xml.REST, "bridge:" + Rest.AFTER, list.get(list.size() - 1).id());
            }
        }
    }

    private static List<Element> members(Model model, Element owner, Place place) {
        return model.childrenOf(owner.key(), place.kind()).stream()
                .filter(e -> place.variant() == null || place.variant().equals(e.value("type"))).toList();
    }

    // --------------------------------------------------------------------------------------- Writing

    private String write() {
        namespaces.put("xmi", Xml.XMI);
        namespaces.put("xsi", Xml.XSI);
        final StringBuilder body = new StringBuilder();
        final Element root = model.root(file);
        write(root, qualified(Schema.rootType(file)), "xmi:version=\"2.0\"", "", body);
        final String head = "<" + qualified(Schema.rootType(file));
        return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" + head + Rest.declarations(namespaces) + body.substring(head.length());
    }

    private String qualified(Schema.Type type) {
        final String prefix = Metamodels.get().prefixOf(type.namespace());
        namespaces.put(prefix, type.namespace());
        return prefix + ":" + type.name();
    }

    private void write(Element given, String tag, String fixed, String indent, StringBuilder out) {
        final Element element = given.kind() == Kind.BUS ? model.withAllNodes(given) : given;
        out.append(indent).append('<').append(tag);
        if (!fixed.isEmpty()) {
            out.append(' ').append(fixed);
        }
        attribute("id", element.id(), out);
        if (!element.name().isEmpty() || file == FileType.REPOSITORY || file == FileType.SYSTEM) {
            attribute("entityName", element.name(), out);
        }
        final String inner = indent + "  ";
        final StringBuilder body = new StringBuilder();
        for (final Feature feature : element.kind().features) {
            if (element.value(feature.name()) != null) {
                write(element, feature, element.value(feature.name()), inner, out, body);
            }
        }
        final org.w3c.dom.Element rest = element.rest() == null ? null : Rest.parse(element.rest());
        if (element.kind() == Kind.PORT && (rest == null || !rest.hasAttribute("node"))) {
            reference("node", element.owner(), inner, out, body);
        }
        if (rest != null) {
            Xml.writeAttributes(rest, out, namespaces);
        }
        writeChildren(element, rest, inner, body);
        out.append(body.isEmpty() ? "/>\n" : ">\n" + body + indent + "</" + tag + ">\n");
    }

    private void write(Element element, Feature feature, String value, String indent, StringBuilder attributes, StringBuilder body) {
        final String name = Schema.xmlName(element.kind(), feature, element.value("type"));
        switch (feature.type()) {
            case VARIANT -> { }
            case REFERENCE, REFERENCES -> reference(name, value, indent, attributes, body);
            case ROLE_PATH -> {
                final Schema.ConnectorType type = Schema.connectorType(element);
                final List<String> references = feature.name().equals("from") ? type.from() : type.to();
                final String[] keys = value.split(" ");
                for (int i = 0; i < keys.length; i++) {
                    reference(references.get(i), keys[i], indent, attributes, body);
                }
            }
            case DATA_TYPE -> dataType(name, value, indent, attributes, body);
            case TYPED_LIST -> {
                final boolean parameters = feature.name().equals("parameters");
                final String tag = parameters ? Schema.PARAMETERS : Schema.INNER_DECLARATIONS;
                for (final Typed entry : Typed.read(value)) {
                    body.append(indent).append('<').append(tag);
                    attribute(parameters ? "parameterName" : "entityName", entry.name(), body);
                    if (parameters && !Typed.NONE.equals(entry.modifier())) {
                        attribute("modifier__Parameter", entry.modifier(), body);
                    }
                    final StringBuilder type = new StringBuilder();
                    dataType(parameters ? "dataType__Parameter" : "datatype_InnerDeclaration", entry.type(), indent + "  ", body, type);
                    body.append(type.isEmpty() ? "/>\n" : ">\n" + type + indent + "</" + tag + ">\n");
                }
            }
            default -> attribute(name, value, attributes);
        }
    }

    private static void attribute(String name, String value, StringBuilder out) {
        out.append(' ').append(name).append("=\"").append(Xml.escape(value)).append('"');
    }

    private void dataType(String name, String value, String indent, StringBuilder attributes, StringBuilder body) {
        if (Typed.PRIMITIVES.contains(value)) {
            body.append(indent).append('<').append(name).append(" xsi:type=\"")
                    .append(qualified(new Schema.Type(Schema.REPOSITORY, "PrimitiveDataType"))).append("\" href=\"")
                    .append(PRIMITIVES).append(Typed.PRIMITIVES.indexOf(value)).append("\"/>\n");
        } else {
            reference(name, value, indent, attributes, body);
        }
    }

    /** References inside a file are attributes, those to other files are child elements. */
    private void reference(String name, String keys, String indent, StringBuilder attributes, StringBuilder body) {
        final List<Element> targets = new ArrayList<>();
        for (final String key : keys.isEmpty() ? new String[0] : keys.split(" ")) {
            targets.add(model.get(key));
        }
        if (targets.isEmpty()) {
            return;
        }
        if (targets.stream().allMatch(t -> t.kind().file == file)) {
            attribute(name, targets.stream().map(t -> (t.hasId() ? "" : Positions.STABLE) + t.id()).collect(Collectors.joining(" ")),
                    attributes);
            return;
        }
        for (final Element target : targets) {
            body.append(indent).append('<').append(name);
            if (Schema.isAbstract(name)) {
                attribute("xsi:type", qualified(Schema.type(target.kind(), Schema.variantOf(target))), body);
            }
            body.append(" href=\"").append(Xml.escape(fileName(names.get(target.kind().file)))).append('#')
                    .append(target.hasId() ? Xml.escape(target.id()) : Positions.STABLE + target.key()).append("\"/>\n");
        }
    }

    /** EMF writes references as URIs. */
    private static String fileName(String name) {
        return org.eclipse.emf.common.util.URI.encodeSegment(name, false);
    }

    private void writeChildren(Element element, org.w3c.dom.Element rest, String indent, StringBuilder body) {
        final List<org.w3c.dom.Element> unmapped = rest == null ? List.of() : Xml.children(rest);
        final Set<String> done = new HashSet<>();
        if (element.kind() == Kind.ARCHITECTURE) {
            for (final Container container : Schema.CONTAINERS) {
                writeContainer(element, container, unmapped.stream().filter(e -> container.name().equals(e.getLocalName()))
                        .findFirst().orElse(null), indent, body);
                done.add(container.name());
            }
        } else {
            for (final Place place : Schema.placesIn(element.kind())) {
                writeList(element, place, unmapped, indent, body);
                done.add(place.list());
            }
        }
        unmapped.stream().filter(e -> !done.contains(e.getLocalName())).forEach(e -> Xml.write(e, indent, body, namespaces));
    }

    private void writeContainer(Element architecture, Container container, org.w3c.dom.Element rest, String indent, StringBuilder out) {
        final StringBuilder body = new StringBuilder();
        for (final Place place : Schema.placesIn(Kind.ARCHITECTURE)) {
            if (container.name().equals(place.container())) {
                writeList(architecture, place, rest == null ? List.of() : Xml.children(rest), indent + "  ", body);
            }
        }
        if (body.isEmpty() && rest == null && !container.mandatory()) {
            return;
        }
        out.append(indent).append('<').append(container.name());
        if (rest == null) {
            attribute("id", container.id(), out);
            attribute("entityName", container.entityName(), out);
        } else {
            Xml.writeAttributes(rest, out, namespaces);
        }
        out.append(body.isEmpty() ? "/>\n" : ">\n" + body + indent + "</" + container.name() + ">\n");
    }

    private void writeList(Element owner, Place place, List<org.w3c.dom.Element> unmapped, String indent, StringBuilder out) {
        final List<org.w3c.dom.Element> extra = unmapped.stream().filter(e -> place.list().equals(e.getLocalName())).toList();
        writeUnmapped(extra, "", indent, out);
        for (final Element child : members(model, owner, place)) {
            final String type = !Schema.needsType(child.kind()) ? ""
                    : "xsi:type=\"" + qualified(Schema.type(child.kind(), Schema.variantOf(child))) + "\"";
            write(child, place.list(), type, indent, out);
            writeUnmapped(extra, child.id(), indent, out);
        }
    }

    private void writeUnmapped(List<org.w3c.dom.Element> elements, String after, String indent, StringBuilder out) {
        for (final org.w3c.dom.Element element : elements) {
            if (element.getAttributeNS(Xml.REST, Rest.AFTER).equals(after)) {
                element.removeAttributeNS(Xml.REST, Rest.AFTER);
                Xml.write(element, indent, out, namespaces);
            }
        }
    }
}
