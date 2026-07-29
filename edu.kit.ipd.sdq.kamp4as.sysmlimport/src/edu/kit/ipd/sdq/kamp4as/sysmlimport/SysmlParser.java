package edu.kit.ipd.sdq.kamp4as.sysmlimport;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.BusData;
import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.EcuData;
import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.ImportedModel;
import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.SignalData;
import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.SwComponentData;
import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.SwInterfaceData;

/**
 * Parser for a <b>reduced SysML v2 text profile</b> &rarr; neutral {@link ImportedModel} (the same
 * intermediate model as the ARXML import; the conversion to {@code as.ecore} is done by the
 * gemeinsame {@code ArxmlToHardwareConverter}).
 *
 * <p><b>Unterstuetztes Profil</b> (SysML-v2-Textnotation, praxisnaher Ausschnitt):</p>
 * <pre>
 * package Vehicle {
 *   part radar    : ECU;                 // Node: ECU | DCU | Sensor | Actuator
 *   part adas     : DCU { attribute buses = canAdas; }
 *   part canAdas  : CanFdBus { attribute baudrate = 2000000; }   // Bus: Can/CanFd/FlexRay/Lin/AutomotiveEthernet + Bus
 *   part objects  : Signal {
 *       attribute payloadBytes = 8;
 *       attribute cycleTimeMs  = 20;
 *       attribute carriedBy    = canAdas;
 *       attribute sender       = radar;
 *       attribute receivers    = adas;
 *   }
 *   part perception : SwComponent { attribute provides  = IObjects; }  // &rarr; PCM BasicComponent
 *   part control    : SwComponent { attribute requires  = IObjects; }
 *   part IObjects   : SwInterface { attribute signatures = publish;  } // &rarr; PCM OperationInterface
 * }
 * </pre>
 *
 * <p>Nodes are attached to buses via their signals (sender/receiver) or via the optional
 * {@code buses} attribute. SysML constructs that are not mapped are ignored (tolerant parser).</p>
 */
public final class SysmlParser {

    private SysmlParser() {
    }

    public static ImportedModel parse(InputStream in) throws Exception {
        final List<String> tokens = tokenize(stripComments(read(in)));
        final List<Part> parts = new ArrayList<Part>();
        // Context stack of the open blocks; null = non-part block (e.g. package).
        final List<Part> context = new ArrayList<Part>();
        Part pending = null;
        String packageName = null;

        int i = 0;
        while (i < tokens.size()) {
            final String t = tokens.get(i);
            if ("part".equals(t) && i + 3 < tokens.size() && ":".equals(tokens.get(i + 2))) {
                final Part part = new Part(tokens.get(i + 1), tokens.get(i + 3));
                parts.add(part);
                pending = part;
                i += 4;
            } else if ("package".equals(t) && i + 1 < tokens.size()) {
                packageName = tokens.get(i + 1);
                i += 2;
            } else if ("attribute".equals(t) && i + 2 < tokens.size() && "=".equals(tokens.get(i + 2))) {
                final String key = tokens.get(i + 1);
                i += 3;
                final List<String> values = new ArrayList<String>();
                while (i < tokens.size() && !";".equals(tokens.get(i))) {
                    if (!",".equals(tokens.get(i))) {
                        values.add(tokens.get(i));
                    }
                    i++;
                }
                if (i < tokens.size()) {
                    i++; // ';' ueberspringen
                }
                final Part owner = context.isEmpty() ? null : context.get(context.size() - 1);
                if (owner != null) {
                    owner.attributes.put(key, values);
                }
            } else if ("{".equals(t)) {
                context.add(pending);
                pending = null;
                i++;
            } else if ("}".equals(t)) {
                if (!context.isEmpty()) {
                    context.remove(context.size() - 1);
                }
                i++;
            } else {
                i++;
            }
        }
        final ImportedModel model = toModel(parts);
        model.roundtrip.sourceFormat = "SYSML";
        if (packageName != null) {
            model.roundtrip.put("__package__", "name", packageName);
        }
        for (final Part part : parts) {
            if (!isRecognizedType(part.type)) {
                model.roundtrip.addRawBlock("parts", reconstructPart(part));
            }
        }
        return model;
    }

    private static boolean isRecognizedType(String type) {
        return isNode(type) || isBus(type) || "Signal".equalsIgnoreCase(type)
                || "SwComponent".equalsIgnoreCase(type) || "SwInterface".equalsIgnoreCase(type);
    }

    /** Rebuilds the textual {@code part} declaration (with attributes) for the export. */
    private static String reconstructPart(Part part) {
        final StringBuilder sb = new StringBuilder();
        sb.append("part ").append(part.name).append(" : ").append(part.type);
        if (part.attributes.isEmpty()) {
            return sb.append(";").toString();
        }
        sb.append(" {\n");
        for (final Map.Entry<String, List<String>> entry : part.attributes.entrySet()) {
            sb.append("        attribute ").append(entry.getKey()).append(" = ");
            for (int i = 0; i < entry.getValue().size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(entry.getValue().get(i));
            }
            sb.append(";\n");
        }
        return sb.append("    }").toString();
    }

    // ------------------------------------------------------------ Umsetzung

