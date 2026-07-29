package edu.kit.ipd.sdq.kamp4as.arxmlimport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilderFactory;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;

/**
 * Exports the KAMP4AS models of a scenario folder back into an AUTOSAR System Description (ARXML)
 * &mdash; <b>including the deployment</b>. Counterpart to
 * {@link ArxmlParser}/{@link ArxmlToHardwareConverter}.
 *
 * <p>Sources: {@code hardware.xmi} (via EMF), {@code software.repository}/{@code software.system}
 * and {@code deployment.xmi} (via DOM), plus the {@code <base>.roundtrip} created during import
 * ({@link RoundtripModel}). The packages {@code Clusters}/{@code Ecus}/{@code Signals} (hardware),
 * {@code PortInterfaces}/{@code SwComponents} (software) and {@code System} (root composition +
 * one {@code SWC-TO-ECU-MAPPING} per allocation = deployment) are generated. Packages preserved
 * verbatim during import but not modelled (e.g. {@code Pdus}) are re-inserted from the roundtrip
 * model; signal bit lengths are restored from it.</p>
 */
public class ArxmlExporter {

    /** Builds the ARXML from the models of the folder. */
    public String export(File folder, String baseName) throws Exception {
        final EEArchitecture arch = loadHardware(new File(folder, "hardware.xmi"));
        final Document repo = parse(new File(folder, "software.repository"));
        final Document system = parse(new File(folder, "software.system"));
        final Document deployment = parse(new File(folder, "deployment.xmi"));
        final RoundtripModel roundtrip = RoundtripModel.load(new File(folder, baseName + ".roundtrip"));

        final StringBuilder b = new StringBuilder();
        b.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        b.append("<AUTOSAR xmlns=\"http://autosar.org/schema/r4.0\">\n  <AR-PACKAGES>\n");
        if (arch != null) {
            appendClusters(b, arch);
            appendEcus(b, arch);
            appendSignals(b, arch, roundtrip);
        }
        appendPortInterfaces(b, repo);
        appendSwComponents(b, repo);
        appendSystem(b, repo, system, deployment);
        appendPreserved(b, roundtrip);
        b.append("  </AR-PACKAGES>\n</AUTOSAR>\n");
        return b.toString();
    }

    public File exportToFile(File folder, String baseName) throws Exception {
        final File target = new File(folder, baseName + "-export.arxml");
        write(target, export(folder, baseName));
        return target;
    }

    // ------------------------------------------------------------ Hardware-Pakete

    private void appendClusters(StringBuilder b, EEArchitecture arch) {
        if (arch.getBusRepository() == null) {
            return;
        }
        b.append("    <AR-PACKAGE>\n      <SHORT-NAME>Clusters</SHORT-NAME>\n      <ELEMENTS>\n");
        for (final Bus bus : arch.getBusRepository().getBuses()) {
            final String kind = kind(bus);
            final String cluster = clusterTag(kind);
            final String channelTag = kind + "-PHYSICAL-CHANNEL";
            b.append("        <").append(cluster).append(">\n");
            b.append("          <SHORT-NAME>").append(esc(name(bus))).append("</SHORT-NAME>\n");
            b.append("          <").append(cluster).append("-VARIANTS>\n            <").append(cluster).append("-CONDITIONAL>\n");
            if ("CANFD".equals(kindRaw(bus))) {
                b.append("              <BAUDRATE>500000</BAUDRATE>\n");
                b.append("              <CAN-FD-BAUDRATE>").append(num(bus.getBaudrate())).append("</CAN-FD-BAUDRATE>\n");
            } else {
                b.append("              <BAUDRATE>").append(num(bus.getBaudrate())).append("</BAUDRATE>\n");
            }
            b.append("              <PHYSICAL-CHANNELS>\n                <").append(channelTag).append(">\n");
            b.append("                  <SHORT-NAME>").append(esc(name(bus))).append("_CH</SHORT-NAME>\n");
            b.append("                  <I-SIGNAL-TRIGGERINGS>\n");
            for (final Signal signal : signalsOn(arch, bus)) {
                b.append("                    <I-SIGNAL-TRIGGERING>\n");
                b.append("                      <SHORT-NAME>ST_").append(esc(name(signal))).append("</SHORT-NAME>\n");
                b.append("                      <I-SIGNAL-PORT-REFS>\n");
                if (signal.getSenderPort() != null && signal.getSenderPort().getNode() != null) {
                    b.append(portRef(name(signal.getSenderPort().getNode()), name(signal), "Out"));
                }
                for (final Port receiver : signal.getReceiverPorts()) {
                    if (receiver.getNode() != null) {
                        b.append(portRef(name(receiver.getNode()), name(signal), "In"));
                    }
                }
                b.append("                      </I-SIGNAL-PORT-REFS>\n");
                b.append("                      <I-SIGNAL-REF DEST=\"I-SIGNAL\">/Signals/").append(esc(name(signal))).append("</I-SIGNAL-REF>\n");
                b.append("                    </I-SIGNAL-TRIGGERING>\n");
            }
            b.append("                  </I-SIGNAL-TRIGGERINGS>\n                </").append(channelTag).append(">\n");
            b.append("              </PHYSICAL-CHANNELS>\n            </").append(cluster).append("-CONDITIONAL>\n          </")
             .append(cluster).append("-VARIANTS>\n        </").append(cluster).append(">\n");
        }
        b.append("      </ELEMENTS>\n    </AR-PACKAGE>\n");
    }

