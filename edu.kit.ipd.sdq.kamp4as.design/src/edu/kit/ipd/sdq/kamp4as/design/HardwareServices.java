package edu.kit.ipd.sdq.kamp4as.design;

import org.eclipse.emf.ecore.EObject;

import edu.kit.ipd.sdq.kamp4as.model.hardware.DCU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwareFactory;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;

/**
 * AQL service class of the KAMP4AS <b>hardware</b> viewpoint. Encapsulates the creation of those
 * elements whose container repository may be missing after an import
 * ({@code powerRepository}/{@code serviceRepository} have {@code lowerBound=0}) or which are
 * created from an edge (port&rarr;port) &mdash; in those cases a plain {@code CreateInstance}
 * operation is not robust. Registered in the VSM via {@code ownedJavaExtensions}; called from AQL,
 * e.g. {@code aql:container.createPowerRail()} or {@code aql:source.createSignal(target)}.
 */
public class HardwareServices {

    /** Signal from a port&rarr;port edge: sender/receiver/carrying bus pre-filled. */
    public Signal createSignal(Port source, Port target) {
        final EEArchitecture arch = architectureOf(source);
        if (arch == null || arch.getSignalRepository() == null) {
            return null;
        }
        final Signal signal = HardwareFactory.eINSTANCE.createSignal();
        signal.setEntityName("Signal");
        signal.setSenderPort(source);
        if (target != null) {
            signal.getReceiverPorts().add(target);
        }
        if (source != null && source.getBus() != null) {
            signal.setCarriedBy(source.getBus());
        }
        arch.getSignalRepository().getSignals().add(signal);
        return signal;
    }

    /** Create a power path; creates the {@code PowerRepository} on demand. */
    public PowerRail createPowerRail(EEArchitecture arch) {
        if (arch.getPowerRepository() == null) {
            arch.setPowerRepository(HardwareFactory.eINSTANCE.createPowerRepository());
        }
        final PowerRail rail = HardwareFactory.eINSTANCE.createPowerRail();
        rail.setEntityName("Rail");
        arch.getPowerRepository().getRails().add(rail);
        return rail;
    }

    /** Create a service (ServiceInterface); creates the {@code ServiceRepository} on demand. */
    public ServiceInterface createServiceInterface(EEArchitecture arch) {
        ensureServiceRepository(arch);
        final ServiceInterface service = HardwareFactory.eINSTANCE.createServiceInterface();
        service.setEntityName("Service");
        arch.getServiceRepository().getServices().add(service);
        return service;
    }

    /** Create a service instance (service = the first existing one, if any). */
    public ServiceInstance createServiceInstance(EEArchitecture arch) {
        ensureServiceRepository(arch);
        final ServiceInstance instance = HardwareFactory.eINSTANCE.createServiceInstance();
        instance.setEntityName("Instance");
        if (!arch.getServiceRepository().getServices().isEmpty()) {
            instance.setService(arch.getServiceRepository().getServices().get(0));
        }
        arch.getServiceRepository().getInstances().add(instance);
        return instance;
    }

    /** DCU manages an ECU (only effective if the source is a DCU and the target an ECU). */
    public HwNode manage(HwNode dcu, HwNode ecu) {
        if (dcu instanceof DCU && ecu instanceof ECU && !((DCU) dcu).getManagedEcus().contains(ecu)) {
            ((DCU) dcu).getManagedEcus().add((ECU) ecu);
        }
        return dcu;
    }

    // ------------------------------------------------------------ Helpers

    private void ensureServiceRepository(EEArchitecture arch) {
        if (arch.getServiceRepository() == null) {
            arch.setServiceRepository(HardwareFactory.eINSTANCE.createServiceRepository());
        }
    }

    private EEArchitecture architectureOf(EObject object) {
        EObject current = object;
        while (current != null && !(current instanceof EEArchitecture)) {
            current = current.eContainer();
        }
        return (EEArchitecture) current;
    }
}
