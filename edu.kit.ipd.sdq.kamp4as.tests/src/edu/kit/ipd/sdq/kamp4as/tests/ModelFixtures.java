package edu.kit.ipd.sdq.kamp4as.tests;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentFactory;
import edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.CanBus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.CanFdBus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.DCU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwareFactory;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksFactory;

/**
 * Builds small, focused KAMP4AS models purely programmatically (via the generated EMF factories)
 * for the unit tests of the rules and analyses &mdash; without XMI, so that the tests are
 * independent of the instance files.
 */
public final class ModelFixtures {

    public static final HardwareFactory HW = HardwareFactory.eINSTANCE;
    public static final ModificationmarksFactory MM = ModificationmarksFactory.eINSTANCE;
    public static final DeploymentFactory DEP = DeploymentFactory.eINSTANCE;

    private ModelFixtures() {
    }

    public static EEArchitecture architecture() {
        final EEArchitecture arch = HW.createEEArchitecture();
        arch.setId("arch");
        arch.setEntityName("Test");
        arch.setNodeRepository(HW.createNodeRepository());
        arch.setBusRepository(HW.createBusRepository());
        arch.setGatewayRepository(HW.createGatewayRepository());
        arch.setSignalRepository(HW.createSignalRepository());
        arch.setHarnessRepository(HW.createHarnessRepository());
        arch.setPowerRepository(HW.createPowerRepository());
        arch.setServiceRepository(HW.createServiceRepository());
        return arch;
    }

    public static ECU ecu(EEArchitecture arch, String name, AsilLevel asil, double watts) {
        final ECU ecu = HW.createECU();
        init(ecu, name);
        ecu.setAsil(asil);
        ecu.setPowerConsumptionWatts(watts);
        arch.getNodeRepository().getNodes().add(ecu);
        return ecu;
    }

    public static DCU dcu(EEArchitecture arch, String name, AsilLevel asil) {
        final DCU dcu = HW.createDCU();
        init(dcu, name);
        dcu.setAsil(asil);
        arch.getNodeRepository().getNodes().add(dcu);
        return dcu;
    }

    public static CanBus can(EEArchitecture arch, String name, double baud) {
        final CanBus bus = HW.createCanBus();
        init(bus, name);
        bus.setBaudrate(baud);
        arch.getBusRepository().getBuses().add(bus);
        return bus;
    }

    public static CanFdBus canFd(EEArchitecture arch, String name, double baud) {
        final CanFdBus bus = HW.createCanFdBus();
        init(bus, name);
        bus.setBaudrate(baud);
        arch.getBusRepository().getBuses().add(bus);
        return bus;
    }

    public static Bus ethernet(EEArchitecture arch, String name, double baud) {
        final Bus bus = HW.createAutomotiveEthernetBus();
        init(bus, name);
        bus.setBaudrate(baud);
        arch.getBusRepository().getBuses().add(bus);
        return bus;
    }

    public static Gateway gateway(EEArchitecture arch, String name, double forwardingMs, Bus... buses) {
        final Gateway gw = HW.createGateway();
        init(gw, name);
        gw.setForwardingLatencyMs(forwardingMs);
        for (final Bus bus : buses) {
            gw.getConnectedBuses().add(bus);
        }
        arch.getGatewayRepository().getGateways().add(gw);
        return gw;
    }

    public static Port port(HwNode node, Bus bus, String id) {
        final Port port = HW.createPort();
        init(port, id);
        port.setNode(node);
        port.setBus(bus);
        node.getPorts().add(port);
        if (!bus.getAttachedNodes().contains(node)) {
            bus.getAttachedNodes().add(node);
        }
        return port;
    }

    public static Signal signal(EEArchitecture arch, String name, int payloadBytes, double cycleMs, Bus carriedBy) {
        final Signal signal = HW.createSignal();
        init(signal, name);
        signal.setPayloadBytes(payloadBytes);
        signal.setCycleTimeMs(cycleMs);
        signal.setCarriedBy(carriedBy);
        arch.getSignalRepository().getSignals().add(signal);
        return signal;
    }

    public static SignalPath path(EEArchitecture arch, Gateway gateway, Bus... hops) {
        final SignalPath p = HW.createSignalPath();
        init(p, "Path_" + System.identityHashCode(p));
        for (final Bus hop : hops) {
            p.getHops().add(hop);
        }
        if (gateway != null) {
            p.getGateways().add(gateway);
            gateway.getRoutedPaths().add(p);
        }
        return p;
    }

    public static PowerRail rail(EEArchitecture arch, String name, double maxWatts, double fuseAmps, HwNode... nodes) {
        final PowerRail rail = HW.createPowerRail();
        init(rail, name);
        rail.setMaxPowerWatts(maxWatts);
        rail.setFuseRatingAmps(fuseAmps);
        for (final HwNode node : nodes) {
            rail.getSuppliedNodes().add(node);
        }
        arch.getPowerRepository().getRails().add(rail);
        return rail;
    }

    public static ServiceInterface service(EEArchitecture arch, String name, int serviceId) {
        final ServiceInterface svc = HW.createServiceInterface();
        init(svc, name);
        svc.setServiceId(serviceId);
        arch.getServiceRepository().getServices().add(svc);
        return svc;
    }

    public static ServiceInstance instance(EEArchitecture arch, String name, ServiceInterface svc,
            HwNode provider, Bus boundTo, HwNode... consumers) {
        final ServiceInstance inst = HW.createServiceInstance();
        init(inst, name);
        inst.setService(svc);
        inst.setProvider(provider);
        inst.setBoundTo(boundTo);
        for (final HwNode consumer : consumers) {
            inst.getConsumers().add(consumer);
        }
        arch.getServiceRepository().getInstances().add(inst);
        return inst;
    }

    public static ASModificationRepository marks() {
        final ASModificationRepository repo = MM.createASModificationRepository();
        repo.setSeedModifications(MM.createASSeedModifications());
        return repo;
    }

    public static ASDeployment deployment() {
        return DEP.createASDeployment();
    }

    public static AllocationEntry allocation(ASDeployment deployment, String id, HwNode host) {
        final AllocationEntry entry = DEP.createAllocationEntry();
        entry.setId(id);
        entry.setEntityName(id);
        entry.setHost(host);
        deployment.getAllocations().add(entry);
        return entry;
    }

    public static ASArchitectureVersion version(EEArchitecture hardware, ASDeployment deployment,
            ASModificationRepository marks) {
        return new ASArchitectureVersion("test", null, null, null, hardware, deployment, marks, null);
    }

    public static void cal(Signal signal, CalLevel level, boolean authentic, boolean confidential) {
        signal.setCal(level);
        signal.setAuthentic(authentic);
        signal.setConfidential(confidential);
    }

    private static void init(edu.kit.ipd.sdq.kamp4as.model.hardware.NamedElement element, String name) {
        element.setId(name);
        element.setEntityName(name);
    }
}
