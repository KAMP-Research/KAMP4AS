package edu.kit.ipd.sdq.kamp4as.arxmlimport;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * Plain DOM parser for an AUTOSAR System Description (ARXML) &mdash; without EMF, so that the
 * Parselogik unabhaengig testbar bleibt. Erzeugt ein neutrales Zwischenmodell ({@link ImportedModel}),
 * {@link ArxmlToHardwareConverter} then converts into an {@code as.ecore} hardware model.
 *
 * <p><b>Unterstuetzter Ausschnitt (Topologie + Kommunikation):</b></p>
 * <ul>
 *   <li>{@code ECU-INSTANCE} &rarr; ECU (SHORT-NAME).</li>
 *   <li>{@code *-CLUSTER} (CAN/CAN FD/FLEXRAY/LIN/ETHERNET) &rarr; bus of the matching type; baud
 *       rate from {@code BAUDRATE} resp. {@code CAN-FD-BAUDRATE}.</li>
 *   <li>{@code PHYSICAL-CHANNEL} &rarr; channel&rarr;cluster assignment; ECU attachment via the
 *       channel/cluster references of the {@code COMMUNICATION-CONNECTOR} of an ECU-INSTANCE.</li>
 *   <li>{@code I-SIGNAL} &rarr; signal (payload from {@code LENGTH} in bits &rarr; bytes).</li>
 *   <li>{@code I-SIGNAL-TRIGGERING} below a channel &rarr; bus of the signal; direction via the
 *       {@code COMMUNICATION-DIRECTION} of the referenced {@code I-SIGNAL-PORT}s (OUT=sender,
 *       IN=Empfaenger).</li>
 *   <li>Cycle time (optional) from the cyclic {@code I-PDU} timing specification.</li>
 * </ul>
 *
 * <p>References ({@code *-REF}) are resolved via the last SHORT-NAME segment of the AUTOSAR path
 * (leaf), which is reliable for unique short names. Namespace-agnostic (evaluated over the literal
 * tag names).</p>
 */
public final class ArxmlParser {

    private ArxmlParser() {
    }

    // ------------------------------------------------------------ Zwischenmodell

    /** Neutrales Ergebnis eines ARXML-Parselaufs (ohne EMF-Abhaengigkeit). */
    public static final class ImportedModel {
        public final List<EcuData> ecus = new ArrayList<EcuData>();
        public final List<BusData> buses = new ArrayList<BusData>();
        public final List<SignalData> signals = new ArrayList<SignalData>();
        /** Software-Anteil (→ PCM Repository + System). */
        public final List<SwComponentData> components = new ArrayList<SwComponentData>();
        public final List<SwInterfaceData> interfaces = new ArrayList<SwInterfaceData>();
        /** Info not mapped by KAMP that the exporter re-includes. */
        public final RoundtripModel roundtrip = new RoundtripModel();
    }

    public static final class EcuData {
        public String name;
        /** Knotentyp: "ECU" | "DCU" | "SENSOR" | "ACTUATOR" (Default ECU). */
        public String nodeType = "ECU";
        /** Namen der Busse, an denen der Knoten haengt. */
        public final Set<String> attachedBuses = new LinkedHashSet<String>();
    }

    /** type: "CAN" | "CANFD" | "FLEXRAY" | "LIN" | "ETHERNET". */
    public static final class BusData {
        public String name;
        public String type = "CAN";
        public double baudrate;
    }

    public static final class SignalData {
        public String name;
        public int payloadBytes;
        public double cycleTimeMs;
        public String busName;
        public String senderEcu;
        public final Set<String> receiverEcus = new LinkedHashSet<String>();
    }

    /** Software-Komponente (→ PCM {@code BasicComponent}); Provided/Required als Interface-Namen. */
    public static final class SwComponentData {
        public String name;
        public final Set<String> providedInterfaces = new LinkedHashSet<String>();
        public final Set<String> requiredInterfaces = new LinkedHashSet<String>();
    }

    /** Software interface (&rarr; PCM {@code OperationInterface} with signatures). */
    public static final class SwInterfaceData {
        public String name;
        public final List<String> signatures = new ArrayList<String>();
    }

    // ------------------------------------------------------------ Parsen

