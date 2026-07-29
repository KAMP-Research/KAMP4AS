package edu.kit.ipd.sdq.kamp4as.core.rules;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.core.util.Topology;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Actuator;
import edu.kit.ipd.sdq.kamp4as.model.hardware.DCU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService;

/**
 * <b>Service-oriented propagation (AUTOSAR Adaptive):</b> the counterpart to the signal-oriented
 * {@link HardwarePropagation} for the adaptive world. A service ({@code ServiceInterface}) is the
 * HW&harr;SW pivot: once changed, it is provided by its provider and used by consumers, bound to a
 * bus (usually Automotive Ethernet) via SOME/IP or DDS.
 *
 * <p>Two directions, both idempotent (deduplication via {@link Marks}) and therefore suitable for
 * the fixpoint:</p>
 * <ol>
 *   <li><b>Service &rarr; node/bus:</b> a service change forces redeployment at the provider and at
 *       all consumers (reflash) as well as regeneration of the SOME/IP service description on the
 *       bound bus. On {@code interfaceChange} (incompatible interface), additionally
 *       {@code needsRedeployment}/{@code needsServiceMatrixRegeneration} on the service mark
 *       itself.</li>
 *   <li><b>Node &rarr; service:</b> if a providing node is replaced/reflashed, the services it
 *       offers must be redeployed &mdash; the resulting service mark carries the effect on to the
 *       consumers in the next iteration.</li>
 * </ol>
 */
public class ServicePropagation {

    public void propagate(ASArchitectureVersion version) {
        if (version.getHardwareModificationRepository() == null) {
            return;
        }
        final EEArchitecture arch = version.getHardware();
        serviceChanges(version, arch);
        nodeToServiceChanges(version, arch);
    }

    /**
     * Service change -> provider/consumers (reflash) + bound bus (SOME/IP matrix).
     *
     * @kamp4as.propagation ServicePropagation.serviceChanges
     * In the service-oriented adaptive world the service (ServiceInterface) is the pivot: a service
     * change forces redeployment at the provider and a reflash at all consumers as well as
     * regeneration of the SOME/IP service description on the bound bus. On an incompatible
     * interface (interfaceChange) the service mark is additionally flagged for redeployment and
     * service matrix regeneration.
     */
    private void serviceChanges(ASArchitectureVersion version, EEArchitecture arch) {
        for (final ASModifyService mark : Marks.serviceMarks(version)) {
            final ServiceInterface service = mark.getAffectedElement();
            if (service == null) {
                continue;
            }
            if (mark.isInterfaceChange()) {
                mark.setNeedsRedeployment(true);
                mark.setNeedsServiceMatrixRegeneration(true);
            }
            for (final ServiceInstance instance : Topology.instancesOfService(service, arch)) {
                reflash(version, instance.getProvider());
                for (final HwNode consumer : instance.getConsumers()) {
                    reflash(version, consumer);
                }
                if (instance.getBoundTo() != null) {
                    Marks.bus(version, instance.getBoundTo()).setNeedsMatrixRegeneration(true);
                }
            }
        }
    }

    /**
     * Replaced/reflashed provider node -> redeploy the services it offers.
     *
     * @kamp4as.propagation ServicePropagation.nodeToServiceChanges
     * Reverse direction: if a providing node is replaced or reflashed, the services it offers must
     * be redeployed (needsRedeployment). The resulting service mark carries the effect on to the
     * consumers in the next fixpoint iteration - this is how HW and SOA propagation are coupled.
     */
    private void nodeToServiceChanges(ASArchitectureVersion version, EEArchitecture arch) {
        for (final ASModifyEcu mark : Marks.ecuMarks(version)) {
            if (mark.getAffectedElement() != null && (mark.isReplaced() || mark.isNeedsReflash())) {
                markProvidedServices(version, arch, mark.getAffectedElement());
            }
        }
        for (final ASModifyDcu mark : Marks.dcuMarks(version)) {
            if (mark.getAffectedElement() != null && mark.isNeedsReflash()) {
                markProvidedServices(version, arch, mark.getAffectedElement());
            }
        }
    }

    private void markProvidedServices(ASArchitectureVersion version, EEArchitecture arch, HwNode node) {
        for (final ServiceInstance instance : Topology.instancesProvidedBy(node, arch)) {
            if (instance.getService() != null) {
                Marks.service(version, instance.getService()).setNeedsRedeployment(true);
            }
        }
    }

    private void reflash(ASArchitectureVersion version, HwNode node) {
        if (node instanceof ECU) {
            Marks.ecu(version, (ECU) node).setNeedsReflash(true);
        } else if (node instanceof DCU) {
            Marks.dcu(version, (DCU) node).setNeedsReflash(true);
        } else if (node instanceof Sensor) {
            Marks.sensor(version, (Sensor) node);
        } else if (node instanceof Actuator) {
            Marks.actuator(version, (Actuator) node);
        }
    }
}
