package edu.kit.ipd.sdq.kamp4as.sysmlimport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.parsers.DocumentBuilderFactory;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import edu.kit.ipd.sdq.kamp4as.arxmlimport.RoundtripModel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;

/**
 * Exports the KAMP4AS models of a scenario folder back into the SysML v2 text profile (the same
 * reduced profile that {@link SysmlParser} reads) &mdash; <b>including the deployment</b> as
 * {@code Allocation} parts. Sources: {@code hardware.xmi} (EMF), {@code software.repository}/
 * {@code software.system} and {@code deployment.xmi} (DOM), plus {@code <base>.roundtrip}
 * ({@link RoundtripModel}); the package name and the {@code part}s not mapped during import are
 * restored from it.
 */
public class SysmlExporter {

    public String export(File folder, String baseName) throws Exception {
        final EEArchitecture arch = loadHardware(new File(folder, "hardware.xmi"));
        final Document repo = parse(new File(folder, "software.repository"));
        final Document system = parse(new File(folder, "software.system"));
        final Document deployment = parse(new File(folder, "deployment.xmi"));
        final RoundtripModel roundtrip = RoundtripModel.load(new File(folder, baseName + ".roundtrip"));

        final String packageName = orElse(roundtrip.get("__package__", "name"), "Vehicle");
        final StringBuilder b = new StringBuilder();
        b.append("// KAMP4AS - SysML v2 Export (aus den KAMP-Modellen erzeugt, inkl. Deployment).\n");
        b.append("package ").append(packageName).append(" {\n\n");

        if (arch != null && arch.getNodeRepository() != null) {
            b.append("    // Nodes\n");
            for (final HwNode node : arch.getNodeRepository().getNodes()) {
                final Set<String> buses = busesOf(node);
                b.append("    part ").append(name(node)).append(" : ").append(node.eClass().getName());
                if (buses.isEmpty()) {
                    b.append(";\n");
                } else {
                    b.append(" {\n        attribute buses = ").append(join(buses)).append(";\n    }\n");
                }
            }
            b.append("\n");
        }
        if (arch != null && arch.getBusRepository() != null) {
            b.append("    // Buses\n");
            for (final Bus bus : arch.getBusRepository().getBuses()) {
                b.append("    part ").append(name(bus)).append(" : ").append(bus.eClass().getName())
                 .append(" {\n        attribute baudrate = ").append(num(bus.getBaudrate())).append(";\n    }\n");
            }
            b.append("\n");
        }
        if (arch != null && arch.getSignalRepository() != null) {
            b.append("    // Signals\n");
            for (final Signal signal : arch.getSignalRepository().getSignals()) {
                b.append("    part ").append(name(signal)).append(" : Signal {\n");
                b.append("        attribute payloadBytes = ").append(signal.getPayloadBytes()).append(";\n");
                b.append("        attribute cycleTimeMs = ").append(num(signal.getCycleTimeMs())).append(";\n");
                if (signal.getCarriedBy() != null) {
                    b.append("        attribute carriedBy = ").append(name(signal.getCarriedBy())).append(";\n");
                }
                if (signal.getSenderPort() != null && signal.getSenderPort().getNode() != null) {
                    b.append("        attribute sender = ").append(name(signal.getSenderPort().getNode())).append(";\n");
                }
                final Set<String> receivers = new LinkedHashSet<String>();
                for (final Port receiver : signal.getReceiverPorts()) {
                    if (receiver.getNode() != null) {
                        receivers.add(name(receiver.getNode()));
                    }
                }
                if (!receivers.isEmpty()) {
                    b.append("        attribute receivers = ").append(join(receivers)).append(";\n");
                }
                b.append("    }\n");
            }
            b.append("\n");
        }

        // Software
        final Map<String, String> ifaceName = interfaceNamesById(repo);
        final List<Element> comps = elements(repo, "components__Repository");
        if (!comps.isEmpty()) {
            b.append("    // Software\n");
            for (final Element comp : comps) {
                final Set<String> provided = interfaceNames(comp, "providedRoles_InterfaceProvidingEntity",
                        "providedInterface__OperationProvidedRole", ifaceName);
                final Set<String> required = interfaceNames(comp, "requiredRoles_InterfaceRequiringEntity",
                        "requiredInterface__OperationRequiredRole", ifaceName);
                b.append("    part ").append(attr(comp, "entityName")).append(" : SwComponent {\n");
                if (!provided.isEmpty()) {
                    b.append("        attribute provides = ").append(join(provided)).append(";\n");
                }
                if (!required.isEmpty()) {
                    b.append("        attribute requires = ").append(join(required)).append(";\n");
                }
                b.append("    }\n");
            }
            for (final Element iface : elements(repo, "interfaces__Repository")) {
                final Set<String> signatures = new LinkedHashSet<String>();
                for (final Element sig : children(iface, "signatures__OperationInterface")) {
                    signatures.add(attr(sig, "entityName"));
                }
                b.append("    part ").append(attr(iface, "entityName")).append(" : SwInterface {\n");
                if (!signatures.isEmpty()) {
                    b.append("        attribute signatures = ").append(join(signatures)).append(";\n");
                }
                b.append("    }\n");
            }
            b.append("\n");
        }

        // Deployment (Allocation-parts)
        if (deployment != null) {
            final Map<String, String> acToComponent = assemblyToComponentName(repo, system);
            final List<Element> allocations = elements(deployment, "allocations");
            if (!allocations.isEmpty()) {
                b.append("    // Deployment (SWC -> ECU)\n");
                for (final Element alloc : allocations) {
                    final String ecu = leaf(childHref(alloc, "host"));
                    final String ac = leaf(childHref(alloc, "assemblyContext"));
                    final String component = orElse(acToComponent.get(ac), ac);
                    if (ecu == null || component == null) {
                        continue;
                    }
                    b.append("    part A_").append(component).append("_").append(ecu).append(" : Allocation {\n");
                    b.append("        attribute component = ").append(component).append(";\n");
                    b.append("        attribute host = ").append(ecu).append(";\n    }\n");
                }
                b.append("\n");
            }
        }

        // Parts preserved during import but not mapped
        final List<String> preserved = roundtrip.rawBlocksFor("parts");
        if (!preserved.isEmpty()) {
            b.append("    // Preserved elements (not mapped by KAMP)\n");
            for (final String part : preserved) {
                b.append("    ").append(part.trim()).append("\n");
            }
        }

        b.append("}\n");
        return b.toString();
    }

