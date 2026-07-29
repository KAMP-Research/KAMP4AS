package edu.kit.ipd.sdq.kamp4as.core.analysis;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.core.util.Topology;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail;

/**
 * <b>Power net analysis:</b> checks for each {@link PowerRail} (e.g. KL30/KL15 circuit) whether the
 * summed power demand of the supplied nodes ({@code HwNode.powerConsumptionWatts}) exceeds the
 * budget ({@code maxPowerWatts}) or the fusing ({@code fuseRatingAmps} at {@code voltage}).
 *
 * <p>On exceedance an {@link ASModifyPowerRail} mark with {@code needsFuseReview} and
 * {@code needsWiringReview} is created &mdash; the follow-up actions (fuse plan, wire gauge,
 * affected harness segments) are added by {@code HardwarePropagation.powerRailChanges} in the next
 * fixpoint iteration; the deployment view (POWER_OVERLOAD per allocation) is provided by
 * {@link DeploymentValidation}.</p>
 *
 * <p>Like {@link BusLoadAnalysis} it runs AFTER the mark fixpoint, but works idempotently and can
 * therefore safely be called inside the loop as well.</p>
 *
 * @kamp4as.propagation PowerBudgetAnalysis
 * Power net analysis: checks for each power path (PowerRail, e.g. KL30/KL15) whether the summed
 * power demand of the supplied nodes exceeds the budget (maxPowerWatts) or the fusing
 * (fuseRatingAmps). On exceedance a PowerRail mark with needsFuseReview/needsWiringReview is
 * created; the follow-up actions (fuse plan, harness) are added by
 * HardwarePropagation.powerRailChanges in the next iteration.
 */
public class PowerBudgetAnalysis {

    public void evaluate(ASArchitectureVersion version) {
        final EEArchitecture arch = version.getHardware();
        if (arch == null || arch.getPowerRepository() == null
                || version.getHardwareModificationRepository() == null) {
            return;
        }
        for (final PowerRail rail : arch.getPowerRepository().getRails()) {
            if (Topology.railOverloaded(rail)) {
                final ASModifyPowerRail mark = Marks.powerRail(version, rail);
                mark.setNeedsFuseReview(true);
                mark.setNeedsWiringReview(true);
            }
        }
    }
}
