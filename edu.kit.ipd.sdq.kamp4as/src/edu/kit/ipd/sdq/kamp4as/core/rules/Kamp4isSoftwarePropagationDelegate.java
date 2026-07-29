package edu.kit.ipd.sdq.kamp4as.core.rules;

import java.util.List;

import org.eclipse.emf.ecore.EObject;
import org.palladiosimulator.pcm.repository.DataType;
import org.palladiosimulator.pcm.repository.Interface;
import org.palladiosimulator.pcm.repository.OperationProvidedRole;
import org.palladiosimulator.pcm.repository.OperationRequiredRole;
import org.palladiosimulator.pcm.repository.RepositoryComponent;
import org.palladiosimulator.pcm.repository.Role;
import org.palladiosimulator.pcm.repository.Signature;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;
import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModificationRepository;
import edu.kit.ipd.sdq.kamp4as.core.ASArchitectureVersion;
import edu.kit.ipd.sdq.kamp4is.core.ISChangePropagationAnalysis;
import edu.kit.ipd.sdq.kamp4is.model.modificationmarks.AbstractISModificationRepository;
import edu.kit.ipd.sdq.kamp4is.model.modificationmarks.ISModificationmarksFactory;
import edu.kit.ipd.sdq.kamp4is.model.modificationmarks.ISModifyComponent;
import edu.kit.ipd.sdq.kamp4is.model.modificationmarks.ISModifyDataType;
import edu.kit.ipd.sdq.kamp4is.model.modificationmarks.ISModifyInterface;
import edu.kit.ipd.sdq.kamp4is.model.modificationmarks.ISModifySignature;
import edu.kit.ipd.sdq.kamp4is.model.modificationmarks.ISSeedModifications;

/**
 * Concrete binding of the HW&rarr;SW bridge to the inherited KAMP4IS software propagation.
 *
 * <p>{@link #registerSoftwareSeed} enters the mapped PCM element into the
 * {@link ISSeedModifications} of the inherited software mark repository according to its type
 * (signature, interface, component, data type; roles are mapped onto their interface).
 * {@link #propagateSoftwareChange} passes the {@link ASArchitectureVersion} &ndash; which is
 * itself an {@link edu.kit.ipd.sdq.kamp4is.core.ISArchitectureVersion} &ndash; to
 * {@link ISChangePropagationAnalysis}. The IS analysis then reads its seed population from the
 * mark repository via {@code ArchitectureModelLookup}.</p>
 */
public class Kamp4isSoftwarePropagationDelegate implements SoftwarePropagationDelegate {

    @Override
    public boolean registerSoftwareSeed(ASArchitectureVersion version, EObject softwareCommunication) {
        if (softwareCommunication == null) {
            return false;
        }
        final ISSeedModifications seed = obtainSeed(version);
        if (seed == null) {
            return false;
        }

        // Signature (e.g. OperationSignature) -> ISModifySignature
        if (softwareCommunication instanceof Signature) {
            if (isAlreadySeeded(seed, softwareCommunication)) {
                return false;
            }
            final ISModifySignature mark = ISModificationmarksFactory.eINSTANCE.createISModifySignature();
            mark.setToolderived(true);
            mark.setAffectedElement((Signature) softwareCommunication);
            seed.getSignatureModifications().add(mark);
            return true;
        }

        // Interface (e.g. OperationInterface) -> ISModifyInterface
        if (softwareCommunication instanceof Interface) {
            if (isAlreadySeeded(seed, softwareCommunication)) {
                return false;
            }
            final ISModifyInterface mark = ISModificationmarksFactory.eINSTANCE.createISModifyInterface();
            mark.setToolderived(true);
            mark.setAffectedElement((Interface) softwareCommunication);
            seed.getInterfaceModifications().add(mark);
            return true;
        }

        // Role -> map onto its interface and seed that one
        if (softwareCommunication instanceof Role) {
            final Interface iface = interfaceOf((Role) softwareCommunication);
            return iface != null && registerSoftwareSeed(version, iface);
        }

        // Component -> ISModifyComponent
        if (softwareCommunication instanceof RepositoryComponent) {
            if (isAlreadySeeded(seed, softwareCommunication)) {
                return false;
            }
            final ISModifyComponent mark = ISModificationmarksFactory.eINSTANCE.createISModifyComponent();
            mark.setToolderived(true);
            mark.setAffectedElement((RepositoryComponent) softwareCommunication);
            seed.getComponentModifications().add(mark);
            return true;
        }

        // Data type -> ISModifyDataType
        if (softwareCommunication instanceof DataType) {
            if (isAlreadySeeded(seed, softwareCommunication)) {
                return false;
            }
            final ISModifyDataType mark = ISModificationmarksFactory.eINSTANCE.createISModifyDataType();
            mark.setToolderived(true);
            mark.setAffectedElement((DataType) softwareCommunication);
            seed.getDataTypeModifications().add(mark);
            return true;
        }

        return false;
    }

    @Override
    public void propagateSoftwareChange(ASArchitectureVersion version) {
        // ASArchitectureVersion IS an ISArchitectureVersion -> pass it straight to the IS analysis.
        new ISChangePropagationAnalysis().runChangePropagationAnalysis(version);
    }

    /** Returns (and creates on demand) the {@link ISSeedModifications} of the software repository. */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    private ISSeedModifications obtainSeed(ASArchitectureVersion version) {
        final AbstractISModificationRepository<?> repo = version.getModificationMarkRepository();
        if (repo == null) {
            return null;
        }
        ISSeedModifications seed = (ISSeedModifications) repo.getSeedModifications();
        if (seed == null) {
            seed = ISModificationmarksFactory.eINSTANCE.createISSeedModifications();
            ((AbstractModificationRepository) repo).setSeedModifications(seed);
        }
        return seed;
    }

    private boolean isAlreadySeeded(ISSeedModifications seed, EObject element) {
        return listContainsAffected(seed.getSignatureModifications(), element)
                || listContainsAffected(seed.getInterfaceModifications(), element)
                || listContainsAffected(seed.getComponentModifications(), element)
                || listContainsAffected(seed.getDataTypeModifications(), element);
    }

    private static boolean listContainsAffected(
            List<? extends AbstractModification<?, ?>> marks, EObject element) {
        for (final AbstractModification<?, ?> mark : marks) {
            if (mark.getAffectedElement() == element) {
                return true;
            }
        }
        return false;
    }

    private Interface interfaceOf(Role role) {
        if (role instanceof OperationRequiredRole) {
            return ((OperationRequiredRole) role).getRequiredInterface__OperationRequiredRole();
        }
        if (role instanceof OperationProvidedRole) {
            return ((OperationProvidedRole) role).getProvidedInterface__OperationProvidedRole();
        }
        return null;
    }
}
