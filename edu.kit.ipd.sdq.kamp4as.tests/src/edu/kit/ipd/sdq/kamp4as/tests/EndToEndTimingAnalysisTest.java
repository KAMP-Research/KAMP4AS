package edu.kit.ipd.sdq.kamp4as.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.analysis.EndToEndTimingAnalysis;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.CanBus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType;

/** Tests the end-to-end timing analysis across several hops and one gateway. */
public class EndToEndTimingAnalysisTest {

    @Test
    public void gatewayLatencyPushesSignalOverDeadline() {
        final EEArchitecture arch = ModelFixtures.architecture();
        final CanBus can1 = ModelFixtures.can(arch, "CAN1", 500000);
        final CanBus can2 = ModelFixtures.can(arch, "CAN2", 500000);
        final Gateway gw = ModelFixtures.gateway(arch, "GW", 5.0, can1, can2);
        final ECU sender = ModelFixtures.ecu(arch, "Sender", AsilLevel.QM, 5);
        final ECU receiver = ModelFixtures.ecu(arch, "Receiver", AsilLevel.QM, 5);
        final Port ps = ModelFixtures.port(sender, can1, "ps");
        final Port pr = ModelFixtures.port(receiver, can2, "pr");
        final Signal signal = ModelFixtures.signal(arch, "S", 8, 20, can1);
        signal.setSenderPort(ps);
        signal.getReceiverPorts().add(pr);
        final SignalPath path = ModelFixtures.path(arch, gw, can1, can2);
        signal.setPath(path);
        signal.setMaxLatencyMs(2.0); // Bedarf ~5,26 ms (2x 0,128 ms + 5 ms Gateway) > 2 ms

        final ASDeployment deployment = ModelFixtures.deployment();
        final AllocationEntry allocation = ModelFixtures.allocation(deployment, "aSender", sender);

        final ASModificationRepository marks = ModelFixtures.marks();
        final ASArchitectureVersion version = ModelFixtures.version(arch, deployment, marks);
        new EndToEndTimingAnalysis().evaluate(version);

        assertTrue("Signal must be flagged deadlineViolated", deadlineViolated(version, signal));
        assertTrue("Hop bus CAN1 must be flagged needsTimingReview", timingReview(version, can1));
        assertEquals("Frist verletzt -> TIMING_VIOLATION an der Allocation",
                ConstraintViolationType.TIMING_VIOLATION, Marks.allocation(version, allocation).getViolationType());
    }

    private boolean deadlineViolated(ASArchitectureVersion version, Signal signal) {
        for (final ASModifySignal mark : Marks.signalMarks(version)) {
            if (mark.getAffectedElement() == signal && mark.isDeadlineViolated()) {
                return true;
            }
        }
        return false;
    }

    private boolean timingReview(ASArchitectureVersion version, CanBus can) {
        return Marks.busMarks(version).stream()
                .anyMatch(m -> m.getAffectedElement() == can && m.isNeedsTimingReview());
    }
}