    public static ImportedModel parse(InputStream in) throws Exception {
        final DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(false);
        factory.setIgnoringComments(true);
        // No network access for DTDs/schemas (robust + safe).
        setFeatureQuietly(factory, "http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        factory.setValidating(false);
        final DocumentBuilder builder = factory.newDocumentBuilder();
        final Document doc = builder.parse(in);
        final Element root = doc.getDocumentElement();

        final ImportedModel model = new ImportedModel();

        // Indizes
        final Map<String, EcuData> ecusByName = new LinkedHashMap<String, EcuData>();
        final Map<String, BusData> busesByName = new LinkedHashMap<String, BusData>();
        final Map<String, String> channelToCluster = new LinkedHashMap<String, String>();
        final Map<String, SignalData> signalsByName = new LinkedHashMap<String, SignalData>();
        final Map<String, String[]> portToEcu = new LinkedHashMap<String, String[]>(); // port -> {ecu, dir}

        // 1) ECUs (+ Ports/Direction + referenzierte Kanaele/Cluster)
        for (final Element ecuElem : elementsByTag(root, "ECU-INSTANCE")) {
            final String name = shortName(ecuElem);
            if (name == null) {
                continue;
            }
            final EcuData ecu = new EcuData();
            ecu.name = name;
            ecusByName.put(name, ecu);
            model.ecus.add(ecu);

            for (final Element port : elementsByTag(ecuElem, "I-SIGNAL-PORT")) {
                final String portName = shortName(port);
                final String dir = descendantText(port, "COMMUNICATION-DIRECTION");
                if (portName != null && dir != null) {
                    portToEcu.put(portName, new String[] { name, dir.trim().toUpperCase() });
                }
            }
        }

        // 2) Cluster -> Bus (+ physische Kanaele)
        for (final Element cluster : clusterElements(root)) {
            final String name = shortName(cluster);
            if (name == null) {
                continue;
            }
            final BusData bus = new BusData();
            bus.name = name;
            bus.type = clusterType(cluster);
            bus.baudrate = clusterBaudrate(cluster, bus.type);
            busesByName.put(name, bus);
            model.buses.add(bus);

            for (final Element channel : physicalChannels(cluster)) {
                final String channelName = shortName(channel);
                if (channelName != null) {
                    channelToCluster.put(channelName, name);
                }
            }
        }

        // 3) ECU attachment: collect channel/cluster references below each ECU-INSTANCE
        for (final Element ecuElem : elementsByTag(root, "ECU-INSTANCE")) {
            final EcuData ecu = ecusByName.get(shortName(ecuElem));
            if (ecu == null) {
                continue;
            }
            for (final Element ref : refElements(ecuElem)) {
                final String leaf = leaf(text(ref));
                if (channelToCluster.containsKey(leaf)) {
                    ecu.attachedBuses.add(channelToCluster.get(leaf));
                } else if (busesByName.containsKey(leaf)) {
                    ecu.attachedBuses.add(leaf);
                }
            }
        }

        // 4) Signale (I-SIGNAL: LENGTH in Bit)
        for (final Element sigElem : elementsByTag(root, "I-SIGNAL")) {
            final String name = shortName(sigElem);
            if (name == null || signalsByName.containsKey(name)) {
                continue;
            }
            final SignalData signal = new SignalData();
            signal.name = name;
            signal.payloadBytes = bitsToBytes(parseInt(descendantText(sigElem, "LENGTH")));
            signalsByName.put(name, signal);
            model.signals.add(signal);
        }

        // 5) Bus + direction via I-SIGNAL-TRIGGERING per physical channel
        for (final Element channel : allPhysicalChannels(root)) {
            final String clusterName = channelToCluster.get(shortName(channel));
            if (clusterName == null) {
                continue;
            }
            for (final Element trig : elementsByTag(channel, "I-SIGNAL-TRIGGERING")) {
                final SignalData signal = signalsByName.get(leaf(descendantRefText(trig, "I-SIGNAL-REF")));
                if (signal == null) {
                    continue;
                }
                signal.busName = clusterName;
                for (final Element portRef : elementsByTag(trig, "I-SIGNAL-PORT-REF")) {
                    final String[] ecuDir = portToEcu.get(leaf(text(portRef)));
                    if (ecuDir == null) {
                        continue;
                    }
                    if ("OUT".equals(ecuDir[1])) {
                        signal.senderEcu = ecuDir[0];
                    } else {
                        signal.receiverEcus.add(ecuDir[0]);
                    }
                }
            }
        }

        // 6) Cycle time from the cyclic I-PDU timing specification (best effort)
        for (final Element pdu : elementsByTag(root, "I-SIGNAL-I-PDU")) {
            final double cycleMs = cyclicTimeMs(pdu);
            if (cycleMs <= 0) {
                continue;
            }
            for (final Element mapping : elementsByTag(pdu, "I-SIGNAL-TO-I-PDU-MAPPING")) {
                final SignalData signal = signalsByName.get(leaf(descendantRefText(mapping, "I-SIGNAL-REF")));
                if (signal != null && signal.cycleTimeMs <= 0) {
                    signal.cycleTimeMs = cycleMs;
                }
            }
        }

        // 7) Software-Architektur (SW-Komponenten + Port-Interfaces) -> PCM-Repository/-System
        parseSoftware(root, model);

        // 8) Roundtrip: preserve info not mapped by KAMP for the later export
        captureRoundtrip(root, model);

        return model;
    }

    // ------------------------------------------------------------ Software helpers

    /**
     * Reads the software part of an AUTOSAR System Description: {@code SENDER-RECEIVER-INTERFACE}
     * and {@code CLIENT-SERVER-INTERFACE} become {@link SwInterfaceData} (signatures from the
     * {@code VARIABLE-DATA-PROTOTYPE}s resp. {@code OPERATION}s), the {@code *-SW-COMPONENT-TYPE}s
     * (except {@code COMPOSITION-...}) become {@link SwComponentData}; provided/required are derived
     * from the {@code P-PORT}/{@code R-PORT}/{@code PR-PORT} prototypes and their interface references.
     */
    private static void parseSoftware(Element root, ImportedModel model) {
        for (final Element ifc : interfaceElements(root)) {
            final String name = shortName(ifc);
            if (name == null) {
                continue;
            }
            final SwInterfaceData data = new SwInterfaceData();
            data.name = name;
            for (final Element vdp : elementsByTag(ifc, "VARIABLE-DATA-PROTOTYPE")) {
                addName(data.signatures, shortName(vdp));
            }
            for (final Element op : elementsByTag(ifc, "OPERATION")) {
                addName(data.signatures, shortName(op));
            }
            if (data.signatures.isEmpty()) {
                data.signatures.add(name); // Fallback: eine Signatur = Interfacename
            }
            model.interfaces.add(data);
        }
        for (final Element comp : componentElements(root)) {
            final String name = shortName(comp);
            if (name == null) {
                continue;
            }
            final SwComponentData data = new SwComponentData();
            data.name = name;
            for (final Element pport : elementsByTag(comp, "P-PORT-PROTOTYPE")) {
                addName(data.providedInterfaces, leaf(descendantText(pport, "PROVIDED-INTERFACE-TREF")));
            }
            for (final Element rport : elementsByTag(comp, "R-PORT-PROTOTYPE")) {
                addName(data.requiredInterfaces, leaf(descendantText(rport, "REQUIRED-INTERFACE-TREF")));
            }
            for (final Element prport : elementsByTag(comp, "PR-PORT-PROTOTYPE")) {
                addName(data.providedInterfaces, leaf(descendantText(prport, "PROVIDED-INTERFACE-TREF")));
                addName(data.requiredInterfaces, leaf(descendantText(prport, "REQUIRED-INTERFACE-TREF")));
            }
            model.components.add(data);
        }
    }

    /** Only real communication interfaces (sender-receiver / client-server) with their own short name. */
    private static List<Element> interfaceElements(Element root) {
        final List<Element> result = new ArrayList<Element>();
        for (final Element e : elementsByTagSuffix(root, "-INTERFACE")) {
            final String tag = e.getTagName().toUpperCase();
            if ((tag.endsWith("SENDER-RECEIVER-INTERFACE") || tag.endsWith("CLIENT-SERVER-INTERFACE"))
                    && shortName(e) != null) {
                result.add(e);
            }
        }
        return result;
    }

    /** All {@code *-SW-COMPONENT-TYPE} except the composition (which forms the system container). */
    private static List<Element> componentElements(Element root) {
        final List<Element> result = new ArrayList<Element>();
        for (final Element e : elementsByTagSuffix(root, "-SW-COMPONENT-TYPE")) {
            if (!e.getTagName().toUpperCase().startsWith("COMPOSITION") && shortName(e) != null) {
                result.add(e);
            }
        }
        return result;
    }

    private static void addName(java.util.Collection<String> target, String name) {
        if (name != null && !name.isEmpty()) {
            target.add(name);
        }
    }

    // ------------------------------------------------------------ Roundtrip capture

    /**
     * Preserves the information discarded by KAMP4AS during import in the {@link RoundtripModel}:
     * per element the AR-PACKAGE path, the original bit length of the signals, and all top-level
     * {@code AR-PACKAGE}s not modelled by KAMP (e.g. {@code Pdus}) verbatim as a raw block.
     */
    private static void captureRoundtrip(Element root, ImportedModel model) {
        model.roundtrip.sourceFormat = "ARXML";
        for (final Element ecu : elementsByTag(root, "ECU-INSTANCE")) {
            recordPackage(model, ecu);
        }
        for (final Element cluster : clusterElements(root)) {
            recordPackage(model, cluster);
        }
        for (final Element signal : elementsByTag(root, "I-SIGNAL")) {
            final String id = shortName(signal);
            if (id == null) {
                continue;
            }
            recordPackage(model, signal);
            final String bits = descendantText(signal, "LENGTH");
            if (bits != null) {
                model.roundtrip.put(id, "bits", bits.trim());
            }
        }
        for (final Element component : componentElements(root)) {
            recordPackage(model, component);
        }
        for (final Element iface : interfaceElements(root)) {
            recordPackage(model, iface);
        }
        for (final Element pkg : topLevelPackages(root)) {
            if (!isRecognizedPackage(pkg)) {
                model.roundtrip.addRawBlock("AR-PACKAGES", RoundtripModel.serialize(pkg));
            }
        }
    }

    private static void recordPackage(ImportedModel model, Element element) {
        final String id = shortName(element);
        final String path = packagePath(element);
        if (id != null && !path.isEmpty()) {
            model.roundtrip.put(id, "package", path);
        }
    }

    /** AR-PACKAGE path of an element (short names of the enclosing AR-PACKAGEs, '/'-separated). */
    private static String packagePath(Element element) {
        final List<String> segments = new ArrayList<String>();
        for (Node n = element.getParentNode(); n != null; n = n.getParentNode()) {
            if (n.getNodeType() == Node.ELEMENT_NODE && "AR-PACKAGE".equals(((Element) n).getTagName())) {
                final String sn = shortName((Element) n);
                if (sn != null) {
                    segments.add(0, sn);
                }
            }
        }
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < segments.size(); i++) {
            if (i > 0) {
                sb.append('/');
            }
            sb.append(segments.get(i));
        }
        return sb.toString();
    }

