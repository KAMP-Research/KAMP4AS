package edu.kit.ipd.sdq.kamp4as.tests;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.ASChangePropagationAnalysis;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.CanBus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu;

/**
 * Integration test of the overall orchestration: the outer fixpoint loop must terminate and
 * (including the new security/timing/service steps, which run empty here) produce consistent
 * liefern.
 */
public class ASChangePropagationFixpointTest {

    @Test(timeout = 10000)
    public void fixpointTerminatesAndPropagatesProtocolChange() {
        final EEArchitecture arch = ModelFixtures.architecture();
        final CanBus can = ModelFixtures.can(arch, "CAN", 500000);
        final ECU radar = ModelFixtures.ecu(arch, "Radar", AsilLevel.B, 12);
        final ECU control = ModelFixtures.ecu(arch, "Control", AsilLevel.B, 12);
        final Port pr = ModelFixtures.port(radar, can, "pr");
        final Port pc = ModelFixtures.port(control, can, "pc");
        final Signal signal = ModelFixtures.signal(arch, "Sig", 8, 20, can);
        signal.setSenderPort(pr);
        signal.getReceiverPorts().add(pc);

        final ASModificationRepository marks = ModelFixtures.marks();
        final ASModifyBus seed = ModelFixtures.MM.createASModifyBus();
        seed.setAffectedElement(can);
        seed.setProtocolChange(true);
        marks.getSeedModifications().getBusModifications().add(seed);

        final ASDeployment deployment = ModelFixtures.deployment();
        final ASArchitectureVersion version = ModelFixtures.version(arch, deployment, marks);

        // Must terminate (the timeout guards against a non-converging loop).
        new ASChangePropagationAnalysis().runChangePropagationAnalysis(version);

        assertTrue("Protocol change must reach the radar node", reflashed(version, radar));
        assertTrue("Protocol change must reach the control node", reflashed(version, control));
        assertTrue("Bus load must have been computed (>= 0)", can.getCurrentBusLoad() >= 0.0);
    }

    private boolean reflashed(ASArchitectureVersion version, ECU ecu) {
        for (final ASModifyEcu mark : Marks.ecuMarks(version)) {
            if (mark.getAffectedElement() == ecu && mark.isNeedsReflash()) {
                return true;
            }
        }
        return false;
    }
}
