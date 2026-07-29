package edu.kit.ipd.sdq.kamp4as.arxmlimport;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.BusData;
import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.EcuData;
import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.ImportedModel;
import edu.kit.ipd.sdq.kamp4as.arxmlimport.ArxmlParser.SignalData;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Actuator;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.BusRepository;
import edu.kit.ipd.sdq.kamp4as.model.hardware.DCU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwareFactory;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor;
import edu.kit.ipd.sdq.kamp4as.model.hardware.NodeRepository;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.hardware.SignalRepository;

/**
 * Converts the neutral {@link ImportedModel} of the {@link ArxmlParser} into an {@code as.ecore}
 * hardware model ({@link EEArchitecture}) and saves it as {@code hardware.xmi} &mdash; in the same
 * format as the hand-maintained example instance models (short names as {@code id}).
 *
 * <p>Creates ECUs, buses (type-correct), one {@link Port} per ECU/bus for the attachment, and
 * signals with payload/cycle time, carrying bus and sender/receiver ports. Gateway, harness, power
 * and service parts stay empty and can be added after the import.</p>
 */
public class ArxmlToHardwareConverter {

    private final HardwareFactory factory = HardwareFactory.eINSTANCE;
    private final Map<String, HwNode> nodesByName = new LinkedHashMap<String, HwNode>();
    private final Map<String, Bus> busesByName = new LinkedHashMap<String, Bus>();
    private final Map<String, Port> portsByKey = new LinkedHashMap<String, Port>();

    private NodeRepository nodeRepository;
    private BusRepository busRepository;
    private SignalRepository signalRepository;

    /** Builds the hardware model from the intermediate model. */
    public EEArchitecture toModel(ImportedModel imported, String modelName) {
        final EEArchitecture arch = factory.createEEArchitecture();
        arch.setId("arch");
        arch.setEntityName(modelName == null || modelName.isEmpty() ? "ImportedVehicle" : modelName);

        nodeRepository = factory.createNodeRepository();
        nodeRepository.setId("nodes");
        nodeRepository.setEntityName("Nodes");
        arch.setNodeRepository(nodeRepository);

        busRepository = factory.createBusRepository();
        busRepository.setId("buses");
        busRepository.setEntityName("Buses");
        arch.setBusRepository(busRepository);

        signalRepository = factory.createSignalRepository();
        signalRepository.setId("sigs");
        signalRepository.setEntityName("Signals");
        arch.setSignalRepository(signalRepository);

        // Mandatory repositories (lowerBound=1), even when empty.
        arch.setGatewayRepository(factory.createGatewayRepository());
        arch.getGatewayRepository().setId("gws");
        arch.getGatewayRepository().setEntityName("Gateways");
        arch.setHarnessRepository(factory.createHarnessRepository());
        arch.getHarnessRepository().setId("hns");
        arch.getHarnessRepository().setEntityName("Harness");

        for (final BusData busData : imported.buses) {
            createBus(busData);
        }
        for (final EcuData ecuData : imported.ecus) {
            createNode(ecuData);
        }
        for (final SignalData signalData : imported.signals) {
            createSignal(signalData);
        }
        return arch;
    }

    private void createBus(BusData busData) {
        final Bus bus = instantiateBus(busData.type);
        bus.setId(busData.name);
        bus.setEntityName(busData.name);
        bus.setBaudrate(busData.baudrate);
        busRepository.getBuses().add(bus);
        busesByName.put(busData.name, bus);
    }

    private Bus instantiateBus(String type) {
        if ("CANFD".equals(type)) {
            return factory.createCanFdBus();
        }
        if ("FLEXRAY".equals(type)) {
            return factory.createFlexRayBus();
        }
        if ("LIN".equals(type)) {
            return factory.createLinBus();
        }
        if ("ETHERNET".equals(type)) {
            return factory.createAutomotiveEthernetBus();
        }
        return factory.createCanBus();
    }

