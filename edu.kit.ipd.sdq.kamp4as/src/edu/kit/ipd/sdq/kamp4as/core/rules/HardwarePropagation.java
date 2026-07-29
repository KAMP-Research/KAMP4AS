package edu.kit.ipd.sdq.kamp4as.core.rules;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.core.util.Topology;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Actuator;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.DCU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessSegment;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyGateway;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyHarness;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySensor;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal;

/**
 * HW-internal propagation in a fixed order (analogous to KAMP4APS
 * Structure &rarr; Module &rarr; Component &rarr; Interface), here:
 * ECU/DCU &rarr; Bus &rarr; Gateway &rarr; Signal &rarr; Harness.
 *
 * <p>All rules are idempotent via {@link Marks} (deduplication per {@code affectedElement}); the
 * fixpoint loop in {@code ASChangePropagationAnalysis} calls {@link #propagate} again until
 * saturation. Each call processes a snapshot of the current marks; newly created marks are
 * followed up in the next iteration.</p>
 *
 * <p>Refinement 3: the gateway effect is computed via the explicit {@link SignalPath}/{@code hops}
 * (multi-hop routing), not only via direct bus adjacency.</p>
 */
public class HardwarePropagation {

    public void propagate(ASArchitectureVersion version) {
        if (version.getHardwareModificationRepository() == null) {
            return;
        }
        final EEArchitecture arch = version.getHardware();
        nodeChanges(version, arch);
        sensorChanges(version, arch);
        actuatorChanges(version, arch);
        busChanges(version, arch);
        gatewayChanges(version, arch);
        signalChanges(version, arch);
        harnessChanges(version, arch);
        powerRailChanges(version, arch);
    }

    /**
     * ECU/DCU change -> connected buses, managed ECUs (for a DCU), signals, managing DCU.
     *
     * @kamp4as.propagation HardwarePropagation.nodeChanges
     * Changes to an ECU or DCU radiate along their physical and logical couplings: all attached
     * buses must be re-evaluated for timing/residual bus simulation, the signals sent by the node
     * require a new bus configuration (matrix), and a managing DCU must be reflashed. If the node
     * is replaced, a possibly changed power demand (power path review) and a matrix regeneration
     * are added; for DCU changes the managed ECUs are reflashed as well.
     */
    private void nodeChanges(ASArchitectureVersion version, EEArchitecture arch) {
        for (final ASModifyEcu mark : Marks.ecuMarks(version)) {
            final ECU ecu = mark.getAffectedElement();
            if (ecu == null) {
                continue;
            }
            for (final Bus bus : Topology.busesOf(ecu, arch)) {
                final ASModifyBus busMark = Marks.bus(version, bus);
                busMark.setNeedsTimingReview(true);
                if (mark.isReplaced()) {
                    busMark.setNeedsMatrixRegeneration(true);
                }
            }
            for (final Signal signal : Topology.signalsAtNode(ecu, arch)) {
                Marks.signal(version, signal).setNeedsMatrixRegeneration(true);
            }
            final DCU managing = managingDcu(ecu, arch);
            if (managing != null) {
                Marks.dcu(version, managing).setNeedsReflash(true);
            }
            if (mark.isReplaced()) {
                // A replacement ECU may have a different power demand -> review the power path.
                for (final PowerRail rail : Topology.railsSupplying(ecu, arch)) {
                    Marks.powerRail(version, rail).setNeedsFuseReview(true);
                }
            }
        }
        for (final ASModifyDcu mark : Marks.dcuMarks(version)) {
            final DCU dcu = mark.getAffectedElement();
            if (dcu == null) {
                continue;
            }
            for (final ECU managed : dcu.getManagedEcus()) {
                Marks.ecu(version, managed).setNeedsReflash(true);
            }
            for (final Bus bus : Topology.busesOf(dcu, arch)) {
                Marks.bus(version, bus).setNeedsTimingReview(true);
            }
        }
    }

