package edu.kit.ipd.sdq.kamp4as.core;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.ChangePropagationStep;
import edu.kit.ipd.sdq.kamp.propagation.AbstractChangePropagationAnalysis;
import edu.kit.ipd.sdq.kamp4as.core.analysis.BusLoadAnalysis;
import edu.kit.ipd.sdq.kamp4as.core.analysis.DeploymentValidation;
import edu.kit.ipd.sdq.kamp4as.core.analysis.EndToEndTimingAnalysis;
import edu.kit.ipd.sdq.kamp4as.core.analysis.PowerBudgetAnalysis;
import edu.kit.ipd.sdq.kamp4as.core.analysis.SafetyValidation;
import edu.kit.ipd.sdq.kamp4as.core.analysis.SecurityValidation;
import edu.kit.ipd.sdq.kamp4as.core.rules.HardwarePropagation;
import edu.kit.ipd.sdq.kamp4as.core.rules.HardwareToSoftwareBridge;
import edu.kit.ipd.sdq.kamp4as.core.rules.ServicePropagation;
import edu.kit.ipd.sdq.kamp4as.core.rules.SoftwareToHardwarePropagation;
import edu.kit.ipd.sdq.kamp4is.core.ISChangePropagationAnalysis;
import edu.kit.ipd.sdq.kamp4is.model.modificationmarks.AbstractISModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;

/**
 * Orchestrates change propagation for KAMP4AS up to the fixpoint (implements the KAMP base
 * contract {@link AbstractChangePropagationAnalysis}).
 *
 * <p>Order per iteration: HW-internal &rarr; HW&rarr;SW bridge &rarr; (delegation to the KAMP4IS
 * rules) &rarr; SW&rarr;HW feedback. After the rule fixpoint, the numeric constraints and
 * validations run (bus load, power net, deployment, safety). Since these can create new marks
 * themselves (e.g. overloaded power path &rarr; harness), the rule fixpoint is triggered again in
 * an outer loop until no new marks appear at all.</p>
 *
 * @kamp4as.propagation ASChangePropagationAnalysis
 * Orchestrates the entire propagation up to the fixpoint. First, user-defined software seeds are
 * propagated SW-internally once. Then an outer loop runs: the inner rule fixpoint (HW-internal ->
 * SOA -> HW->SW bridge -> SW->HW) until saturation, followed by the analysis block (bus load,
 * power net, safety, security, E2E timing, deployment) in descending criticality. Since the
 * analyses can create new marks themselves, the outer loop is repeated until no new marks appear.
 */
public class ASChangePropagationAnalysis
        implements AbstractChangePropagationAnalysis<ASArchitectureVersion> {

    private final HardwarePropagation hardwareRules = new HardwarePropagation();
    private final ServicePropagation serviceRules = new ServicePropagation();
    private final HardwareToSoftwareBridge hardwareToSoftware = new HardwareToSoftwareBridge();
    private final SoftwareToHardwarePropagation softwareToHardware = new SoftwareToHardwarePropagation();
    private final BusLoadAnalysis busLoadAnalysis = new BusLoadAnalysis();
    private final PowerBudgetAnalysis powerBudgetAnalysis = new PowerBudgetAnalysis();
    private final DeploymentValidation deploymentValidation = new DeploymentValidation();
    private final SafetyValidation safetyValidation = new SafetyValidation();
    private final SecurityValidation securityValidation = new SecurityValidation();
    private final EndToEndTimingAnalysis endToEndTimingAnalysis = new EndToEndTimingAnalysis();

    @Override
    public void runChangePropagationAnalysis(ASArchitectureVersion version) {
        // 0) Propagate user-defined SOFTWARE seeds (ISSeedModifications in the inherited IS
        //    repository, e.g. from a software.modificationmarks file) SW-internally once.
        //    The fixpoint loop then handles the SW->HW feedback. Note: if the HW->SW bridge
        //    triggers a delegation later on, the IS analysis may run again; duplicate activities
        //    are only deduplicated at work plan level.
        if (hasSoftwareSeeds(version)) {
            new ISChangePropagationAnalysis().runChangePropagationAnalysis(version);
        }

        boolean changed = true;
        while (changed) {
            int beforeOuter = derivedMarkCount(version);

            propagateRulesToFixpoint(version);

            // Numeric / validating constraints (refinement 2 + 4, power, safety, security,
            // E2E timing). All idempotent; newly created marks are followed up by the rules in
            // the next outer pass. Order = criticality: violationType is single-valued
            // (first wins), so the constraint checks run in descending criticality
            // safety -> security -> timing BEFORE the deployment validation
            // (POWER_/BUS_OVERLOAD) - an ASIL_MISMATCH/SECURITY_DOWNGRADE must not be masked by
            // a load violation (those remain visible on the rail/bus itself).
            busLoadAnalysis.evaluate(version);
            powerBudgetAnalysis.evaluate(version);
            safetyValidation.validate(version);
            securityValidation.validate(version);
            endToEndTimingAnalysis.evaluate(version);
            deploymentValidation.validate(version);

            changed = derivedMarkCount(version) > beforeOuter;
        }
    }

    /** Does the inherited IS repository contain user-defined software seeds? */
    private boolean hasSoftwareSeeds(ASArchitectureVersion version) {
        final AbstractISModificationRepository<?> repo = version.getModificationMarkRepository();
        return repo != null && repo.getSeedModifications() != null
                && !repo.getSeedModifications().eContents().isEmpty();
    }

    /** Inner fixpoint of the actual propagation rules. */
    private void propagateRulesToFixpoint(ASArchitectureVersion version) {
        boolean changed = true;
        while (changed) {
            int before = derivedMarkCount(version);

            // 1) HW-internal: ECU/DCU/sensor/actuator -> bus -> gateway -> signal -> harness -> power
            hardwareRules.propagate(version);

            // 1b) Service-oriented propagation (AUTOSAR Adaptive): service <-> provider/consumers/
            //     bound bus. Complements the signal-oriented HW propagation for the adaptive world.
            serviceRules.propagate(version);

            // 2) HW -> SW via the SignalMappings; refinement 1 (transport vs. semantics)
            //    decides whether to delegate to the KAMP4IS software propagation.
            hardwareToSoftware.propagate(version);

            // 3) SW -> HW: a changed SWC affects its host via the allocation.
            softwareToHardware.propagate(version);

            changed = derivedMarkCount(version) > before;
        }
    }

    /**
     * Number of marks already derived in the version (fixpoint criterion): sums the contents of
     * the change propagation steps of the hardware repository and of the inherited software (IS)
     * repository. Once the value stops growing, the fixpoint is reached.
     */
    private int derivedMarkCount(ASArchitectureVersion version) {
        int count = 0;
        final ASModificationRepository hardwareRepo = version.getHardwareModificationRepository();
        if (hardwareRepo != null) {
            for (final ChangePropagationStep step : hardwareRepo.getChangePropagationSteps()) {
                count += step.eContents().size();
            }
        }
        final AbstractISModificationRepository<?> softwareRepo = version.getModificationMarkRepository();
        if (softwareRepo != null) {
            for (final ChangePropagationStep step : softwareRepo.getChangePropagationSteps()) {
                count += step.eContents().size();
            }
        }
        return count;
    }
}