    public File exportToFile(File folder, String baseName) throws Exception {
        final File target = new File(folder, baseName + "-export.sysml");
        write(target, export(folder, baseName));
        return target;
    }

    // ------------------------------------------------------------ Helpers

    private Set<String> busesOf(HwNode node) {
        final Set<String> buses = new LinkedHashSet<String>();
        for (final Port port : node.getPorts()) {
            if (port.getBus() != null) {
                buses.add(name(port.getBus()));
            }
        }
        return buses;
    }

    private Set<String> interfaceNames(Element component, String roleTag, String refAttr, Map<String, String> ifaceName) {
        final Set<String> result = new LinkedHashSet<String>();
        for (final Element role : children(component, roleTag)) {
            final String n = ifaceName.get(attr(role, refAttr));
            if (n != null && !n.isEmpty()) {
                result.add(n);
            }
        }
        return result;
    }

    private Map<String, String> interfaceNamesById(Document repo) {
        final Map<String, String> result = new LinkedHashMap<String, String>();
        for (final Element iface : elements(repo, "interfaces__Repository")) {
            result.put(attr(iface, "id"), attr(iface, "entityName"));
        }
        return result;
    }

    private Map<String, String> assemblyToComponentName(Document repo, Document system) {
        final Map<String, String> componentNameById = new LinkedHashMap<String, String>();
        if (repo != null) {
            for (final Element comp : elements(repo, "components__Repository")) {
                componentNameById.put(attr(comp, "id"), attr(comp, "entityName"));
            }
        }
        final Map<String, String> result = new LinkedHashMap<String, String>();
        if (system != null) {
            for (final Element assembly : elements(system, "assemblyContexts__ComposedStructure")) {
                final String componentId = leaf(childHref(assembly, "encapsulatedComponent__AssemblyContext"));
                result.put(attr(assembly, "id"), componentNameById.get(componentId));
            }
        }
        return result;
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

    private String name(EObject o) {
        final EStructuralFeature f = o.eClass().getEStructuralFeature("entityName");
        final Object v = (f == null) ? null : o.eGet(f);
        return v == null ? "x" : v.toString();
    }

    private static String join(Set<String> values) {
        final StringBuilder sb = new StringBuilder();
        int i = 0;
        for (final String v : values) {
            if (i++ > 0) {
                sb.append(", ");
            }
            sb.append(v);
        }
        return sb.toString();
    }

    private static String orElse(String value, String fallback) {
        return (value == null || value.isEmpty()) ? fallback : value;
    }

    private static String num(double value) {
        return (value == Math.floor(value)) ? Long.toString((long) value) : Double.toString(value);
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