    private String portRef(String ecu, String signal, String dir) {
        return "                        <I-SIGNAL-PORT-REF DEST=\"I-SIGNAL-PORT\">/Ecus/" + esc(ecu)
                + "/Conn/" + esc(signal) + "_" + dir + "</I-SIGNAL-PORT-REF>\n";
    }

    private void appendEcus(StringBuilder b, EEArchitecture arch) {
        if (arch.getNodeRepository() == null) {
            return;
        }
        b.append("    <AR-PACKAGE>\n      <SHORT-NAME>Ecus</SHORT-NAME>\n      <ELEMENTS>\n");
        for (final HwNode node : arch.getNodeRepository().getNodes()) {
            b.append("        <ECU-INSTANCE>\n          <SHORT-NAME>").append(esc(name(node))).append("</SHORT-NAME>\n");
            b.append("          <CONNECTORS>\n            <CAN-COMMUNICATION-CONNECTOR>\n              <SHORT-NAME>Conn</SHORT-NAME>\n");
            b.append("              <ECU-COMM-PORT-INSTANCES>\n");
            for (final String[] portInstance : portInstances(arch, node)) {
                b.append("                <I-SIGNAL-PORT>\n                  <SHORT-NAME>").append(esc(portInstance[0]))
                 .append("</SHORT-NAME>\n                  <COMMUNICATION-DIRECTION>").append(portInstance[1])
                 .append("</COMMUNICATION-DIRECTION>\n                </I-SIGNAL-PORT>\n");
            }
            b.append("              </ECU-COMM-PORT-INSTANCES>\n            </CAN-COMMUNICATION-CONNECTOR>\n          </CONNECTORS>\n");
            b.append("        </ECU-INSTANCE>\n");
        }
        b.append("      </ELEMENTS>\n    </AR-PACKAGE>\n");
    }

    /** Comm ports of an ECU: one per signal where it is sender (Out) resp. receiver (In). */
    private List<String[]> portInstances(EEArchitecture arch, HwNode node) {
        final List<String[]> result = new ArrayList<String[]>();
        if (arch.getSignalRepository() == null) {
            return result;
        }
        for (final Signal signal : arch.getSignalRepository().getSignals()) {
            if (signal.getSenderPort() != null && signal.getSenderPort().getNode() == node) {
                result.add(new String[] {name(signal) + "_Out", "OUT"});
            }
            for (final Port receiver : signal.getReceiverPorts()) {
                if (receiver.getNode() == node) {
                    result.add(new String[] {name(signal) + "_In", "IN"});
                }
            }
        }
        return result;
    }

    private void appendSignals(StringBuilder b, EEArchitecture arch, RoundtripModel roundtrip) {
        if (arch.getSignalRepository() == null) {
            return;
        }
        b.append("    <AR-PACKAGE>\n      <SHORT-NAME>Signals</SHORT-NAME>\n      <ELEMENTS>\n");
        for (final Signal signal : arch.getSignalRepository().getSignals()) {
            final String bits = roundtrip.get(name(signal), "bits");
            final int length = (bits != null) ? parseInt(bits, signal.getPayloadBytes() * 8) : signal.getPayloadBytes() * 8;
            b.append("        <I-SIGNAL>\n          <SHORT-NAME>").append(esc(name(signal))).append("</SHORT-NAME>\n");
            b.append("          <LENGTH>").append(length).append("</LENGTH>\n        </I-SIGNAL>\n");
        }
        b.append("      </ELEMENTS>\n    </AR-PACKAGE>\n");
    }

