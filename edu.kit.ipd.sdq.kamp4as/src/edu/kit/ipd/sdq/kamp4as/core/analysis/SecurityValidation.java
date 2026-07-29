package edu.kit.ipd.sdq.kamp4as.core.analysis;

import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.core.util.Topology;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType;

/**
 * <b>Cybersecurity analysis (ISO/SAE 21434):</b> counterpart to {@link SafetyValidation}, based on
 * the {@link CalLevel} classification (Cybersecurity Assurance Level) as well as the SecOC
 * attributes ({@code authentic}/{@code confidential}) and the bus trust zone
 * ({@code securityZone}).
 *
 * <ol>
 *   <li><b>Protection consistency (downgrade):</b> a signal with CAL &ge; 1 must be authentically
 *       protected (SecOC/MAC); if it additionally runs across an <em>untrusted/external</em> zone,
 *       it must be confidential. If the protection is insufficient, an {@link ASModifyAllocation}
 *       with {@link ConstraintViolationType#SECURITY_DOWNGRADE} is created on the allocations of
 *       the sender host (analogous to {@code ASIL_MISMATCH}, first wins &mdash; the analysis runs
 *       after the safety validation but before the deployment validation).</li>
 *   <li><b>Re-assessment obligation:</b> if a CAL-relevant signal is changed &mdash; directly or
 *       via a protocol change of its bus &mdash; the threat analysis (TARA), key material and
 *       security case must be re-assessed: the signal mark receives
 *       {@code needsSecurityReassessment}.</li>
 * </ol>
 *
 * <p>Idempotent; runs in the analysis block of the fixpoint loop.</p>
 *
 * @kamp4as.propagation SecurityValidation
 * Cybersecurity analysis per ISO/SAE 21434, the counterpart to the safety check, based on the CAL
 * classification, the SecOC attributes (authentic/confidential) and the bus trust zone. A CAL
 * signal without sufficient protection (missing SecOC, or untrusted zone without confidentiality)
 * produces a SECURITY_DOWNGRADE on the sender host; every change to a CAL signal - directly or via
 * a bus protocol change - requires a security re-assessment (TARA, key material).
 */
public class SecurityValidation {

    /** From this CAL level upwards a signal is considered security-relevant. */
    public static final CalLevel RELEVANCE_THRESHOLD = CalLevel.CAL1;

    public void validate(ASArchitectureVersion version) {
        if (version.getHardwareModificationRepository() == null) {
            return;
        }
        checkProtectionConsistency(version);
        checkReassessmentObligation(version);
    }

    /** Check 1: CAL signal without sufficient protection -> SECURITY_DOWNGRADE on the sender host. */
    private void checkProtectionConsistency(ASArchitectureVersion version) {
        final EEArchitecture arch = version.getHardware();
        final ASDeployment deployment = version.getDeployment();
        if (arch == null || arch.getSignalRepository() == null || deployment == null) {
            return;
        }
        for (final Signal signal : arch.getSignalRepository().getSignals()) {
            if (!protectionInsufficient(signal)) {
                continue;
            }
            final HwNode sender = portNode(signal.getSenderPort());
            if (sender == null) {
                continue;
            }
            for (final AllocationEntry allocation : deployment.getAllocations()) {
                if (allocation.getHost() == sender) {
                    final ASModifyAllocation mark = Marks.allocation(version, allocation);
                    final ConstraintViolationType current = mark.getViolationType();
                    if (current == null || current == ConstraintViolationType.NONE) {
                        mark.setViolationType(ConstraintViolationType.SECURITY_DOWNGRADE);
                    }
                }
            }
        }
    }

    /** Check 2: change to CAL signals (directly or via a bus protocol change) -> re-assessment. */
    private void checkReassessmentObligation(ASArchitectureVersion version) {
        for (final ASModifySignal mark : Marks.signalMarks(version)) {
            final Signal signal = mark.getAffectedElement();
            if (signal != null && isSecurityRelevant(signal.getCal())) {
                mark.setNeedsSecurityReassessment(true);
            }
        }
        final EEArchitecture arch = version.getHardware();
        for (final ASModifyBus mark : Marks.busMarks(version)) {
            final Bus bus = mark.getAffectedElement();
            if (bus == null || !mark.isProtocolChange()) {
                continue;
            }
            for (final Signal signal : Topology.signalsOnBus(bus, arch)) {
                if (isSecurityRelevant(signal.getCal())) {
                    Marks.signal(version, signal).setNeedsSecurityReassessment(true);
                }
            }
        }
    }

    /** Protection insufficient for the CAL level: SecOC missing, or untrusted zone without confidentiality. */
    private boolean protectionInsufficient(Signal signal) {
        if (!isSecurityRelevant(signal.getCal())) {
            return false;
        }
        if (!signal.isAuthentic()) {
            return true;
        }
        return crossesUntrustedZone(signal) && !signal.isConfidential();
    }

    private boolean crossesUntrustedZone(Signal signal) {
        if (isUntrusted(signal.getCarriedBy())) {
            return true;
        }
        if (signal.getPath() != null) {
            for (final Bus hop : signal.getPath().getHops()) {
                if (isUntrusted(hop)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isUntrusted(Bus bus) {
        if (bus == null || bus.getSecurityZone() == null) {
            return false;
        }
        final String zone = bus.getSecurityZone().trim();
        return zone.equalsIgnoreCase("untrusted") || zone.equalsIgnoreCase("external");
    }

    private boolean isSecurityRelevant(CalLevel cal) {
        return cal != null && cal.getValue() >= RELEVANCE_THRESHOLD.getValue();
    }

    private HwNode portNode(Port port) {
        return port == null ? null : port.getNode();
    }
}
