package edu.kit.ipd.sdq.kamp4as.tests;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

/** Collects all KAMP4AS rule/analysis tests. */
@RunWith(Suite.class)
@Suite.SuiteClasses({
        HardwarePropagationTest.class,
        BusLoadAnalysisTest.class,
        SafetyValidationTest.class,
        SecurityValidationTest.class,
        EndToEndTimingAnalysisTest.class,
        ServicePropagationTest.class,
        ASChangePropagationFixpointTest.class
})
public class AllTests {
}
