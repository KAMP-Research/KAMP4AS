package edu.kit.ipd.sdq.kamp4as.core.util;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedHashSet;
import java.util.Set;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath;

/**
 * Null-safe navigation helpers over the hardware model ({@link EEArchitecture}). Encapsulates the
 * recurring topology queries of the HW propagation and the analyses.
 */
public final class Topology {

    private Topology() {
    }

    /** Buses the node is attached to (via attachedNodes or one of its ports). */
    public static Set<Bus> busesOf(HwNode node, EEArchitecture arch) {
        final Set<Bus> result = new LinkedHashSet<>();
        if (node == null) {
            return result;
        }
        for (final Bus bus : buses(arch)) {
            if (bus.getAttachedNodes().contains(node)) {
                result.add(bus);
            }
        }
        for (final Port port : node.getPorts()) {
            if (port.getBus() != null) {
                result.add(port.getBus());
            }
        }
        return result;
    }

    /** Nodes on a bus (attachedNodes + nodes with a port on this bus). */
    public static Set<HwNode> nodesOnBus(Bus bus, EEArchitecture arch) {
        final Set<HwNode> result = new LinkedHashSet<>();
        if (bus == null) {
            return result;
        }
        result.addAll(bus.getAttachedNodes());
        for (final HwNode node : nodes(arch)) {
            for (final Port port : node.getPorts()) {
                if (port.getBus() == bus) {
                    result.add(node);
                    break;
                }
            }
        }
        return result;
    }

    /** Signals running over the bus (directly via carriedBy or as a hop in the SignalPath). */
    public static Set<Signal> signalsOnBus(Bus bus, EEArchitecture arch) {
        final Set<Signal> result = new LinkedHashSet<>();
        if (bus == null) {
            return result;
        }
        for (final Signal signal : signals(arch)) {
            if (signal.getCarriedBy() == bus) {
                result.add(signal);
            } else if (signal.getPath() != null && signal.getPath().getHops().contains(bus)) {
                result.add(signal);
            }
        }
        return result;
    }

    /** Gateways attaching this bus. */
    public static Set<Gateway> gatewaysOnBus(Bus bus, EEArchitecture arch) {
        final Set<Gateway> result = new LinkedHashSet<>();
        if (bus == null) {
            return result;
        }
        for (final Gateway gateway : gateways(arch)) {
            if (gateway.getConnectedBuses().contains(bus)) {
                result.add(gateway);
            }
        }
        return result;
    }

    /** Signals with a sender/receiver port at this node. */
    public static Set<Signal> signalsAtNode(HwNode node, EEArchitecture arch) {
        final Set<Signal> result = new LinkedHashSet<>();
        if (node == null) {
            return result;
        }
        for (final Signal signal : signals(arch)) {
            if (portNode(signal.getSenderPort()) == node) {
                result.add(signal);
                continue;
            }
            for (final Port receiver : signal.getReceiverPorts()) {
                if (portNode(receiver) == node) {
                    result.add(signal);
                    break;
                }
            }
        }
        return result;
    }

    /** Signals using this explicit path (refinement 3). */
    public static Set<Signal> signalsUsingPath(SignalPath path, EEArchitecture arch) {
        final Set<Signal> result = new LinkedHashSet<>();
        if (path == null) {
            return result;
        }
        for (final Signal signal : signals(arch)) {
            if (signal.getPath() == path) {
                result.add(signal);
            }
        }
        return result;
    }

    /**
     * Is there a bus path between two nodes &ndash; directly (shared bus) or via gateways
     * (breadth-first search over buses connected through gateways)?
     */
    public static boolean busPathExists(HwNode a, HwNode b, EEArchitecture arch) {
        if (a == null || b == null) {
            return false;
        }
        final Set<Bus> start = busesOf(a, arch);
        final Set<Bus> target = busesOf(b, arch);
        if (start.isEmpty() || target.isEmpty()) {
            return false;
        }
        final Set<Bus> visited = new LinkedHashSet<>(start);
        final Deque<Bus> queue = new ArrayDeque<>(start);
        while (!queue.isEmpty()) {
            final Bus current = queue.poll();
            if (target.contains(current)) {
                return true;
            }
            for (final Gateway gateway : gatewaysOnBus(current, arch)) {
                for (final Bus next : gateway.getConnectedBuses()) {
                    if (visited.add(next)) {
                        queue.add(next);
                    }
                }
            }
        }
        return false;
    }

    /** Power paths (PowerRails) supplying this node. */
    public static Set<PowerRail> railsSupplying(HwNode node, EEArchitecture arch) {
        final Set<PowerRail> result = new LinkedHashSet<>();
        if (node == null) {
            return result;
        }
        for (final PowerRail rail : rails(arch)) {
            if (rail.getSuppliedNodes().contains(node)) {
                result.add(rail);
            }
        }
        return result;
    }

