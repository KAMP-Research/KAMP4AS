package edu.kit.ipd.sdq.kamp4as.core.analysis;

import java.util.HashMap;
import java.util.Map;

import org.eclipse.emf.ecore.EObject;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.core.util.Topology;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType;

/**
 * <b>Refinement 4:</b> "meaningful mapping" as a validation whose violations become actions of
 * their own ({@link ASModifyAllocation} with {@link ConstraintViolationType}).
 *
 * <p>Checked are:</p>
 * <ul>
 *   <li>every SWC assigned to exactly one host ({@code UNALLOCATED} / {@code MULTIPLE_HOSTS}),</li>
 *   <li>communication across node boundaries has a bus path, possibly via a gateway
 *       ({@code NO_BUS_PATH}),</li>
 *   <li>bus load within limits (based on {@link BusLoadAnalysis}: {@code BUS_OVERLOAD}),</li>
 *   <li>ECU resources plausible ({@code INSUFFICIENT_RESOURCES}),</li>
 *   <li>power budget of the host within limits (based on {@link PowerBudgetAnalysis}:
 *       {@code POWER_OVERLOAD}).</li>
 * </ul>
 *
 * <p>For each {@link AllocationEntry} the first violation detected is recorded (an already set one
 * is kept).</p>
 *
 * @kamp4as.propagation DeploymentValidation
 * Refinement 4: checks the "meaningful mapping" of software onto hardware and turns violations
 * into actions of their own (ConstraintViolationType per allocation). Checked are host assignment
 * (UNALLOCATED/MULTIPLE_HOSTS), existence of a bus path across node boundaries (NO_BUS_PATH), bus
 * load (BUS_OVERLOAD, from BusLoadAnalysis), ECU resources (INSUFFICIENT_RESOURCES) and the power
 * budget (POWER_OVERLOAD). Per allocation the first violation detected is recorded (first wins).
 */
public class DeploymentValidation {

    public void validate(ASArchitectureVersion version) {
        final ASDeployment deployment = version.getDeployment();
        if (deployment == null || version.getHardwareModificationRepository() == null) {
            return;
        }
        final EEArchitecture arch = version.getHardware();

        // 1) Host assignment: unallocated / multiple; 4) ECU resources
        final Map<EObject, Integer> hostsPerSwc = new HashMap<>();
        for (final AllocationEntry allocation : deployment.getAllocations()) {
            final EObject swc = allocation.getAssemblyContext();
            if (swc != null) {
                hostsPerSwc.merge(swc, 1, Integer::sum);
            }
        }
        for (final AllocationEntry allocation : deployment.getAllocations()) {
            if (allocation.getHost() == null) {
                flag(version, allocation, ConstraintViolationType.UNALLOCATED);
                continue;
            }
            final EObject swc = allocation.getAssemblyContext();
            if (swc != null && hostsPerSwc.getOrDefault(swc, 0) > 1) {
                flag(version, allocation, ConstraintViolationType.MULTIPLE_HOSTS);
            }
            if (allocation.getHost() instanceof ECU) {
                final ECU ecu = (ECU) allocation.getHost();
                if (ecu.getCpuCapacity() <= 0 || ecu.getMemoryCapacity() <= 0) {
                    flag(version, allocation, ConstraintViolationType.INSUFFICIENT_RESOURCES);
                }
            }
        }

        // 2) Bus path per SignalMapping (sender/receiver node of the mapped signal)
        for (final SignalMapping mapping : deployment.getSignalMappings()) {
            final Signal signal = mapping.getSignal();
            if (signal == null || signal.getSenderPort() == null) {
                continue;
            }
            final HwNode sender = signal.getSenderPort().getNode();
            for (final Port receiverPort : signal.getReceiverPorts()) {
                final HwNode receiver = receiverPort.getNode();
                if (sender != null && receiver != null && sender != receiver
                        && !Topology.busPathExists(sender, receiver, arch)) {
                    flagHost(version, deployment, sender, ConstraintViolationType.NO_BUS_PATH);
                }
            }
        }

        // 3) Bus overload (currentBusLoad from BusLoadAnalysis) onto the affected allocation
        for (final AllocationEntry allocation : deployment.getAllocations()) {
            final HwNode host = allocation.getHost();
            if (host == null) {
                continue;
            }
            for (final Bus bus : Topology.busesOf(host, arch)) {
                if (bus.getBaudrate() > 0 && bus.getCurrentBusLoad() > bus.getMaxBusLoad()) {
                    flag(version, allocation, ConstraintViolationType.BUS_OVERLOAD);
                    break;
                }
            }
        }

        // 5) Power net: the host is attached to an overloaded power path
        for (final AllocationEntry allocation : deployment.getAllocations()) {
            final HwNode host = allocation.getHost();
            if (host == null) {
                continue;
            }
            for (final PowerRail rail : Topology.railsSupplying(host, arch)) {
                if (Topology.railOverloaded(rail)) {
                    flag(version, allocation, ConstraintViolationType.POWER_OVERLOAD);
                    break;
                }
            }
        }
    }

    /** Only set the violation if none (or NONE) is present yet (first wins). */
    private void flag(ASArchitectureVersion version, AllocationEntry allocation, ConstraintViolationType type) {
        final ASModifyAllocation mark = Marks.allocation(version, allocation);
        final ConstraintViolationType current = mark.getViolationType();
        if (current == null || current == ConstraintViolationType.NONE) {
            mark.setViolationType(type);
        }
    }

    /** Record the violation on all AllocationEntries of a host. */
    private void flagHost(ASArchitectureVersion version, ASDeployment deployment, HwNode host,
            ConstraintViolationType type) {
        for (final AllocationEntry allocation : deployment.getAllocations()) {
            if (allocation.getHost() == host) {
                flag(version, allocation, type);
            }
        }
    }
}