    /** Direct AR-PACKAGE children of the top-level AR-PACKAGES. */
    private static List<Element> topLevelPackages(Element root) {
        final List<Element> result = new ArrayList<Element>();
        for (Node packages = root.getFirstChild(); packages != null; packages = packages.getNextSibling()) {
            if (packages.getNodeType() != Node.ELEMENT_NODE || !"AR-PACKAGES".equals(((Element) packages).getTagName())) {
                continue;
            }
            for (Node pkg = packages.getFirstChild(); pkg != null; pkg = pkg.getNextSibling()) {
                if (pkg.getNodeType() == Node.ELEMENT_NODE && "AR-PACKAGE".equals(((Element) pkg).getTagName())) {
                    result.add((Element) pkg);
                }
            }
        }
        return result;
    }

    /** Does the package contain an element mapped by KAMP (ECU/bus/signal/SWC/interface)? */
    private static boolean isRecognizedPackage(Element pkg) {
        final NodeList all = pkg.getElementsByTagName("*");
        for (int i = 0; i < all.getLength(); i++) {
            final String tag = ((Element) all.item(i)).getTagName().toUpperCase();
            if (tag.equals("ECU-INSTANCE") || tag.equals("I-SIGNAL")
                    || (tag.endsWith("-CLUSTER") && !tag.endsWith("PHYSICAL-CLUSTER"))
                    || (tag.endsWith("-SW-COMPONENT-TYPE") && !tag.startsWith("COMPOSITION"))
                    || tag.endsWith("SENDER-RECEIVER-INTERFACE") || tag.endsWith("CLIENT-SERVER-INTERFACE")) {
                return true;
            }
        }
        return false;
    }

