package edu.kit.ipd.sdq.kamp4as.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.analysis.SecurityValidation;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.CanBus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType;

/** Tests the cybersecurity analysis (ISO/SAE 21434): downgrade + re-assessment. */
public class SecurityValidationTest {

    @Test
    public void unprotectedCalSignalIsDowngradeAndChangeTriggersReassessment() {
        final EEArchitecture arch = ModelFixtures.architecture();
        final CanBus can = ModelFixtures.can(arch, "CAN", 500000);
        final ECU sender = ModelFixtures.ecu(arch, "Sender", AsilLevel.QM, 5);
        final Port ps = ModelFixtures.port(sender, can, "ps");
        final Signal signal = ModelFixtures.signal(arch, "S", 8, 20, can);
        signal.setSenderPort(ps);
        // CAL2, aber ohne SecOC-Authentisierung -> Schutz unzureichend.
        ModelFixtures.cal(signal, CalLevel.CAL2, false, false);

        final ASDeployment deployment = ModelFixtures.deployment();
        final AllocationEntry allocation = ModelFixtures.allocation(deployment, "aSender", sender);

        final ASModificationRepository marks = ModelFixtures.marks();
        final ASModifySignal signalSeed = ModelFixtures.MM.createASModifySignal();
        signalSeed.setAffectedElement(signal);
        signalSeed.setSemanticChange(true);
        marks.getSeedModifications().getSignalModifications().add(signalSeed);

        final ASArchitectureVersion version = ModelFixtures.version(arch, deployment, marks);
        new SecurityValidation().validate(version);

        assertEquals("CAL2-Signal ohne SecOC -> SECURITY_DOWNGRADE",
                ConstraintViolationType.SECURITY_DOWNGRADE, Marks.allocation(version, allocation).getViolationType());
        assertTrue("Aenderung an CAL-Signal -> Security-Re-Assessment",
                signalSeed.isNeedsSecurityReassessment());
    }
}
