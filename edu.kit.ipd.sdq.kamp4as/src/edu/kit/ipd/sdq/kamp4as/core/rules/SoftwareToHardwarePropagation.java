package edu.kit.ipd.sdq.kamp4as.core.rules;

import org.eclipse.emf.ecore.EObject;
import org.palladiosimulator.pcm.core.composition.AssemblyContext;
import org.palladiosimulator.pcm.repository.RepositoryComponent;
import org.palladiosimulator.pcm.repository.Role;

import edu.kit.ipd.sdq.kamp.architecture.ArchitectureModelLookup;
import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4as.core.util.Marks;
import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.hardware.DCU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;

/**
 * SW&rarr;HW feedback: a changed SWC affects its host via the {@code AllocationEntry}
 * (needsReflash). Whether the software has changed is determined against the inherited KAMP4IS
 * marks ({@link #isSoftwareChanged}). Marks are set idempotently via {@link Marks}.
 *
 * @kamp4as.propagation SoftwareToHardwarePropagation
 * Feedback from software to hardware: a changed software component (SWC) affects the host node via
 * its AllocationEntry, and the host must be reflashed. Whether the SWC has changed is determined
 * against the inherited KAMP4IS marks (the component or one of its roles) - this closes the
 * HW->SW->HW loop within the shared fixpoint.
 */
public class SoftwareToHardwarePropagation {

    public void propagate(ASArchitectureVersion version) {
        if (version.getDeployment() == null || version.getHardwareModificationRepository() == null) {
            return;
        }
        for (final AllocationEntry allocation : version.getDeployment().getAllocations()) {
            if (isSoftwareChanged(version, allocation.getAssemblyContext())) {
                markHostReflash(version, allocation.getHost());
            }
        }
    }

    /**
     * True if the component belonging to the AssemblyContext (or one of its roles) appears as
     * affected in the inherited IS marks. Uses {@code ArchitectureModelLookup}, which evaluates
     * the seed and step marks of the version.
     */
    boolean isSoftwareChanged(ASArchitectureVersion version, EObject assemblyContext) {
        final RepositoryComponent component = componentFor(assemblyContext);
        if (component == null) {
            return false;
        }
        if (ArchitectureModelLookup.lookUpMarkedObjectsOfAType(version, RepositoryComponent.class)
                .contains(component)) {
            return true;
        }
        for (final Role role : ArchitectureModelLookup.lookUpMarkedObjectsOfAType(version, Role.class)) {
            if (component.equals(componentOf(role))) {
                return true;
            }
        }
        return false;
    }

    private RepositoryComponent componentFor(EObject assemblyContext) {
        if (assemblyContext instanceof AssemblyContext) {
            return ((AssemblyContext) assemblyContext).getEncapsulatedComponent__AssemblyContext();
        }
        if (assemblyContext instanceof RepositoryComponent) {
            return (RepositoryComponent) assemblyContext;
        }
        return null;
    }

    /** Roles are contained in their component (containment) &ndash; more robust than getter names. */
    private RepositoryComponent componentOf(Role role) {
        final EObject container = role.eContainer();
        return (container instanceof RepositoryComponent) ? (RepositoryComponent) container : null;
    }

    private void markHostReflash(ASArchitectureVersion version, HwNode host) {
        if (host instanceof ECU) {
            Marks.ecu(version, (ECU) host).setNeedsReflash(true);
        } else if (host instanceof DCU) {
            Marks.dcu(version, (DCU) host).setNeedsReflash(true);
        }
    }
}