    // ------------------------------------------------------------ Software-Pakete (DOM)

    private void appendPortInterfaces(StringBuilder b, Document repo) {
        if (repo == null) {
            return;
        }
        final List<Element> ifaces = elements(repo, "interfaces__Repository");
        if (ifaces.isEmpty()) {
            return;
        }
        b.append("    <AR-PACKAGE>\n      <SHORT-NAME>PortInterfaces</SHORT-NAME>\n      <ELEMENTS>\n");
        for (final Element iface : ifaces) {
            b.append("        <SENDER-RECEIVER-INTERFACE>\n          <SHORT-NAME>").append(esc(attr(iface, "entityName")))
             .append("</SHORT-NAME>\n          <DATA-ELEMENTS>\n");
            for (final Element sig : children(iface, "signatures__OperationInterface")) {
                b.append("            <VARIABLE-DATA-PROTOTYPE>\n              <SHORT-NAME>").append(esc(attr(sig, "entityName")))
                 .append("</SHORT-NAME>\n            </VARIABLE-DATA-PROTOTYPE>\n");
            }
            b.append("          </DATA-ELEMENTS>\n        </SENDER-RECEIVER-INTERFACE>\n");
        }
        b.append("      </ELEMENTS>\n    </AR-PACKAGE>\n");
    }

    private void appendSwComponents(StringBuilder b, Document repo) {
        if (repo == null) {
            return;
        }
        final List<Element> comps = elements(repo, "components__Repository");
        if (comps.isEmpty()) {
            return;
        }
        final Map<String, String> ifaceName = interfaceNamesById(repo);
        b.append("    <AR-PACKAGE>\n      <SHORT-NAME>SwComponents</SHORT-NAME>\n      <ELEMENTS>\n");
        for (final Element comp : comps) {
            b.append("        <APPLICATION-SW-COMPONENT-TYPE>\n          <SHORT-NAME>").append(esc(attr(comp, "entityName")))
             .append("</SHORT-NAME>\n          <PORTS>\n");
            for (final Element role : children(comp, "providedRoles_InterfaceProvidingEntity")) {
                final String ifn = ifaceName.get(attr(role, "providedInterface__OperationProvidedRole"));
                b.append("            <P-PORT-PROTOTYPE>\n              <SHORT-NAME>PP_").append(esc(nz(ifn)))
                 .append("</SHORT-NAME>\n              <PROVIDED-INTERFACE-TREF DEST=\"SENDER-RECEIVER-INTERFACE\">/PortInterfaces/")
                 .append(esc(nz(ifn))).append("</PROVIDED-INTERFACE-TREF>\n            </P-PORT-PROTOTYPE>\n");
            }
            for (final Element role : children(comp, "requiredRoles_InterfaceRequiringEntity")) {
                final String ifn = ifaceName.get(attr(role, "requiredInterface__OperationRequiredRole"));
                b.append("            <R-PORT-PROTOTYPE>\n              <SHORT-NAME>RP_").append(esc(nz(ifn)))
                 .append("</SHORT-NAME>\n              <REQUIRED-INTERFACE-TREF DEST=\"SENDER-RECEIVER-INTERFACE\">/PortInterfaces/")
                 .append(esc(nz(ifn))).append("</REQUIRED-INTERFACE-TREF>\n            </R-PORT-PROTOTYPE>\n");
            }
            b.append("          </PORTS>\n        </APPLICATION-SW-COMPONENT-TYPE>\n");
        }
        b.append("      </ELEMENTS>\n    </AR-PACKAGE>\n");
    }

    // ------------------------------------------------------------ System-Paket (Deployment)