    /** Summed power demand (watts) of all nodes supplied by a power path. */
    public static double railPowerDemand(PowerRail rail) {
        if (rail == null) {
            return 0.0;
        }
        double demand = 0.0;
        for (final HwNode node : rail.getSuppliedNodes()) {
            demand += node.getPowerConsumptionWatts();
        }
        return demand;
    }

    // ---- Service-oriented communication (AUTOSAR Adaptive) ----

    /** Instances (deployments) of a service. */
    public static Set<ServiceInstance> instancesOfService(ServiceInterface service, EEArchitecture arch) {
        final Set<ServiceInstance> result = new LinkedHashSet<>();
        if (service == null) {
            return result;
        }
        for (final ServiceInstance instance : serviceInstances(arch)) {
            if (instance.getService() == service) {
                result.add(instance);
            }
        }
        return result;
    }

    /** Instances offered by this node (provider). */
    public static Set<ServiceInstance> instancesProvidedBy(HwNode node, EEArchitecture arch) {
        final Set<ServiceInstance> result = new LinkedHashSet<>();
        if (node == null) {
            return result;
        }
        for (final ServiceInstance instance : serviceInstances(arch)) {
            if (instance.getProvider() == node) {
                result.add(instance);
            }
        }
        return result;
    }

    // ---- E2E timing ----

    /**
     * End-to-end latency of a signal (ms): sum of the transmission times per hop bus plus the
     * store-and-forward delays of the gateways along the explicit {@link SignalPath}. Without a
     * path, only the transmission time on the carrying bus is taken into account.
     */
    public static double endToEndLatencyMs(Signal signal) {
        if (signal == null) {
            return 0.0;
        }
        double latency = 0.0;
        final SignalPath path = signal.getPath();
        if (path != null && !path.getHops().isEmpty()) {
            for (final Bus hop : path.getHops()) {
                latency += transmissionMs(signal, hop);
            }
            for (final Gateway gateway : path.getGateways()) {
                latency += gateway.getForwardingLatencyMs();
            }
        } else if (signal.getCarriedBy() != null) {
            latency += transmissionMs(signal, signal.getCarriedBy());
        }
        return latency;
    }

    /** Transmission time (ms) of a signal on a bus: payloadBits / baudrate. */
    private static double transmissionMs(Signal signal, Bus bus) {
        if (bus == null || bus.getBaudrate() <= 0) {
            return 0.0;
        }
        return signal.getPayloadBytes() * 8.0 / bus.getBaudrate() * 1000.0;
    }

    /** Does the demand exceed the budget of the power path (power or fusing)? */
    public static boolean railOverloaded(PowerRail rail) {
        if (rail == null) {
            return false;
        }
        final double demand = railPowerDemand(rail);
        if (rail.getMaxPowerWatts() > 0 && demand > rail.getMaxPowerWatts()) {
            return true;
        }
        return rail.getFuseRatingAmps() > 0 && rail.getVoltage() > 0
                && (demand / rail.getVoltage()) > rail.getFuseRatingAmps();
    }

    private static HwNode portNode(Port port) {
        return port == null ? null : port.getNode();
    }

    // ---- null-safe repository access ----

    private static Iterable<Bus> buses(EEArchitecture arch) {
        return (arch != null && arch.getBusRepository() != null)
                ? arch.getBusRepository().getBuses() : Collections.<Bus>emptyList();
    }

    private static Iterable<HwNode> nodes(EEArchitecture arch) {
        return (arch != null && arch.getNodeRepository() != null)
                ? arch.getNodeRepository().getNodes() : Collections.<HwNode>emptyList();
    }

    private static Iterable<Signal> signals(EEArchitecture arch) {
        return (arch != null && arch.getSignalRepository() != null)
                ? arch.getSignalRepository().getSignals() : Collections.<Signal>emptyList();
    }

    private static Iterable<Gateway> gateways(EEArchitecture arch) {
        return (arch != null && arch.getGatewayRepository() != null)
                ? arch.getGatewayRepository().getGateways() : Collections.<Gateway>emptyList();
    }

    private static Iterable<PowerRail> rails(EEArchitecture arch) {
        return (arch != null && arch.getPowerRepository() != null)
                ? arch.getPowerRepository().getRails() : Collections.<PowerRail>emptyList();
    }

    private static Iterable<ServiceInstance> serviceInstances(EEArchitecture arch) {
        return (arch != null && arch.getServiceRepository() != null)
                ? arch.getServiceRepository().getInstances() : Collections.<ServiceInstance>emptyList();
    }
}
