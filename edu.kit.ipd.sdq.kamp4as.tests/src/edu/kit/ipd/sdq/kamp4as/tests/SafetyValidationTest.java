package edu.kit.ipd.sdq.kamp4as.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.analysis.SafetyValidation;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.CanBus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType;

/** Tests the ASIL consistency (ISO 26262) and the re-assessment obligation. */
public class SafetyValidationTest {

    @Test
    public void asilMismatchAndReassessmentAreDetected() {
        final EEArchitecture arch = ModelFixtures.architecture();
        final CanBus can = ModelFixtures.can(arch, "CAN", 500000);
        final ECU sender = ModelFixtures.ecu(arch, "Sender", AsilLevel.B, 5);
        final ECU receiver = ModelFixtures.ecu(arch, "Receiver", AsilLevel.D, 5);
        final Port ps = ModelFixtures.port(sender, can, "ps");
        ModelFixtures.port(receiver, can, "pr");
        final Signal signal = ModelFixtures.signal(arch, "S", 8, 20, can);
        signal.setAsil(AsilLevel.D);
        signal.setSenderPort(ps);

        final ASDeployment deployment = ModelFixtures.deployment();
        final AllocationEntry allocation = ModelFixtures.allocation(deployment, "aSender", sender);

        final ASModificationRepository marks = ModelFixtures.marks();
        final ASModifyEcu ecuSeed = ModelFixtures.MM.createASModifyEcu();
        ecuSeed.setAffectedElement(receiver);
        ecuSeed.setReplaced(true);
        marks.getSeedModifications().getEcuModifications().add(ecuSeed);

        final ASArchitectureVersion version = ModelFixtures.version(arch, deployment, marks);
        new SafetyValidation().validate(version);

        assertEquals("ASIL-D-Signal ueber ASIL-B-Sender -> ASIL_MISMATCH",
                ConstraintViolationType.ASIL_MISMATCH, Marks.allocation(version, allocation).getViolationType());
        assertTrue("Replacing an ASIL D node -> safety re-assessment",
                reassessed(version, receiver));
    }

    private boolean reassessed(ASArchitectureVersion version, ECU ecu) {
        for (final ASModifyEcu mark : Marks.ecuMarks(version)) {
            if (mark.getAffectedElement() == ecu && mark.isNeedsSafetyReassessment()) {
                return true;
            }
        }
        return false;
    }
}