    private void appendSystem(StringBuilder b, Document repo, Document system, Document deployment) {
        if (system == null) {
            return;
        }
        final Map<String, String> acToComponent = assemblyToComponentName(repo, system);
        final List<Element> assemblies = elements(system, "assemblyContexts__ComposedStructure");
        b.append("    <AR-PACKAGE>\n      <SHORT-NAME>System</SHORT-NAME>\n      <ELEMENTS>\n");
        // SYSTEM with root composition and the deployment mappings.
        b.append("        <SYSTEM>\n          <SHORT-NAME>System</SHORT-NAME>\n");
        b.append("          <ROOT-SW-COMPOSITION-PROTOTYPE>\n            <SHORT-NAME>RootComposition</SHORT-NAME>\n");
        b.append("            <SOFTWARE-COMPOSITION-TREF DEST=\"COMPOSITION-SW-COMPONENT-TYPE\">/System/Composition</SOFTWARE-COMPOSITION-TREF>\n");
        b.append("          </ROOT-SW-COMPOSITION-PROTOTYPE>\n");
        b.append("          <MAPPINGS>\n            <SYSTEM-MAPPING>\n              <SHORT-NAME>Deployment</SHORT-NAME>\n              <SW-MAPPINGS>\n");
        if (deployment != null) {
            for (final Element alloc : elements(deployment, "allocations")) {
                final String ecu = leaf(childHref(alloc, "host"));
                final String ac = leaf(childHref(alloc, "assemblyContext"));
                if (ecu == null || ac == null) {
                    continue;
                }
                b.append("                <SWC-TO-ECU-MAPPING>\n                  <SHORT-NAME>M_").append(esc(ac)).append("_").append(esc(ecu))
                 .append("</SHORT-NAME>\n                  <COMPONENT-IREFS>\n                    <COMPONENT-IREF>\n");
                b.append("                      <TARGET-COMPONENT-REF DEST=\"SW-COMPONENT-PROTOTYPE\">/System/Composition/P_")
                 .append(esc(ac)).append("</TARGET-COMPONENT-REF>\n                    </COMPONENT-IREF>\n                  </COMPONENT-IREFS>\n");
                b.append("                  <ECU-INSTANCE-REF DEST=\"ECU-INSTANCE\">/Ecus/").append(esc(ecu))
                 .append("</ECU-INSTANCE-REF>\n                </SWC-TO-ECU-MAPPING>\n");
            }
        }
        b.append("              </SW-MAPPINGS>\n            </SYSTEM-MAPPING>\n          </MAPPINGS>\n        </SYSTEM>\n");
        // Composition with one SW-COMPONENT-PROTOTYPE per AssemblyContext.
        b.append("        <COMPOSITION-SW-COMPONENT-TYPE>\n          <SHORT-NAME>Composition</SHORT-NAME>\n          <COMPONENTS>\n");
        for (final Element assembly : assemblies) {
            final String ac = attr(assembly, "id");
            final String componentName = nz(acToComponent.get(ac));
            b.append("            <SW-COMPONENT-PROTOTYPE>\n              <SHORT-NAME>P_").append(esc(ac))
             .append("</SHORT-NAME>\n              <TYPE-TREF DEST=\"APPLICATION-SW-COMPONENT-TYPE\">/SwComponents/")
             .append(esc(componentName)).append("</TYPE-TREF>\n            </SW-COMPONENT-PROTOTYPE>\n");
        }
        b.append("          </COMPONENTS>\n        </COMPOSITION-SW-COMPONENT-TYPE>\n");
        b.append("      </ELEMENTS>\n    </AR-PACKAGE>\n");
    }

    private void appendPreserved(StringBuilder b, RoundtripModel roundtrip) {
        for (final String block : roundtrip.rawBlocksFor("AR-PACKAGES")) {
            b.append("    ").append(block.trim()).append("\n");
        }
    }

    // ------------------------------------------------------------ Software DOM helpers

    private Map<String, String> interfaceNamesById(Document repo) {
        final Map<String, String> result = new LinkedHashMap<String, String>();
        for (final Element iface : elements(repo, "interfaces__Repository")) {
            result.put(attr(iface, "id"), attr(iface, "entityName"));
        }
        return result;
    }