    // ------------------------------------------------------------ Cluster helpers

    private static List<Element> clusterElements(Element root) {
        final List<Element> result = new ArrayList<Element>();
        for (final Element e : elementsByTagSuffix(root, "-CLUSTER")) {
            // Only the concrete cluster containers with their own SHORT-NAME.
            if (shortName(e) != null) {
                result.add(e);
            }
        }
        return result;
    }

    private static String clusterType(Element cluster) {
        final String tag = cluster.getTagName().toUpperCase();
        if (tag.startsWith("FLEXRAY")) {
            return "FLEXRAY";
        }
        if (tag.startsWith("LIN")) {
            return "LIN";
        }
        if (tag.startsWith("ETHERNET")) {
            return "ETHERNET";
        }
        // CAN vs. CAN FD: FD if a CAN-FD-BAUDRATE is modelled.
        if (descendantText(cluster, "CAN-FD-BAUDRATE") != null) {
            return "CANFD";
        }
        return "CAN";
    }

    private static double clusterBaudrate(Element cluster, String type) {
        if ("CANFD".equals(type)) {
            final double fd = parseDouble(descendantText(cluster, "CAN-FD-BAUDRATE"));
            if (fd > 0) {
                return fd;
            }
        }
        final double baud = parseDouble(descendantText(cluster, "BAUDRATE"));
        if (baud > 0) {
            return baud;
        }
        final double speed = parseDouble(descendantText(cluster, "SPEED"));
        if (speed > 0) {
            return speed;
        }
        // Plausible defaults if no baud rate is modelled.
        if ("ETHERNET".equals(type)) {
            return 100000000.0;
        }
        if ("FLEXRAY".equals(type)) {
            return 10000000.0;
        }
        if ("LIN".equals(type)) {
            return 19200.0;
        }
        return 500000.0;
    }

