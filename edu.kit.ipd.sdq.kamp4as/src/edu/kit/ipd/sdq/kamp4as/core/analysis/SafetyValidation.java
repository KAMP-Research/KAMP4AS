package edu.kit.ipd.sdq.kamp4as.core.analysis;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType;

/**
 * <b>Safety analysis (ISO 26262):</b> two checks based on the {@link AsilLevel} classifications in
 * the hardware model.
 *
 * <ol>
 *   <li><b>ASIL consistency of signal paths:</b> a signal classified X must not run across
 *       sender/receiver nodes with a lower classification (simplified criterion without ASIL
 *       decomposition). Violations are recorded as an {@link ASModifyAllocation} mark with
 *       {@link ConstraintViolationType#ASIL_MISMATCH} on the allocations of the too-weak host
 *       (analogous to {@link DeploymentValidation}, first wins).</li>
 *   <li><b>Re-assessment obligation:</b> if a safety-relevant node (ASIL &ge; B) is replaced or
 *       reflashed, the safety case must be re-assessed &mdash; the ECU/DCU mark receives
 *       {@code needsSafetyReassessment} (confirmation measures, requalification).</li>
 * </ol>
 *
 * <p>Idempotent; runs after the mark fixpoint together with the remaining validations.</p>
 *
 * @kamp4as.propagation SafetyValidation
 * Safety analysis per ISO 26262 based on the ASIL classifications. First, it checks the ASIL
 * consistency of signal paths (a signal must not run across sender/receiver nodes classified too
 * low -> ASIL_MISMATCH on the allocation) and second the re-assessment obligation: if a
 * safety-relevant node (ASIL >= B) is replaced or reflashed, the safety case must be re-assessed
 * (needsSafetyReassessment).
 */
public class SafetyValidation {

    /** From this classification upwards, a replacement/reflash triggers a safety re-assessment. */
    public static final AsilLevel REASSESSMENT_THRESHOLD = AsilLevel.B;

    public void validate(ASArchitectureVersion version) {
        if (version.getHardwareModificationRepository() == null) {
            return;
        }
        checkSignalPathAsil(version);
        checkReassessmentObligation(version);
    }

    /** Check 1: signal ASIL vs. ASIL of the involved nodes. */
    private void checkSignalPathAsil(ASArchitectureVersion version) {
        final EEArchitecture arch = version.getHardware();
        final ASDeployment deployment = version.getDeployment();
        if (arch == null || arch.getSignalRepository() == null) {
            return;
        }
        for (final Signal signal : arch.getSignalRepository().getSignals()) {
            final AsilLevel required = signal.getAsil();
            if (required == null || required == AsilLevel.QM) {
                continue;
            }
            checkNodeAsil(version, deployment, portNode(signal.getSenderPort()), required);
            for (final Port receiver : signal.getReceiverPorts()) {
                checkNodeAsil(version, deployment, portNode(receiver), required);
            }
        }
    }

    private void checkNodeAsil(ASArchitectureVersion version, ASDeployment deployment,
            HwNode node, AsilLevel required) {
        if (node == null) {
            return;
        }
        final AsilLevel provided = node.getAsil() == null ? AsilLevel.QM : node.getAsil();
        if (provided.getValue() >= required.getValue()) {
            return;
        }
        if (deployment == null) {
            return;
        }
        for (final AllocationEntry allocation : deployment.getAllocations()) {
            if (allocation.getHost() == node) {
                final ASModifyAllocation mark = Marks.allocation(version, allocation);
                final ConstraintViolationType current = mark.getViolationType();
                if (current == null || current == ConstraintViolationType.NONE) {
                    mark.setViolationType(ConstraintViolationType.ASIL_MISMATCH);
                }
            }
        }
    }

    /** Check 2: replacement/reflash of safety-relevant nodes -> re-assess the safety case. */
    private void checkReassessmentObligation(ASArchitectureVersion version) {
        for (final ASModifyEcu mark : Marks.ecuMarks(version)) {
            if (mark.getAffectedElement() == null || !(mark.isReplaced() || mark.isNeedsReflash())) {
                continue;
            }
            if (isSafetyRelevant(mark.getAffectedElement().getAsil())) {
                mark.setNeedsSafetyReassessment(true);
            }
        }
        for (final ASModifyDcu mark : Marks.dcuMarks(version)) {
            if (mark.getAffectedElement() == null || !mark.isNeedsReflash()) {
                continue;
            }
            if (isSafetyRelevant(mark.getAffectedElement().getAsil())) {
                mark.setNeedsSafetyReassessment(true);
            }
        }
    }

    private boolean isSafetyRelevant(AsilLevel asil) {
        return asil != null && asil.getValue() >= REASSESSMENT_THRESHOLD.getValue();
    }

    private HwNode portNode(Port port) {
        return port == null ? null : port.getNode();
    }
}