    /** AssemblyContext id (AC_x) -> component short name (entityName of the referenced component). */
    private Map<String, String> assemblyToComponentName(Document repo, Document system) {
        final Map<String, String> componentNameById = new LinkedHashMap<String, String>();
        if (repo != null) {
            for (final Element comp : elements(repo, "components__Repository")) {
                componentNameById.put(attr(comp, "id"), attr(comp, "entityName"));
            }
        }
        final Map<String, String> result = new LinkedHashMap<String, String>();
        for (final Element assembly : elements(system, "assemblyContexts__ComposedStructure")) {
            final String componentId = leaf(childHref(assembly, "encapsulatedComponent__AssemblyContext"));
            result.put(attr(assembly, "id"), componentNameById.get(componentId));
        }
        return result;
    }

    // ------------------------------------------------------------ Hardware helpers

    private List<Signal> signalsOn(EEArchitecture arch, Bus bus) {
        final List<Signal> result = new ArrayList<Signal>();
        if (arch.getSignalRepository() != null) {
            for (final Signal signal : arch.getSignalRepository().getSignals()) {
                if (signal.getCarriedBy() == bus) {
                    result.add(signal);
                }
            }
        }
        return result;
    }

    private String kindRaw(Bus bus) {
        final String c = bus.eClass().getName();
        if ("CanFdBus".equals(c)) {
            return "CANFD";
        }
        if ("FlexRayBus".equals(c)) {
            return "FLEXRAY";
        }
        if ("LinBus".equals(c)) {
            return "LIN";
        }
        if ("AutomotiveEthernetBus".equals(c)) {
            return "ETHERNET";
        }
        return "CAN";
    }

    /** AUTOSAR prefix for cluster/channel/connector (CAN FD falls back to CAN). */
    private String kind(Bus bus) {
        final String raw = kindRaw(bus);
        return "CANFD".equals(raw) ? "CAN" : raw;
    }

    private String clusterTag(String kind) {
        return kind + "-CLUSTER";
    }

    private EEArchitecture loadHardware(File file) {
        if (file == null || !file.exists()) {
            return null;
        }
        final ResourceSet rs = new ResourceSetImpl();
        rs.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
        final Resource resource = rs.getResource(URI.createFileURI(file.getAbsolutePath()), true);
        for (final Object content : resource.getContents()) {
            if (content instanceof EEArchitecture) {
                return (EEArchitecture) content;
            }
        }
        return null;
    }

    // ------------------------------------------------------------ DOM helpers

    private Document parse(File file) throws Exception {
        if (file == null || !file.exists()) {
            return null;
        }
        final DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(false);
        return factory.newDocumentBuilder().parse(file);
    }

    private List<Element> elements(Document doc, String tag) {
        final List<Element> result = new ArrayList<Element>();
        if (doc == null) {
            return result;
        }
        final NodeList list = doc.getElementsByTagName(tag);
        for (int i = 0; i < list.getLength(); i++) {
            result.add((Element) list.item(i));
        }
        return result;
    }

    private List<Element> children(Element parent, String tag) {
        final List<Element> result = new ArrayList<Element>();
        for (Node n = parent.getFirstChild(); n != null; n = n.getNextSibling()) {
            if (n.getNodeType() == Node.ELEMENT_NODE && tag.equals(((Element) n).getTagName())) {
                result.add((Element) n);
            }
        }
        return result;
    }

    private String childHref(Element parent, String tag) {
        for (final Element child : children(parent, tag)) {
            final String href = child.getAttribute("href");
            if (href != null && !href.isEmpty()) {
                return href;
            }
        }
        return null;
    }

    private String attr(Element e, String name) {
        return e == null ? "" : e.getAttribute(name);
    }

    private String leaf(String ref) {
        if (ref == null) {
            return null;
        }
        final int hash = ref.indexOf('#');
        return hash >= 0 ? ref.substring(hash + 1) : ref;
    }

    // ------------------------------------------------------------ other helpers

    private String name(org.eclipse.emf.ecore.EObject o) {
        final org.eclipse.emf.ecore.EStructuralFeature f = o.eClass().getEStructuralFeature("entityName");
        final Object v = (f == null) ? null : o.eGet(f);
        return v == null ? "x" : v.toString();
    }

    private static String num(double value) {
        return (value == Math.floor(value)) ? Long.toString((long) value) : Double.toString(value);
    }

    private static int parseInt(String s, int fallback) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return fallback;
        }
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static String esc(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private static void write(File file, String content) throws Exception {
        final Writer writer = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8);
        try {
            writer.write(content);
        } finally {
            writer.close();
        }
    }
}
