package edu.kit.ipd.sdq.kamp4as.export;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.ChangePropagationStep;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;

/**
 * Exports the E/E topology together with the elements affected ("marked") by the analysis as
 * <b>Graphviz DOT</b> and <b>PlantUML</b>. Affected nodes/buses/gateways/signals/services are
 * highlighted in colour so that the "footprint" of a change propagation can be followed visually.
 *
 * <p>Edges are topology relations: node&mdash;bus (attachment), gateway&mdash;bus (routing),
 * sender&rarr;receiver per signal and provider&rarr;consumer per service. The affected elements are
 * derived generically from the {@code affectedElement} of all marks (seed + propagation steps).</p>
 */
public class PropagationGraphExporter {

    private static final String AFFECTED = "#f4a6a6";
    private static final String NEUTRAL_NODE = "#eef2ff";
    private static final String NEUTRAL_BUS = "#e8f5e9";
    private static final String NEUTRAL_GW = "#fff3e0";

    private final Map<EObject, String> ids = new IdentityHashMap<EObject, String>();
    private int counter;

    public void export(EEArchitecture arch, ASModificationRepository marks, File dotFile, File pumlFile)
            throws Exception {
        final Set<EObject> affected = collectAffected(marks);
        writeDot(arch, affected, dotFile);
        writePlantUml(arch, affected, pumlFile);
    }

    // ------------------------------------------------------------ betroffene Elemente

    private Set<EObject> collectAffected(ASModificationRepository marks) {
        final Set<EObject> affected = new LinkedHashSet<EObject>();
        if (marks == null) {
            return affected;
        }
        if (marks.getSeedModifications() != null) {
            addAffected(marks.getSeedModifications().eContents(), affected);
        }
        for (final ChangePropagationStep step : marks.getChangePropagationSteps()) {
            addAffected(step.eContents(), affected);
        }
        return affected;
    }

    private void addAffected(Iterable<EObject> markObjects, Set<EObject> affected) {
        for (final EObject mark : markObjects) {
            final EStructuralFeature feature = mark.eClass().getEStructuralFeature("affectedElement");
            if (feature != null) {
                final Object value = mark.eGet(feature);
                if (value instanceof EObject) {
                    affected.add((EObject) value);
                }
            }
        }
    }

    // ------------------------------------------------------------ Graphviz

    private void writeDot(EEArchitecture arch, Set<EObject> affected, File file) throws Exception {
        final Writer w = writer(file);
        try {
            w.write("digraph KAMP4AS {\n");
            w.write("  rankdir=LR;\n  node [fontname=\"Helvetica\", fontsize=10];\n");
            w.write("  edge [fontname=\"Helvetica\", fontsize=8, color=\"#888888\"];\n");
            if (arch != null) {
                for (final HwNode node : nodes(arch)) {
                    w.write("  " + id(node) + " [label=\"" + label(node) + "\", shape=box, style=\"filled,rounded\", fillcolor=\""
                            + fill(node, affected, NEUTRAL_NODE) + "\"];\n");
                }
                for (final Bus bus : buses(arch)) {
                    w.write("  " + id(bus) + " [label=\"" + label(bus) + "\", shape=cylinder, style=filled, fillcolor=\""
                            + fill(bus, affected, NEUTRAL_BUS) + "\"];\n");
                }
                for (final Gateway gw : gateways(arch)) {
                    w.write("  " + id(gw) + " [label=\"" + label(gw) + "\", shape=diamond, style=filled, fillcolor=\""
                            + fill(gw, affected, NEUTRAL_GW) + "\"];\n");
                }
                // Attachment edges node -- bus
                final Set<String> drawn = new LinkedHashSet<String>();
                for (final Bus bus : buses(arch)) {
                    for (final HwNode node : bus.getAttachedNodes()) {
                        edgeUndirected(w, drawn, node, bus);
                    }
                }
                for (final HwNode node : nodes(arch)) {
                    for (final Port port : node.getPorts()) {
                        if (port.getBus() != null) {
                            edgeUndirected(w, drawn, node, port.getBus());
                        }
                    }
                }
                for (final Gateway gw : gateways(arch)) {
                    for (final Bus bus : gw.getConnectedBuses()) {
                        w.write("  " + id(gw) + " -> " + id(bus) + " [dir=none, style=dashed];\n");
                    }
                }
                // Signal edges sender -> receiver
                for (final Signal signal : signals(arch)) {
                    final HwNode sender = sender(signal);
                    if (sender == null) {
                        continue;
                    }
                    final String color = affected.contains(signal) ? "#c0392b" : "#5b8def";
                    for (final Port rp : signal.getReceiverPorts()) {
                        if (rp.getNode() != null) {
                            w.write("  " + id(sender) + " -> " + id(rp.getNode()) + " [label=\""
                                    + escapeDot(name(signal)) + "\", color=\"" + color + "\"];\n");
                        }
                    }
                }
                // Dienstkanten Anbieter -> Konsument
                for (final ServiceInstance inst : instances(arch)) {
                    if (inst.getProvider() == null) {
                        continue;
                    }
                    final boolean aff = inst.getService() != null && affected.contains(inst.getService());
                    final String color = aff ? "#c0392b" : "#8e44ad";
                    for (final HwNode consumer : inst.getConsumers()) {
                        w.write("  " + id(inst.getProvider()) + " -> " + id(consumer) + " [label=\""
                                + escapeDot(name(inst.getService())) + "\", style=dotted, color=\"" + color + "\"];\n");
                    }
                }
            }
            w.write("}\n");
        } finally {
            w.close();
        }
    }

