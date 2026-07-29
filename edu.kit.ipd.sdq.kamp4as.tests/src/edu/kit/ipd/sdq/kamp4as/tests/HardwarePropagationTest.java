package edu.kit.ipd.sdq.kamp4as.tests;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.rules.HardwarePropagation;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.CanBus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal;

/** Tests the HW-internal propagation using a bus protocol change as an example. */
public class HardwarePropagationTest {

    @Test
    public void protocolChangeReflashesAttachedNodesAndRegeneratesSignals() {
        final EEArchitecture arch = ModelFixtures.architecture();
        final CanBus can = ModelFixtures.can(arch, "CAN", 500000);
        final ECU a = ModelFixtures.ecu(arch, "A", AsilLevel.QM, 5);
        final ECU b = ModelFixtures.ecu(arch, "B", AsilLevel.QM, 5);
        final Port pa = ModelFixtures.port(a, can, "pa");
        final Port pb = ModelFixtures.port(b, can, "pb");
        final Signal signal = ModelFixtures.signal(arch, "S", 8, 20, can);
        signal.setSenderPort(pa);
        signal.getReceiverPorts().add(pb);

        final ASModificationRepository marks = ModelFixtures.marks();
        final ASModifyBus seed = ModelFixtures.MM.createASModifyBus();
        seed.setAffectedElement(can);
        seed.setProtocolChange(true);
        marks.getSeedModifications().getBusModifications().add(seed);

        final ASArchitectureVersion version = ModelFixtures.version(arch, null, marks);
        new HardwarePropagation().propagate(version);

        assertTrue("ECU A must be reflashed", reflashed(version, a));
        assertTrue("ECU B must be reflashed", reflashed(version, b));
        assertTrue("Signal matrix must be regenerated", signalRegenerated(version, signal));
    }

    private boolean reflashed(ASArchitectureVersion version, ECU ecu) {
        for (final ASModifyEcu mark : Marks.ecuMarks(version)) {
            if (mark.getAffectedElement() == ecu && mark.isNeedsReflash()) {
                return true;
            }
        }
        return false;
    }

    private boolean signalRegenerated(ASArchitectureVersion version, Signal signal) {
        for (final ASModifySignal mark : Marks.signalMarks(version)) {
            if (mark.getAffectedElement() == signal && mark.isNeedsMatrixRegeneration()) {
                return true;
            }
        }
        return false;
    }
}