    /**
     * Sensor change -> recalibration, attached buses (data rate!), sent signals, receiving nodes
     * (perception SW must be re-tuned) and the power path.
     *
     * @kamp4as.propagation HardwarePropagation.sensorChanges
     * A changed sensor affects not only its bus attachment (timing) but also the data-processing
     * software of the receiving nodes: raw data streams (dataRateBitsPerSecond) are deliberately
     * not modelled as signals, yet e.g. the perception software on the DCU must be re-tuned
     * (reflashed) for a new sensor model. On replacement, recalibration, a power path review and a
     * timing change of the affected signals are added.
     */
    private void sensorChanges(ASArchitectureVersion version, EEArchitecture arch) {
        for (final ASModifySensor mark : Marks.sensorMarks(version)) {
            final Sensor sensor = mark.getAffectedElement();
            if (sensor == null) {
                continue;
            }
            if (mark.isReplaced()) {
                mark.setRecalibrationRequired(true);
                for (final PowerRail rail : Topology.railsSupplying(sensor, arch)) {
                    Marks.powerRail(version, rail).setNeedsFuseReview(true);
                }
            }
            for (final Bus bus : Topology.busesOf(sensor, arch)) {
                final ASModifyBus busMark = Marks.bus(version, bus);
                busMark.setNeedsTimingReview(true);
                if (mark.isReplaced()) {
                    busMark.setNeedsMatrixRegeneration(true);
                    // Consumers of the sensor DATA STREAM: raw data (dataRateBitsPerSecond)
                    // is deliberately NOT modelled as signals - the processing SW of the nodes
                    // on the sensor link still has to be adapted to the new sensor model
                    // (e.g. perception on the DCU).
                    for (final HwNode neighbor : Topology.nodesOnBus(bus, arch)) {
                        if (neighbor != sensor) {
                            reflash(version, neighbor);
                        }
                    }
                }
            }
            for (final Signal signal : Topology.signalsAtNode(sensor, arch)) {
                final ASModifySignal signalMark = Marks.signal(version, signal);
                signalMark.setNeedsMatrixRegeneration(true);
                if (mark.isReplaced()) {
                    signalMark.setTimingChange(true);
                }
                for (final Port receiver : signal.getReceiverPorts()) {
                    if (receiver.getNode() != null && receiver.getNode() != sensor) {
                        reflash(version, receiver.getNode());
                    }
                }
            }
        }
    }

    /**
     * Actuator change -> recalibration, buses/signals at the actuator, power path.
     *
     * @kamp4as.propagation HardwarePropagation.actuatorChanges
     * Actuators are typically power-hungry and safety-relevant; changing them affects the attached
     * buses (timing) and the carried signals (matrix). A replacement additionally forces
     * recalibration and - because of the higher/different current - a fuse and wiring review of
     * the power path (harness).
     */
    private void actuatorChanges(ASArchitectureVersion version, EEArchitecture arch) {
        for (final ASModifyActuator mark : Marks.actuatorMarks(version)) {
            final Actuator actuator = mark.getAffectedElement();
            if (actuator == null) {
                continue;
            }
            if (mark.isReplaced()) {
                mark.setRecalibrationRequired(true);
                for (final PowerRail rail : Topology.railsSupplying(actuator, arch)) {
                    final ASModifyPowerRail railMark = Marks.powerRail(version, rail);
                    railMark.setNeedsFuseReview(true);
                    railMark.setNeedsWiringReview(true);
                }
            }
            for (final Bus bus : Topology.busesOf(actuator, arch)) {
                Marks.bus(version, bus).setNeedsTimingReview(true);
            }
            for (final Signal signal : Topology.signalsAtNode(actuator, arch)) {
                Marks.signal(version, signal).setNeedsMatrixRegeneration(true);
            }
        }
    }

    /**
     * Bus change -> carried signals, attached gateways; on a protocol change also the nodes.
     *
     * @kamp4as.propagation HardwarePropagation.busChanges
     * A bus change propagates to all carried signals (matrix regeneration) and the attached
     * gateways (routing). A protocol change (e.g. CAN-&gt;CAN FD) is particularly invasive: it
     * re-marks the bus for timing and matrix and forces a reflash of all nodes attached to the
     * bus, because their transceiver/firmware is affected.
     */
    private void busChanges(ASArchitectureVersion version, EEArchitecture arch) {
        for (final ASModifyBus mark : Marks.busMarks(version)) {
            final Bus bus = mark.getAffectedElement();
            if (bus == null) {
                continue;
            }
            for (final Signal signal : Topology.signalsOnBus(bus, arch)) {
                Marks.signal(version, signal).setNeedsMatrixRegeneration(true);
            }
            for (final Gateway gateway : Topology.gatewaysOnBus(bus, arch)) {
                Marks.gateway(version, gateway).setNeedsRoutingUpdate(true);
            }
            if (mark.isProtocolChange()) {
                mark.setNeedsMatrixRegeneration(true);
                mark.setNeedsTimingReview(true);
                for (final HwNode node : Topology.nodesOnBus(bus, arch)) {
                    reflash(version, node);
                }
            }
        }
    }

    /**
     * Gateway change -> routed SignalPaths (refinement 3) + attached buses.
     *
     * @kamp4as.propagation HardwarePropagation.gatewayChanges
     * Gateways are evaluated via explicit signal paths (refinement 3, multi-hop routing) instead of
     * direct adjacency only. A gateway change marks all signals running over its routed paths
     * (matrix) and their hop buses (timing) as well as the directly attached buses.
     */
    private void gatewayChanges(ASArchitectureVersion version, EEArchitecture arch) {
        for (final ASModifyGateway mark : Marks.gatewayMarks(version)) {
            final Gateway gateway = mark.getAffectedElement();
            if (gateway == null) {
                continue;
            }
            for (final SignalPath path : gateway.getRoutedPaths()) {
                for (final Signal signal : Topology.signalsUsingPath(path, arch)) {
                    Marks.signal(version, signal).setNeedsMatrixRegeneration(true);
                }
                for (final Bus hop : path.getHops()) {
                    Marks.bus(version, hop).setNeedsTimingReview(true);
                }
            }
            for (final Bus bus : gateway.getConnectedBuses()) {
                Marks.bus(version, bus).setNeedsTimingReview(true);
            }
        }
    }