    private static List<Element> physicalChannels(Element cluster) {
        return elementsByTagSuffix(cluster, "PHYSICAL-CHANNEL");
    }

    private static List<Element> allPhysicalChannels(Element root) {
        return elementsByTagSuffix(root, "PHYSICAL-CHANNEL");
    }

    private static double cyclicTimeMs(Element pdu) {
        // AUTOSAR: ... /CYCLIC-TIMING/TIME-PERIOD/VALUE (seconds). Simplified: first VALUE
        // below a TIME-PERIOD in the PDU subtree.
        for (final Element period : elementsByTag(pdu, "TIME-PERIOD")) {
            final double seconds = parseDouble(descendantText(period, "VALUE"));
            if (seconds > 0) {
                return seconds * 1000.0;
            }
        }
        // Alternative (some exports): a direct CYCLE-TIME in seconds.
        final double ct = parseDouble(descendantText(pdu, "CYCLE-TIME"));
        return ct > 0 ? ct * 1000.0 : 0.0;
    }

    // ------------------------------------------------------------ DOM helpers

    /** Direct or deeper descendant element with an exact tag name. */
    private static List<Element> elementsByTag(Element root, String tag) {
        final List<Element> result = new ArrayList<Element>();
        final NodeList list = root.getElementsByTagName(tag);
        for (int i = 0; i < list.getLength(); i++) {
            result.add((Element) list.item(i));
        }
        return result;
    }

    private static List<Element> elementsByTagSuffix(Element root, String suffix) {
        final List<Element> result = new ArrayList<Element>();
        final NodeList list = root.getElementsByTagName("*");
        for (int i = 0; i < list.getLength(); i++) {
            final Element e = (Element) list.item(i);
            if (e.getTagName().toUpperCase().endsWith(suffix)) {
                result.add(e);
            }
        }
        return result;
    }

    private static List<Element> refElements(Element root) {
        final List<Element> result = new ArrayList<Element>();
        final NodeList list = root.getElementsByTagName("*");
        for (int i = 0; i < list.getLength(); i++) {
            final Element e = (Element) list.item(i);
            if (e.getTagName().toUpperCase().endsWith("-REF")) {
                result.add(e);
            }
        }
        return result;
    }

    /** SHORT-NAME as a DIRECT child (not that of a descendant). */
    private static String shortName(Element element) {
        for (Node n = element.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n.getNodeType() == Node.ELEMENT_NODE && "SHORT-NAME".equals(((Element) n).getTagName())) {
                return text((Element) n);
            }
        }
        return null;
    }

    private static String descendantText(Element root, String tag) {
        final NodeList list = root.getElementsByTagName(tag);
        return list.getLength() > 0 ? text((Element) list.item(0)) : null;
    }

    private static String descendantRefText(Element root, String tag) {
        return descendantText(root, tag);
    }

    private static String text(Element e) {
        final String t = e.getTextContent();
        return t == null ? null : t.trim();
    }

    /** Letztes '/'-Segment eines AUTOSAR-Referenzpfads (leaf SHORT-NAME). */
    private static String leaf(String refPath) {
        if (refPath == null) {
            return null;
        }
        final String trimmed = refPath.trim();
        final int slash = trimmed.lastIndexOf('/');
        return slash >= 0 ? trimmed.substring(slash + 1) : trimmed;
    }

    private static int bitsToBytes(int bits) {
        return bits <= 0 ? 0 : (bits + 7) / 8;
    }

    private static int parseInt(String s) {
        try {
            return s == null ? 0 : Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static double parseDouble(String s) {
        try {
            return s == null ? 0.0 : Double.parseDouble(s.trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private static void setFeatureQuietly(DocumentBuilderFactory factory, String feature, boolean value) {
        try {
            factory.setFeature(feature, value);
        } catch (Exception ignored) {
            // Feature not supported -> ignore.
        }
    }
}
