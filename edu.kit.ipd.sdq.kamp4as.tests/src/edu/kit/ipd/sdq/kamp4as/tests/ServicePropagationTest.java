package edu.kit.ipd.sdq.kamp4as.tests;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.rules.ServicePropagation;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService;

/** Tests the service-oriented propagation (AUTOSAR Adaptive). */
public class ServicePropagationTest {

    @Test
    public void interfaceChangeRedeploysProviderAndConsumers() {
        final EEArchitecture arch = ModelFixtures.architecture();
        final Bus eth = ModelFixtures.ethernet(arch, "ETH", 1000000000.0);
        final ECU provider = ModelFixtures.ecu(arch, "Provider", AsilLevel.QM, 5);
        final ECU consumer = ModelFixtures.ecu(arch, "Consumer", AsilLevel.QM, 5);
        final ServiceInterface svc = ModelFixtures.service(arch, "PerceptionSvc", 4711);
        ModelFixtures.instance(arch, "PerceptionInst", svc, provider, eth, consumer);

        final ASModificationRepository marks = ModelFixtures.marks();
        final ASModifyService seed = ModelFixtures.MM.createASModifyService();
        seed.setAffectedElement(svc);
        seed.setInterfaceChange(true);
        marks.getSeedModifications().getServiceModifications().add(seed);

        final ASArchitectureVersion version = ModelFixtures.version(arch, null, marks);
        new ServicePropagation().propagate(version);

        assertTrue("Provider must be redeployed", reflashed(version, provider));
        assertTrue("Consumer must be redeployed", reflashed(version, consumer));
        assertTrue("Bound bus must regenerate the SOME/IP matrix", busMatrix(version, eth));
        assertTrue("Dienstmarke needsRedeployment", seed.isNeedsRedeployment());
        assertTrue("Dienstmarke needsServiceMatrixRegeneration", seed.isNeedsServiceMatrixRegeneration());
    }

    private boolean reflashed(ASArchitectureVersion version, ECU ecu) {
        for (final ASModifyEcu mark : Marks.ecuMarks(version)) {
            if (mark.getAffectedElement() == ecu && mark.isNeedsReflash()) {
                return true;
            }
        }
        return false;
    }

    private boolean busMatrix(ASArchitectureVersion version, Bus bus) {
        for (final ASModifyBus mark : Marks.busMarks(version)) {
            if (mark.getAffectedElement() == bus && mark.isNeedsMatrixRegeneration()) {
                return true;
            }
        }
        return false;
    }
}