    private void edgeUndirected(Writer w, Set<String> drawn, HwNode node, Bus bus) throws Exception {
        final String key = id(node) + "--" + id(bus);
        if (drawn.add(key)) {
            w.write("  " + id(node) + " -> " + id(bus) + " [dir=none];\n");
        }
    }

    // ------------------------------------------------------------ PlantUML

    private void writePlantUml(EEArchitecture arch, Set<EObject> affected, File file) throws Exception {
        final Writer w = writer(file);
        try {
            w.write("@startuml\nskinparam shadowing false\nskinparam defaultFontName Helvetica\nleft to right direction\n");
            if (arch != null) {
                for (final HwNode node : nodes(arch)) {
                    w.write("rectangle \"" + label(node) + "\" as " + id(node) + " " + pumlColor(node, affected) + "\n");
                }
                for (final Bus bus : buses(arch)) {
                    w.write("node \"" + label(bus) + "\" as " + id(bus) + " " + pumlColor(bus, affected) + "\n");
                }
                for (final Gateway gw : gateways(arch)) {
                    w.write("rectangle \"" + label(gw) + "\" as " + id(gw) + " " + pumlColor(gw, affected) + "\n");
                }
                final Set<String> drawn = new LinkedHashSet<String>();
                for (final Bus bus : buses(arch)) {
                    for (final HwNode node : bus.getAttachedNodes()) {
                        pumlEdge(w, drawn, node, bus);
                    }
                }
                for (final HwNode node : nodes(arch)) {
                    for (final Port port : node.getPorts()) {
                        if (port.getBus() != null) {
                            pumlEdge(w, drawn, node, port.getBus());
                        }
                    }
                }
                for (final Gateway gw : gateways(arch)) {
                    for (final Bus bus : gw.getConnectedBuses()) {
                        w.write(id(gw) + " ... " + id(bus) + "\n");
                    }
                }
                for (final Signal signal : signals(arch)) {
                    final HwNode sender = sender(signal);
                    if (sender == null) {
                        continue;
                    }
                    for (final Port rp : signal.getReceiverPorts()) {
                        if (rp.getNode() != null) {
                            w.write(id(sender) + " --> " + id(rp.getNode()) + " : " + escapePuml(name(signal)) + "\n");
                        }
                    }
                }
                for (final ServiceInstance inst : instances(arch)) {
                    if (inst.getProvider() == null) {
                        continue;
                    }
                    for (final HwNode consumer : inst.getConsumers()) {
                        w.write(id(inst.getProvider()) + " ..> " + id(consumer) + " : " + escapePuml(name(inst.getService())) + "\n");
                    }
                }
            }
            w.write("@enduml\n");
        } finally {
            w.close();
        }
    }

    private void pumlEdge(Writer w, Set<String> drawn, HwNode node, Bus bus) throws Exception {
        final String key = id(node) + "--" + id(bus);
        if (drawn.add(key)) {
            w.write(id(node) + " -- " + id(bus) + "\n");
        }
    }

    private String pumlColor(EObject e, Set<EObject> affected) {
        return affected.contains(e) ? "#f4a6a6" : "#eef2ff";
    }

    // ------------------------------------------------------------ Helpers

    private String fill(EObject e, Set<EObject> affected, String neutral) {
        return affected.contains(e) ? AFFECTED : neutral;
    }

    private String id(EObject e) {
        String existing = ids.get(e);
        if (existing != null) {
            return existing;
        }
        final String generated = "n" + (counter++);
        ids.put(e, generated);
        return generated;
    }

    private String label(EObject e) {
        return escapeDot(name(e) + "\\n(" + e.eClass().getName() + ")");
    }

    private String name(EObject e) {
        if (e == null) {
            return "?";
        }
        final EStructuralFeature feature = e.eClass().getEStructuralFeature("entityName");
        if (feature != null) {
            final Object value = e.eGet(feature);
            if (value != null && !value.toString().isEmpty()) {
                return value.toString();
            }
        }
        return e.eClass().getName();
    }

    private HwNode sender(Signal signal) {
        return signal.getSenderPort() == null ? null : signal.getSenderPort().getNode();
    }

    private String escapeDot(String s) {
        return s == null ? "" : s.replace("\"", "\\\"");
    }

    private String escapePuml(String s) {
        return s == null ? "" : s.replace("\n", " ").replace("\"", "'");
    }

    private Writer writer(File file) throws Exception {
        return new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8);
    }

    // ---- null-sichere Repository-Zugriffe ----

    private Iterable<HwNode> nodes(EEArchitecture arch) {
        return arch.getNodeRepository() != null ? arch.getNodeRepository().getNodes()
                : java.util.Collections.<HwNode>emptyList();
    }

    private Iterable<Bus> buses(EEArchitecture arch) {
        return arch.getBusRepository() != null ? arch.getBusRepository().getBuses()
                : java.util.Collections.<Bus>emptyList();
    }

    private Iterable<Gateway> gateways(EEArchitecture arch) {
        return arch.getGatewayRepository() != null ? arch.getGatewayRepository().getGateways()
                : java.util.Collections.<Gateway>emptyList();
    }

    private Iterable<Signal> signals(EEArchitecture arch) {
        return arch.getSignalRepository() != null ? arch.getSignalRepository().getSignals()
                : java.util.Collections.<Signal>emptyList();
    }

    private Iterable<ServiceInstance> instances(EEArchitecture arch) {
        return arch.getServiceRepository() != null ? arch.getServiceRepository().getInstances()
                : java.util.Collections.<ServiceInstance>emptyList();
    }
}
