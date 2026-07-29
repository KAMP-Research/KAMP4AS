package edu.kit.ipd.sdq.kamp4as.core;

import org.palladiosimulator.pcm.repository.Repository;

import de.uka.ipd.sdq.componentInternalDependencies.ComponentInternalDependencyRepository;
import edu.kit.ipd.sdq.kamp4is.core.ISArchitectureVersion;
import edu.kit.ipd.sdq.kamp4is.model.fieldofactivityannotations.ISFieldOfActivityAnnotationsRepository;
import edu.kit.ipd.sdq.kamp4is.model.modificationmarks.AbstractISModificationRepository;
import edu.kit.ipd.sdq.kamp4is.model.modificationmarks.ISModificationRepository;
import edu.kit.ipd.sdq.kamp4is.model.modificationmarks.ISModificationmarksFactory;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASFieldOfActivityAnnotationRepository;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;

/**
 * Architecture version for KAMP4AS.
 *
 * <p>Additively extends the PCM-based {@link ISArchitectureVersion} (software) with: the hardware
 * model ({@link EEArchitecture}), the deployment bridge ({@link ASDeployment}), a dedicated
 * hardware mark repository ({@link ASModificationRepository}) and the hardware field-of-activity
 * annotations. The software marks stay in the inherited IS repository; the hardware marks live
 * separately here (analogous to the separation in KAMP4APS).</p>
 *
 * <p>{@link ISArchitectureVersion} has no no-argument constructor, so the IS super constructor is
 * called explicitly. Missing software parts may be {@code null} &ndash; the base replaces them
 * with empty models (Repository/System/FieldOfActivity/ComponentInternalDependencies).</p>
 */
public class ASArchitectureVersion extends ISArchitectureVersion {

    private EEArchitecture hardware;
    private ASDeployment deployment;
    private ASModificationRepository hardwareModificationRepository;
    private ASFieldOfActivityAnnotationRepository hardwareFieldOfActivity;

    /**
     * Full constructor: serves the inherited software side (IS) and adds the hardware side. All
     * software arguments except {@code name} may be {@code null}.
     */
    public ASArchitectureVersion(String name,
            Repository repository,
            org.palladiosimulator.pcm.system.System system,
            ISFieldOfActivityAnnotationsRepository softwareFieldOfActivity,
            AbstractISModificationRepository<?> softwareModificationMarkRepository,
            ComponentInternalDependencyRepository componentInternalDependencyRepository,
            EEArchitecture hardware,
            ASDeployment deployment,
            ASModificationRepository hardwareModificationRepository,
            ASFieldOfActivityAnnotationRepository hardwareFieldOfActivity) {
        // Caution: the IS base replaces Repository/System/FoA/CIDep with empty models when
        // null, but NOT the software mark repository (it is passed to super unchecked and
        // otherwise causes an NPE later in ArchitectureModelLookup.eAllContents()).
        super(name, repository, system, softwareFieldOfActivity,
                orEmptyRepository(softwareModificationMarkRepository),
                componentInternalDependencyRepository);
        this.hardware = hardware;
        this.deployment = deployment;
        this.hardwareModificationRepository = hardwareModificationRepository;
        this.hardwareFieldOfActivity = hardwareFieldOfActivity;
    }

    /**
     * Convenience constructor: only the strictly required software side (repository, system,
     * software mark repository) plus the hardware side. Field-of-activity and
     * ComponentInternalDependencies are created empty by the base class.
     */
    public ASArchitectureVersion(String name,
            Repository repository,
            org.palladiosimulator.pcm.system.System system,
            AbstractISModificationRepository<?> softwareModificationMarkRepository,
            EEArchitecture hardware,
            ASDeployment deployment,
            ASModificationRepository hardwareModificationRepository,
            ASFieldOfActivityAnnotationRepository hardwareFieldOfActivity) {
        this(name, repository, system, null, softwareModificationMarkRepository, null,
                hardware, deployment, hardwareModificationRepository, hardwareFieldOfActivity);
    }

    /** Empty IS mark repository (including an empty seed) as a null replacement for the software side. */
    private static AbstractISModificationRepository<?> orEmptyRepository(
            AbstractISModificationRepository<?> repository) {
        if (repository != null) {
            return repository;
        }
        final ISModificationRepository empty =
                ISModificationmarksFactory.eINSTANCE.createISModificationRepository();
        empty.setSeedModifications(ISModificationmarksFactory.eINSTANCE.createISSeedModifications());
        return empty;
    }

    public EEArchitecture getHardware() {
        return hardware;
    }

    public void setHardware(EEArchitecture hardware) {
        this.hardware = hardware;
    }

    public ASDeployment getDeployment() {
        return deployment;
    }

    public void setDeployment(ASDeployment deployment) {
        this.deployment = deployment;
    }

    public ASModificationRepository getHardwareModificationRepository() {
        return hardwareModificationRepository;
    }

    public void setHardwareModificationRepository(ASModificationRepository repository) {
        this.hardwareModificationRepository = repository;
    }

    public ASFieldOfActivityAnnotationRepository getHardwareFieldOfActivity() {
        return hardwareFieldOfActivity;
    }

    public void setHardwareFieldOfActivity(ASFieldOfActivityAnnotationRepository annotations) {
        this.hardwareFieldOfActivity = annotations;
    }
}
