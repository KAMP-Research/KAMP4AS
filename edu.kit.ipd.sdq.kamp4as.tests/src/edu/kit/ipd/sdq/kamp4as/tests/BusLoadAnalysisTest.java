package edu.kit.ipd.sdq.kamp4as.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.analysis.BusLoadAnalysis;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.model.hardware.CanBus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus;

/** Tests the numeric bus load analysis (refinement 2). */
public class BusLoadAnalysisTest {

    @Test
    public void overloadedBusIsFlaggedAndLoadWrittenBack() {
        final EEArchitecture arch = ModelFixtures.architecture();
        final CanBus can = ModelFixtures.can(arch, "CAN", 500000);
        // 8 bytes every 0.1 ms = 640000 bit/s -> load 1.28 > 0.8 (overload).
        ModelFixtures.signal(arch, "S", 8, 0.1, can);
        final ASModificationRepository marks = ModelFixtures.marks();
        final ASArchitectureVersion version = ModelFixtures.version(arch, null, marks);

        new BusLoadAnalysis().evaluate(version);

        assertEquals(1.28, can.getCurrentBusLoad(), 1e-6);
        assertTrue("Bus must be flagged needsTimingReview", timingReview(version, can));
    }

    private boolean timingReview(ASArchitectureVersion version, CanBus can) {
        for (final ASModifyBus mark : Marks.busMarks(version)) {
            if (mark.getAffectedElement() == can && mark.isNeedsTimingReview()) {
                return true;
            }
        }
        return false;
    }
}
