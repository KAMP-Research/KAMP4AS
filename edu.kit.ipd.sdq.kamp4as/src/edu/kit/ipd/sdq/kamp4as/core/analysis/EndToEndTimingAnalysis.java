package edu.kit.ipd.sdq.kamp4as.core.analysis;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.core.util.Topology;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType;

/**
 * <b>End-to-end timing analysis:</b> lifts the bus load view ({@link BusLoadAnalysis}, per bus) to
 * entire <em>latency chains</em> across multiple hops and gateways. For every signal with a
 * required deadline ({@code maxLatencyMs &gt; 0}) the end-to-end latency is computed along the
 * explicit {@link SignalPath} (transmission time per hop + store-and-forward delay per gateway,
 * see {@link Topology#endToEndLatencyMs(Signal)}) and checked against the deadline.
 *
 * <p>On violation:</p>
 * <ul>
 *   <li>{@code deadlineViolated} on the signal mark,</li>
 *   <li>{@code needsTimingReview} on all involved buses (residual bus simulation/scheduling),</li>
 *   <li>{@link ConstraintViolationType#TIMING_VIOLATION} on the allocation of the sender host
 *       (first wins; runs after safety/security, before the deployment validation).</li>
 * </ul>
 *
 * <p>Idempotent; created marks are followed up by the rules in the next outer pass.</p>
 *
 * @kamp4as.propagation EndToEndTimingAnalysis
 * Lifts the bus load view to entire latency chains across multiple hops and gateways. For every
 * signal with a required deadline (maxLatencyMs) the end-to-end latency is computed along the
 * signal path (transmission time per hop + store-and-forward per gateway) and checked against the
 * deadline. On violation: deadlineViolated on the signal, needsTimingReview on all involved buses
 * and TIMING_VIOLATION on the allocation of the sender host.
 */
public class EndToEndTimingAnalysis {

    public void evaluate(ASArchitectureVersion version) {
        final EEArchitecture arch = version.getHardware();
        if (arch == null || arch.getSignalRepository() == null
                || version.getHardwareModificationRepository() == null) {
            return;
        }
        final ASDeployment deployment = version.getDeployment();
        for (final Signal signal : arch.getSignalRepository().getSignals()) {
            if (signal.getMaxLatencyMs() <= 0) {
                continue;
            }
            final double latency = Topology.endToEndLatencyMs(signal);
            if (latency <= signal.getMaxLatencyMs()) {
                continue;
            }
            Marks.signal(version, signal).setDeadlineViolated(true);
            for (final Bus bus : involvedBuses(signal)) {
                Marks.bus(version, bus).setNeedsTimingReview(true);
            }
            flagSenderAllocation(version, deployment, signal);
        }
    }

    /** All buses used by the signal: explicit hops, or the carrying bus as a fallback. */
    private Iterable<Bus> involvedBuses(Signal signal) {
        final SignalPath path = signal.getPath();
        if (path != null && !path.getHops().isEmpty()) {
            return path.getHops();
        }
        return signal.getCarriedBy() != null
                ? java.util.Collections.singletonList(signal.getCarriedBy())
                : java.util.Collections.<Bus>emptyList();
    }

    private void flagSenderAllocation(ASArchitectureVersion version, ASDeployment deployment, Signal signal) {
        if (deployment == null) {
            return;
        }
        final HwNode sender = portNode(signal.getSenderPort());
        if (sender == null) {
            return;
        }
        for (final AllocationEntry allocation : deployment.getAllocations()) {
            if (allocation.getHost() == sender) {
                final ASModifyAllocation mark = Marks.allocation(version, allocation);
                final ConstraintViolationType current = mark.getViolationType();
                if (current == null || current == ConstraintViolationType.NONE) {
                    mark.setViolationType(ConstraintViolationType.TIMING_VIOLATION);
                }
            }
        }
    }

    private HwNode portNode(Port port) {
        return port == null ? null : port.getNode();
    }
}