    /**
     * Signal change -> carrying bus + explicit path (buses/gateways).
     *
     * @kamp4as.propagation HardwarePropagation.signalChanges
     * A signal change affects the carrying bus (matrix regeneration) and - along the explicitly
     * modelled path - all hop buses (matrix) and involved gateways (routing). This keeps
     * multi-stage, routed communication chains consistent as well.
     */
    private void signalChanges(ASArchitectureVersion version, EEArchitecture arch) {
        for (final ASModifySignal mark : Marks.signalMarks(version)) {
            final Signal signal = mark.getAffectedElement();
            if (signal == null) {
                continue;
            }
            if (signal.getCarriedBy() != null) {
                Marks.bus(version, signal.getCarriedBy()).setNeedsMatrixRegeneration(true);
            }
            final SignalPath path = signal.getPath();
            if (path != null) {
                for (final Bus hop : path.getHops()) {
                    Marks.bus(version, hop).setNeedsMatrixRegeneration(true);
                }
                for (final Gateway gateway : path.getGateways()) {
                    Marks.gateway(version, gateway).setNeedsRoutingUpdate(true);
                }
            }
        }
    }

    /**
     * Harness change -> buses of the connected ports (timing/residual bus).
     *
     * @kamp4as.propagation HardwarePropagation.harnessChanges
     * A changed harness segment affects the buses of all ports it connects: their timing/residual
     * bus must be re-evaluated, because a physical wiring change can influence signal propagation
     * delays and termination.
     */
    private void harnessChanges(ASArchitectureVersion version, EEArchitecture arch) {
        for (final ASModifyHarness mark : Marks.harnessMarks(version)) {
            if (mark.getAffectedElement() == null) {
                continue;
            }
            for (final Port port : mark.getAffectedElement().getConnects()) {
                if (port.getBus() != null) {
                    Marks.bus(version, port.getBus()).setNeedsTimingReview(true);
                }
            }
        }
    }

    /**
     * Power path change -> review all supplied nodes (mark) and flag the harness segments of their
     * ports (wire gauge/connector).
     *
     * @kamp4as.propagation HardwarePropagation.powerRailChanges
     * If a power path changes (needsWiringReview), all supplied nodes are marked for review and the
     * harness segments of their ports are set to rewiring - wire gauge and connectors must match
     * the changed current demand. This rule closes the loop between power net analysis and harness.
     */
    private void powerRailChanges(ASArchitectureVersion version, EEArchitecture arch) {
        for (final ASModifyPowerRail mark : Marks.powerRailMarks(version)) {
            final PowerRail rail = mark.getAffectedElement();
            if (rail == null || !mark.isNeedsWiringReview()) {
                continue;
            }
            for (final HwNode node : rail.getSuppliedNodes()) {
                touch(version, node);
                if (arch != null && arch.getHarnessRepository() != null) {
                    for (final HarnessSegment segment : arch.getHarnessRepository().getSegments()) {
                        for (final Port port : segment.getConnects()) {
                            if (port.getNode() == node) {
                                Marks.harness(version, segment).setNeedsRewiring(true);
                            }
                        }
                    }
                }
            }
        }
    }

    private void reflash(ASArchitectureVersion version, HwNode node) {
        if (node instanceof ECU) {
            Marks.ecu(version, (ECU) node).setNeedsReflash(true);
        } else if (node instanceof DCU) {
            Marks.dcu(version, (DCU) node).setNeedsReflash(true);
        } else {
            // Smart sensor/actuator: no reflash flag, but mark it for review
            // (a bus protocol change also affects their transceiver/firmware).
            touch(version, node);
        }
    }

    /** Create a mark for a node (without further flags) &mdash; "needs review". */
    private void touch(ASArchitectureVersion version, HwNode node) {
        if (node instanceof ECU) {
            Marks.ecu(version, (ECU) node);
        } else if (node instanceof DCU) {
            Marks.dcu(version, (DCU) node);
        } else if (node instanceof Sensor) {
            Marks.sensor(version, (Sensor) node);
        } else if (node instanceof Actuator) {
            Marks.actuator(version, (Actuator) node);
        }
    }

    private DCU managingDcu(ECU ecu, EEArchitecture arch) {
        if (arch == null || arch.getNodeRepository() == null) {
            return null;
        }
        for (final HwNode node : arch.getNodeRepository().getNodes()) {
            if (node instanceof DCU && ((DCU) node).getManagedEcus().contains(ecu)) {
                return (DCU) node;
            }
        }
        return null;
    }
}