    private void createNode(EcuData ecuData) {
        final HwNode node = instantiateNode(ecuData.nodeType);
        node.setId(ecuData.name);
        node.setEntityName(ecuData.name);
        applyDefaults(node);
        nodeRepository.getNodes().add(node);
        nodesByName.put(ecuData.name, node);
        for (final String busName : ecuData.attachedBuses) {
            final Bus bus = busesByName.get(busName);
            if (bus != null) {
                bus.getAttachedNodes().add(node);
                ensurePort(ecuData.name, busName);
            }
        }
    }

    private HwNode instantiateNode(String nodeType) {
        if ("DCU".equals(nodeType)) {
            return factory.createDCU();
        }
        if ("SENSOR".equals(nodeType)) {
            return factory.createSensor();
        }
        if ("ACTUATOR".equals(nodeType)) {
            return factory.createActuator();
        }
        return factory.createECU();
    }

    /**
     * Sets plausible default characteristics (compute/memory capacity, power consumption) if the
     * import does not provide them &mdash; so that DeploymentValidation does not falsely report
     * {@code INSUFFICIENT_RESOURCES} and the imported model is more realistic. Values delivered by
     * the parser (&gt; 0) would take precedence; the current importers do not deliver any yet, so
     * the per-node-type defaults apply throughout.
     */
    private void applyDefaults(HwNode node) {
        // Note: in the metamodel, DCU inherits directly from HwNode (not from ECU) and therefore
        // has NO cpu/memoryCapacity; only ECU has those characteristics. DeploymentValidation
        // checks INSUFFICIENT_RESOURCES for ECU hosts only anyway.
        if (node instanceof ECU) {
            node.setPowerConsumptionWatts(15.0);
            ((ECU) node).setCpuCapacity(100.0);
            ((ECU) node).setMemoryCapacity(256.0);
        } else if (node instanceof DCU) {
            node.setPowerConsumptionWatts(45.0);
        } else if (node instanceof Sensor) {
            node.setPowerConsumptionWatts(4.0);
        } else if (node instanceof Actuator) {
            node.setPowerConsumptionWatts(80.0);
        }
    }

    private void createSignal(SignalData signalData) {
        final Signal signal = factory.createSignal();
        signal.setId(signalData.name);
        signal.setEntityName(signalData.name);
        signal.setPayloadBytes(signalData.payloadBytes);
        signal.setCycleTimeMs(signalData.cycleTimeMs);
        if (signalData.busName != null) {
            signal.setCarriedBy(busesByName.get(signalData.busName));
            if (signalData.senderEcu != null) {
                signal.setSenderPort(ensurePort(signalData.senderEcu, signalData.busName));
            }
            for (final String receiver : signalData.receiverEcus) {
                signal.getReceiverPorts().add(ensurePort(receiver, signalData.busName));
            }
        }
        signalRepository.getSignals().add(signal);
    }

    /** Get-or-create eines Ports (ein Anschluss je ECU/Bus). */
    private Port ensurePort(String ecuName, String busName) {
        final String key = ecuName + "@" + busName;
        Port port = portsByKey.get(key);
        if (port != null) {
            return port;
        }
        final HwNode node = nodesByName.get(ecuName);
        final Bus bus = busesByName.get(busName);
        if (node == null || bus == null) {
            return null;
        }
        port = factory.createPort();
        port.setId("P_" + key.replace('@', '_'));
        port.setEntityName(port.getId());
        port.setNode(node);
        port.setBus(bus);
        node.getPorts().add(port);
        if (!bus.getAttachedNodes().contains(node)) {
            bus.getAttachedNodes().add(node);
        }
        portsByKey.put(key, port);
        return port;
    }

    /** Saves the model as XMI (UTF-8). */
    public void save(EEArchitecture arch, File targetFile) throws Exception {
        final ResourceSet rs = new ResourceSetImpl();
        rs.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
        final Resource resource = rs.createResource(URI.createFileURI(targetFile.getAbsolutePath()));
        resource.getContents().add(arch);
        final Map<Object, Object> options = new LinkedHashMap<Object, Object>();
        options.put(XMLResource.OPTION_ENCODING, "UTF-8");
        resource.save(options);
    }
}
