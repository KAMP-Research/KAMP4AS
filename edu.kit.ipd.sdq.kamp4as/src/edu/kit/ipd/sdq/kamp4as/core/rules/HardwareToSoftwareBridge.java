package edu.kit.ipd.sdq.kamp4as.core.rules;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.ecore.EObject;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.ChangePropagationStep;
import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping;
import edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange;

/**
 * HW&rarr;SW bridge via the {@code SignalMapping}s of the deployment model (analogous to the
 * {@code VariableMapping} bridge in KAMP4APS).
 *
 * <p><b>Refinement 1 (transport vs. semantics):</b> for every affected {@link ASModifySignal} mark
 * a distinction is made:</p>
 * <ul>
 *   <li>{@code semanticChange == false} (transport only, e.g. CAN&rarr;CAN FD): HW artifact only
 *       (matrix regeneration at the signal) &mdash; <b>no</b> delegation to the KAMP4IS
 *       propagation.</li>
 *   <li>{@code semanticChange == true} (e.g. a new signal attribute): the mapped PCM communication
 *       is registered as a software seed and the KAMP4IS propagation is triggered.</li>
 * </ul>
 *
 * <p>The actual software binding sits behind the {@link SoftwarePropagationDelegate} seam
 * ({@link Kamp4isSoftwarePropagationDelegate} as the default,
 * {@link SoftwarePropagationDelegate#NO_OP} for HW-only operation). Per bridge pass, seeding
 * happens <b>first</b> and the IS analysis is then executed <b>once</b>.</p>
 *
 * @kamp4as.propagation HardwareToSoftwareBridge
 * The bridge from the hardware into the software world via the SignalMappings/ServiceMappings of
 * the deployment model. Refinement 1 distinguishes transport from semantics: pure transport
 * changes (e.g. CAN->CAN FD) stay HW-local (matrix only), while semantic signal changes or
 * incompatible service interfaces register the mapped PCM element as a software seed and trigger
 * the KAMP4IS propagation. Seeding is completed first, then the IS analysis runs once.
 */
public class HardwareToSoftwareBridge {

    private SoftwarePropagationDelegate delegate = new Kamp4isSoftwarePropagationDelegate();

    public SoftwarePropagationDelegate getDelegate() {
        return delegate;
    }

    public void setDelegate(SoftwarePropagationDelegate delegate) {
        this.delegate = (delegate == null) ? SoftwarePropagationDelegate.NO_OP : delegate;
    }

    public void propagate(ASArchitectureVersion version) {
        final ASModificationRepository repo = version.getHardwareModificationRepository();
        if (repo == null || version.getDeployment() == null) {
            return;
        }

        final List<ASModifySignal> signalMarks = collectSignalMarks(repo);
        boolean seededSoftware = false;

        for (final SignalMapping mapping : version.getDeployment().getSignalMappings()) {
            final Signal mappedSignal = mapping.getSignal();
            if (mappedSignal == null) {
                continue;
            }
            for (final ASModifySignal mark : signalMarks) {
                if (mark.getAffectedElement() != mappedSignal) {
                    continue;
                }
                if (mark.isSemanticChange()) {
                    // Semantic change -> register the mapped PCM element as a software seed.
                    final EObject softwareCommunication = mapping.getSoftwareCommunication();
                    if (delegate.registerSoftwareSeed(version, softwareCommunication)) {
                        seededSoftware = true;
                    }
                } else {
                    // Transport only -> HW artifact (bus matrix) only, no SW logic change.
                    mark.setNeedsMatrixRegeneration(true);
                }
            }
        }

        // Service-oriented delegation (AUTOSAR Adaptive): an incompatible interface change
        // (interfaceChange) of a mapped service is registered as a PCM software seed - just like
        // a semantic signal change - so that the KAMP4IS propagation follows up on the affected
        // SW consumers.
        final List<ASModifyService> serviceMarks = collectServiceMarks(repo);
        for (final ServiceMapping mapping : version.getDeployment().getServiceMappings()) {
            final ServiceInterface mappedService = mapping.getService();
            if (mappedService == null) {
                continue;
            }
            for (final ASModifyService mark : serviceMarks) {
                if (mark.getAffectedElement() == mappedService && mark.isInterfaceChange()
                        && delegate.registerSoftwareSeed(version, mapping.getSoftwareCommunication())) {
                    seededSoftware = true;
                }
            }
        }

        // Trigger the software propagation once, only after seeding is complete.
        if (seededSoftware) {
            delegate.propagateSoftwareChange(version);
        }
    }

    /** Collect all service marks from the seed + hardware propagation steps. */
    private List<ASModifyService> collectServiceMarks(final ASModificationRepository repo) {
        final List<ASModifyService> result = new ArrayList<>();
        if (repo.getSeedModifications() != null) {
            result.addAll(repo.getSeedModifications().getServiceModifications());
        }
        for (final ChangePropagationStep step : repo.getChangePropagationSteps()) {
            if (step instanceof ChangePropagationDueToHardwareChange) {
                result.addAll(((ChangePropagationDueToHardwareChange) step).getServiceModifications());
            }
        }
        return result;
    }

    /** Collect all signal marks from the seed + hardware propagation steps. */
    private List<ASModifySignal> collectSignalMarks(final ASModificationRepository repo) {
        final List<ASModifySignal> result = new ArrayList<>();
        if (repo.getSeedModifications() != null) {
            result.addAll(repo.getSeedModifications().getSignalModifications());
        }
        for (final ChangePropagationStep step : repo.getChangePropagationSteps()) {
            if (step instanceof ChangePropagationDueToHardwareChange) {
                result.addAll(((ChangePropagationDueToHardwareChange) step).getSignalModifications());
            }
        }
        return result;
    }
}