    private static ImportedModel toModel(List<Part> parts) {
        final ImportedModel model = new ImportedModel();
        for (final Part part : parts) {
            if (isNode(part.type)) {
                final EcuData node = new EcuData();
                node.name = part.name;
                node.nodeType = nodeType(part.type);
                node.attachedBuses.addAll(values(part, "buses"));
                node.attachedBuses.addAll(values(part, "bus"));
                model.ecus.add(node);
            } else if (isBus(part.type)) {
                final BusData bus = new BusData();
                bus.name = part.name;
                bus.type = busType(part.type);
                bus.baudrate = number(part, "baudrate");
                model.buses.add(bus);
            } else if ("Signal".equalsIgnoreCase(part.type)) {
                final SignalData signal = new SignalData();
                signal.name = part.name;
                signal.payloadBytes = (int) number(part, "payloadBytes");
                signal.cycleTimeMs = number(part, "cycleTimeMs");
                signal.busName = first(part, "carriedBy");
                signal.senderEcu = first(part, "sender");
                signal.receiverEcus.addAll(values(part, "receivers"));
                model.signals.add(signal);
            } else if ("SwComponent".equalsIgnoreCase(part.type)) {
                final SwComponentData component = new SwComponentData();
                component.name = part.name;
                component.providedInterfaces.addAll(values(part, "provides"));
                component.requiredInterfaces.addAll(values(part, "requires"));
                model.components.add(component);
            } else if ("SwInterface".equalsIgnoreCase(part.type)) {
                final SwInterfaceData iface = new SwInterfaceData();
                iface.name = part.name;
                iface.signatures.addAll(values(part, "signatures"));
                if (iface.signatures.isEmpty()) {
                    iface.signatures.add(part.name);
                }
                model.interfaces.add(iface);
            }
        }
        return model;
    }

    private static boolean isNode(String type) {
        return equalsAny(type, "ECU", "DCU", "Sensor", "Actuator");
    }

    private static String nodeType(String type) {
        if ("DCU".equalsIgnoreCase(type)) {
            return "DCU";
        }
        if ("Sensor".equalsIgnoreCase(type)) {
            return "SENSOR";
        }
        if ("Actuator".equalsIgnoreCase(type)) {
            return "ACTUATOR";
        }
        return "ECU";
    }

    private static boolean isBus(String type) {
        return equalsAny(type, "CanBus", "CanFdBus", "FlexRayBus", "LinBus", "AutomotiveEthernetBus");
    }

    private static String busType(String type) {
        if ("CanFdBus".equalsIgnoreCase(type)) {
            return "CANFD";
        }
        if ("FlexRayBus".equalsIgnoreCase(type)) {
            return "FLEXRAY";
        }
        if ("LinBus".equalsIgnoreCase(type)) {
            return "LIN";
        }
        if ("AutomotiveEthernetBus".equalsIgnoreCase(type)) {
            return "ETHERNET";
        }
        return "CAN";
    }

    // ------------------------------------------------------------ Attribute helpers

    private static List<String> values(Part part, String key) {
        final List<String> values = part.attributes.get(key);
        return values != null ? values : new ArrayList<String>();
    }

    private static String first(Part part, String key) {
        final List<String> values = part.attributes.get(key);
        return values != null && !values.isEmpty() ? values.get(0) : null;
    }

    private static double number(Part part, String key) {
        final String value = first(part, key);
        if (value == null) {
            return 0.0;
        }
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private static boolean equalsAny(String value, String... options) {
        for (final String option : options) {
            if (option.equalsIgnoreCase(value)) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------ Lexer

    private static List<String> tokenize(String s) {
        final List<String> tokens = new ArrayList<String>();
        int i = 0;
        final int n = s.length();
        while (i < n) {
            final char c = s.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
            } else if (c == '{' || c == '}' || c == ':' || c == ';' || c == '=' || c == ',') {
                tokens.add(String.valueOf(c));
                i++;
            } else if (Character.isLetter(c) || c == '_') {
                int j = i + 1;
                while (j < n && (Character.isLetterOrDigit(s.charAt(j)) || s.charAt(j) == '_')) {
                    j++;
                }
                tokens.add(s.substring(i, j));
                i = j;
            } else if (Character.isDigit(c) || (c == '-' && i + 1 < n && Character.isDigit(s.charAt(i + 1)))) {
                int j = i + 1;
                while (j < n && (Character.isDigit(s.charAt(j)) || s.charAt(j) == '.')) {
                    j++;
                }
                tokens.add(s.substring(i, j));
                i = j;
            } else {
                i++; // sonstige Zeichen (z. B. '<', '>') ignorieren
            }
        }
        return tokens;
    }

    private static String stripComments(String s) {
        final StringBuilder sb = new StringBuilder(s.length());
        int i = 0;
        final int n = s.length();
        while (i < n) {
            if (i + 1 < n && s.charAt(i) == '/' && s.charAt(i + 1) == '/') {
                while (i < n && s.charAt(i) != '\n') {
                    i++;
                }
            } else if (i + 1 < n && s.charAt(i) == '/' && s.charAt(i + 1) == '*') {
                i += 2;
                while (i + 1 < n && !(s.charAt(i) == '*' && s.charAt(i + 1) == '/')) {
                    i++;
                }
                i += 2;
            } else {
                sb.append(s.charAt(i));
                i++;
            }
        }
        return sb.toString();
    }

    private static String read(InputStream in) throws Exception {
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        final byte[] buffer = new byte[4096];
        int read;
        while ((read = in.read(buffer)) != -1) {
            out.write(buffer, 0, read);
        }
        return new String(out.toByteArray(), StandardCharsets.UTF_8);
    }

    /** A parsed SysML {@code part} with its attributes. */
    private static final class Part {
        final String name;
        final String type;
        final Map<String, List<String>> attributes = new LinkedHashMap<String, List<String>>();

        Part(String name, String type) {
            this.name = name;
            this.type = type;
        }
    }
}
