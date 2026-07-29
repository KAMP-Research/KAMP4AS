/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl;

import de.uka.ipd.sdq.identifier.IdentifierPackage;

import de.uka.ipd.sdq.probfunction.ProbfunctionPackage;

import de.uka.ipd.sdq.stoex.StoexPackage;

import de.uka.ipd.sdq.units.UnitsPackage;

import edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage;

import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyGateway;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyHarness;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySensor;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksFactory;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.palladiosimulator.pcm.PcmPackage;

import org.palladiosimulator.pcm.allocation.AllocationPackage;

import org.palladiosimulator.pcm.core.CorePackage;

import org.palladiosimulator.pcm.core.composition.CompositionPackage;

import org.palladiosimulator.pcm.core.entity.EntityPackage;

import org.palladiosimulator.pcm.parameter.ParameterPackage;

import org.palladiosimulator.pcm.protocol.ProtocolPackage;

import org.palladiosimulator.pcm.qosannotations.QosannotationsPackage;

import org.palladiosimulator.pcm.qosannotations.qos_performance.QosPerformancePackage;

import org.palladiosimulator.pcm.qosannotations.qos_reliability.QosReliabilityPackage;

import org.palladiosimulator.pcm.reliability.ReliabilityPackage;

import org.palladiosimulator.pcm.repository.RepositoryPackage;

import org.palladiosimulator.pcm.resourceenvironment.ResourceenvironmentPackage;

import org.palladiosimulator.pcm.resourcetype.ResourcetypePackage;

import org.palladiosimulator.pcm.seff.SeffPackage;

import org.palladiosimulator.pcm.seff.seff_performance.SeffPerformancePackage;

import org.palladiosimulator.pcm.seff.seff_reliability.SeffReliabilityPackage;

import org.palladiosimulator.pcm.system.SystemPackage;

import org.palladiosimulator.pcm.usagemodel.UsagemodelPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ModificationmarksPackageImpl extends EPackageImpl implements ModificationmarksPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asModificationRepositoryEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asSeedModificationsEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass changePropagationDueToHardwareChangeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asModifyEcuEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asModifyDcuEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asModifyBusEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asModifyGatewayEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asModifySignalEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asModifyHarnessEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asModifyAllocationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asModifySensorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asModifyActuatorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asModifyPowerRailEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asModifyServiceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum constraintViolationTypeEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private ModificationmarksPackageImpl() {
		super(eNS_URI, ModificationmarksFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link ModificationmarksPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static ModificationmarksPackage init() {
		if (isInited) return (ModificationmarksPackage)EPackage.Registry.INSTANCE.getEPackage(ModificationmarksPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredModificationmarksPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		ModificationmarksPackageImpl theModificationmarksPackage = registeredModificationmarksPackage instanceof ModificationmarksPackageImpl ? (ModificationmarksPackageImpl)registeredModificationmarksPackage : new ModificationmarksPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.eINSTANCE.eClass();
		HardwarePackage.eINSTANCE.eClass();
		DeploymentPackage.eINSTANCE.eClass();
		CompositionPackage.eINSTANCE.eClass();
		RepositoryPackage.eINSTANCE.eClass();
		IdentifierPackage.eINSTANCE.eClass();
		PcmPackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		EntityPackage.eINSTANCE.eClass();
		CorePackage.eINSTANCE.eClass();
		ParameterPackage.eINSTANCE.eClass();
		ReliabilityPackage.eINSTANCE.eClass();
		SeffPackage.eINSTANCE.eClass();
		ResourcetypePackage.eINSTANCE.eClass();
		ProtocolPackage.eINSTANCE.eClass();
		StoexPackage.eINSTANCE.eClass();
		UsagemodelPackage.eINSTANCE.eClass();
		SeffPerformancePackage.eINSTANCE.eClass();
		QosPerformancePackage.eINSTANCE.eClass();
		ResourceenvironmentPackage.eINSTANCE.eClass();
		UnitsPackage.eINSTANCE.eClass();
		QosannotationsPackage.eINSTANCE.eClass();
		QosReliabilityPackage.eINSTANCE.eClass();
		SeffReliabilityPackage.eINSTANCE.eClass();
		SystemPackage.eINSTANCE.eClass();
		AllocationPackage.eINSTANCE.eClass();
		ProbfunctionPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theModificationmarksPackage.createPackageContents();

		// Initialize created meta-data
		theModificationmarksPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theModificationmarksPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(ModificationmarksPackage.eNS_URI, theModificationmarksPackage);
		return theModificationmarksPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASModificationRepository() {
		return asModificationRepositoryEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASSeedModifications() {
		return asSeedModificationsEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getASSeedModifications_EcuModifications() {
		return (EReference)asSeedModificationsEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getASSeedModifications_DcuModifications() {
		return (EReference)asSeedModificationsEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getASSeedModifications_BusModifications() {
		return (EReference)asSeedModificationsEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getASSeedModifications_GatewayModifications() {
		return (EReference)asSeedModificationsEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getASSeedModifications_SignalModifications() {
		return (EReference)asSeedModificationsEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getASSeedModifications_HarnessModifications() {
		return (EReference)asSeedModificationsEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getASSeedModifications_AllocationModifications() {
		return (EReference)asSeedModificationsEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getASSeedModifications_SensorModifications() {
		return (EReference)asSeedModificationsEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getASSeedModifications_ActuatorModifications() {
		return (EReference)asSeedModificationsEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getASSeedModifications_PowerRailModifications() {
		return (EReference)asSeedModificationsEClass.getEStructuralFeatures().get(9);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getASSeedModifications_ServiceModifications() {
		return (EReference)asSeedModificationsEClass.getEStructuralFeatures().get(10);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getChangePropagationDueToHardwareChange() {
		return changePropagationDueToHardwareChangeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getChangePropagationDueToHardwareChange_EcuModifications() {
		return (EReference)changePropagationDueToHardwareChangeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getChangePropagationDueToHardwareChange_DcuModifications() {
		return (EReference)changePropagationDueToHardwareChangeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getChangePropagationDueToHardwareChange_BusModifications() {
		return (EReference)changePropagationDueToHardwareChangeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getChangePropagationDueToHardwareChange_GatewayModifications() {
		return (EReference)changePropagationDueToHardwareChangeEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getChangePropagationDueToHardwareChange_SignalModifications() {
		return (EReference)changePropagationDueToHardwareChangeEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getChangePropagationDueToHardwareChange_HarnessModifications() {
		return (EReference)changePropagationDueToHardwareChangeEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getChangePropagationDueToHardwareChange_AllocationModifications() {
		return (EReference)changePropagationDueToHardwareChangeEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getChangePropagationDueToHardwareChange_SensorModifications() {
		return (EReference)changePropagationDueToHardwareChangeEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getChangePropagationDueToHardwareChange_ActuatorModifications() {
		return (EReference)changePropagationDueToHardwareChangeEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getChangePropagationDueToHardwareChange_PowerRailModifications() {
		return (EReference)changePropagationDueToHardwareChangeEClass.getEStructuralFeatures().get(9);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getChangePropagationDueToHardwareChange_ServiceModifications() {
		return (EReference)changePropagationDueToHardwareChangeEClass.getEStructuralFeatures().get(10);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASModifyEcu() {
		return asModifyEcuEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyEcu_Replaced() {
		return (EAttribute)asModifyEcuEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyEcu_NeedsReflash() {
		return (EAttribute)asModifyEcuEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyEcu_NeedsSafetyReassessment() {
		return (EAttribute)asModifyEcuEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASModifyDcu() {
		return asModifyDcuEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyDcu_NeedsReflash() {
		return (EAttribute)asModifyDcuEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyDcu_NeedsSafetyReassessment() {
		return (EAttribute)asModifyDcuEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASModifyBus() {
		return asModifyBusEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyBus_ProtocolChange() {
		return (EAttribute)asModifyBusEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyBus_NeedsMatrixRegeneration() {
		return (EAttribute)asModifyBusEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyBus_NeedsTimingReview() {
		return (EAttribute)asModifyBusEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASModifyGateway() {
		return asModifyGatewayEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyGateway_NeedsRoutingUpdate() {
		return (EAttribute)asModifyGatewayEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASModifySignal() {
		return asModifySignalEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifySignal_SemanticChange() {
		return (EAttribute)asModifySignalEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifySignal_NeedsMatrixRegeneration() {
		return (EAttribute)asModifySignalEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifySignal_TimingChange() {
		return (EAttribute)asModifySignalEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifySignal_NeedsSecurityReassessment() {
		return (EAttribute)asModifySignalEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifySignal_DeadlineViolated() {
		return (EAttribute)asModifySignalEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASModifyHarness() {
		return asModifyHarnessEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyHarness_NeedsRewiring() {
		return (EAttribute)asModifyHarnessEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASModifyAllocation() {
		return asModifyAllocationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyAllocation_ViolationType() {
		return (EAttribute)asModifyAllocationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASModifySensor() {
		return asModifySensorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifySensor_Replaced() {
		return (EAttribute)asModifySensorEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifySensor_RecalibrationRequired() {
		return (EAttribute)asModifySensorEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASModifyActuator() {
		return asModifyActuatorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyActuator_Replaced() {
		return (EAttribute)asModifyActuatorEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyActuator_RecalibrationRequired() {
		return (EAttribute)asModifyActuatorEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASModifyPowerRail() {
		return asModifyPowerRailEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyPowerRail_NeedsFuseReview() {
		return (EAttribute)asModifyPowerRailEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyPowerRail_NeedsWiringReview() {
		return (EAttribute)asModifyPowerRailEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASModifyService() {
		return asModifyServiceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyService_InterfaceChange() {
		return (EAttribute)asModifyServiceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyService_NeedsRedeployment() {
		return (EAttribute)asModifyServiceEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getASModifyService_NeedsServiceMatrixRegeneration() {
		return (EAttribute)asModifyServiceEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getConstraintViolationType() {
		return constraintViolationTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ModificationmarksFactory getModificationmarksFactory() {
		return (ModificationmarksFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		asModificationRepositoryEClass = createEClass(AS_MODIFICATION_REPOSITORY);

		asSeedModificationsEClass = createEClass(AS_SEED_MODIFICATIONS);
		createEReference(asSeedModificationsEClass, AS_SEED_MODIFICATIONS__ECU_MODIFICATIONS);
		createEReference(asSeedModificationsEClass, AS_SEED_MODIFICATIONS__DCU_MODIFICATIONS);
		createEReference(asSeedModificationsEClass, AS_SEED_MODIFICATIONS__BUS_MODIFICATIONS);
		createEReference(asSeedModificationsEClass, AS_SEED_MODIFICATIONS__GATEWAY_MODIFICATIONS);
		createEReference(asSeedModificationsEClass, AS_SEED_MODIFICATIONS__SIGNAL_MODIFICATIONS);
		createEReference(asSeedModificationsEClass, AS_SEED_MODIFICATIONS__HARNESS_MODIFICATIONS);
		createEReference(asSeedModificationsEClass, AS_SEED_MODIFICATIONS__ALLOCATION_MODIFICATIONS);
		createEReference(asSeedModificationsEClass, AS_SEED_MODIFICATIONS__SENSOR_MODIFICATIONS);
		createEReference(asSeedModificationsEClass, AS_SEED_MODIFICATIONS__ACTUATOR_MODIFICATIONS);
		createEReference(asSeedModificationsEClass, AS_SEED_MODIFICATIONS__POWER_RAIL_MODIFICATIONS);
		createEReference(asSeedModificationsEClass, AS_SEED_MODIFICATIONS__SERVICE_MODIFICATIONS);

		changePropagationDueToHardwareChangeEClass = createEClass(CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE);
		createEReference(changePropagationDueToHardwareChangeEClass, CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ECU_MODIFICATIONS);
		createEReference(changePropagationDueToHardwareChangeEClass, CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__DCU_MODIFICATIONS);
		createEReference(changePropagationDueToHardwareChangeEClass, CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__BUS_MODIFICATIONS);
		createEReference(changePropagationDueToHardwareChangeEClass, CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__GATEWAY_MODIFICATIONS);
		createEReference(changePropagationDueToHardwareChangeEClass, CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SIGNAL_MODIFICATIONS);
		createEReference(changePropagationDueToHardwareChangeEClass, CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__HARNESS_MODIFICATIONS);
		createEReference(changePropagationDueToHardwareChangeEClass, CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ALLOCATION_MODIFICATIONS);
		createEReference(changePropagationDueToHardwareChangeEClass, CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SENSOR_MODIFICATIONS);
		createEReference(changePropagationDueToHardwareChangeEClass, CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ACTUATOR_MODIFICATIONS);
		createEReference(changePropagationDueToHardwareChangeEClass, CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__POWER_RAIL_MODIFICATIONS);
		createEReference(changePropagationDueToHardwareChangeEClass, CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SERVICE_MODIFICATIONS);

		asModifyEcuEClass = createEClass(AS_MODIFY_ECU);
		createEAttribute(asModifyEcuEClass, AS_MODIFY_ECU__REPLACED);
		createEAttribute(asModifyEcuEClass, AS_MODIFY_ECU__NEEDS_REFLASH);
		createEAttribute(asModifyEcuEClass, AS_MODIFY_ECU__NEEDS_SAFETY_REASSESSMENT);

		asModifyDcuEClass = createEClass(AS_MODIFY_DCU);
		createEAttribute(asModifyDcuEClass, AS_MODIFY_DCU__NEEDS_REFLASH);
		createEAttribute(asModifyDcuEClass, AS_MODIFY_DCU__NEEDS_SAFETY_REASSESSMENT);

		asModifyBusEClass = createEClass(AS_MODIFY_BUS);
		createEAttribute(asModifyBusEClass, AS_MODIFY_BUS__PROTOCOL_CHANGE);
		createEAttribute(asModifyBusEClass, AS_MODIFY_BUS__NEEDS_MATRIX_REGENERATION);
		createEAttribute(asModifyBusEClass, AS_MODIFY_BUS__NEEDS_TIMING_REVIEW);

		asModifyGatewayEClass = createEClass(AS_MODIFY_GATEWAY);
		createEAttribute(asModifyGatewayEClass, AS_MODIFY_GATEWAY__NEEDS_ROUTING_UPDATE);

		asModifySignalEClass = createEClass(AS_MODIFY_SIGNAL);
		createEAttribute(asModifySignalEClass, AS_MODIFY_SIGNAL__SEMANTIC_CHANGE);
		createEAttribute(asModifySignalEClass, AS_MODIFY_SIGNAL__NEEDS_MATRIX_REGENERATION);
		createEAttribute(asModifySignalEClass, AS_MODIFY_SIGNAL__TIMING_CHANGE);
		createEAttribute(asModifySignalEClass, AS_MODIFY_SIGNAL__NEEDS_SECURITY_REASSESSMENT);
		createEAttribute(asModifySignalEClass, AS_MODIFY_SIGNAL__DEADLINE_VIOLATED);

		asModifyHarnessEClass = createEClass(AS_MODIFY_HARNESS);
		createEAttribute(asModifyHarnessEClass, AS_MODIFY_HARNESS__NEEDS_REWIRING);

		asModifyAllocationEClass = createEClass(AS_MODIFY_ALLOCATION);
		createEAttribute(asModifyAllocationEClass, AS_MODIFY_ALLOCATION__VIOLATION_TYPE);

		asModifySensorEClass = createEClass(AS_MODIFY_SENSOR);
		createEAttribute(asModifySensorEClass, AS_MODIFY_SENSOR__REPLACED);
		createEAttribute(asModifySensorEClass, AS_MODIFY_SENSOR__RECALIBRATION_REQUIRED);

		asModifyActuatorEClass = createEClass(AS_MODIFY_ACTUATOR);
		createEAttribute(asModifyActuatorEClass, AS_MODIFY_ACTUATOR__REPLACED);
		createEAttribute(asModifyActuatorEClass, AS_MODIFY_ACTUATOR__RECALIBRATION_REQUIRED);

		asModifyPowerRailEClass = createEClass(AS_MODIFY_POWER_RAIL);
		createEAttribute(asModifyPowerRailEClass, AS_MODIFY_POWER_RAIL__NEEDS_FUSE_REVIEW);
		createEAttribute(asModifyPowerRailEClass, AS_MODIFY_POWER_RAIL__NEEDS_WIRING_REVIEW);

		asModifyServiceEClass = createEClass(AS_MODIFY_SERVICE);
		createEAttribute(asModifyServiceEClass, AS_MODIFY_SERVICE__INTERFACE_CHANGE);
		createEAttribute(asModifyServiceEClass, AS_MODIFY_SERVICE__NEEDS_REDEPLOYMENT);
		createEAttribute(asModifyServiceEClass, AS_MODIFY_SERVICE__NEEDS_SERVICE_MATRIX_REGENERATION);

		// Create enums
		constraintViolationTypeEEnum = createEEnum(CONSTRAINT_VIOLATION_TYPE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage theModificationmarksPackage_1 = (edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage)EPackage.Registry.INSTANCE.getEPackage(edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.eNS_URI);
		HardwarePackage theHardwarePackage = (HardwarePackage)EPackage.Registry.INSTANCE.getEPackage(HardwarePackage.eNS_URI);
		DeploymentPackage theDeploymentPackage = (DeploymentPackage)EPackage.Registry.INSTANCE.getEPackage(DeploymentPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		EGenericType g1 = createEGenericType(theModificationmarksPackage_1.getAbstractModificationRepository());
		EGenericType g2 = createEGenericType(this.getASSeedModifications());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(theModificationmarksPackage_1.getChangePropagationStep());
		g1.getETypeArguments().add(g2);
		asModificationRepositoryEClass.getEGenericSuperTypes().add(g1);
		asSeedModificationsEClass.getESuperTypes().add(theModificationmarksPackage_1.getAbstractSeedModifications());
		changePropagationDueToHardwareChangeEClass.getESuperTypes().add(theModificationmarksPackage_1.getChangePropagationStep());
		g1 = createEGenericType(theModificationmarksPackage_1.getAbstractModification());
		g2 = createEGenericType(theHardwarePackage.getECU());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEObject());
		g1.getETypeArguments().add(g2);
		asModifyEcuEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(theModificationmarksPackage_1.getAbstractModification());
		g2 = createEGenericType(theHardwarePackage.getDCU());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEObject());
		g1.getETypeArguments().add(g2);
		asModifyDcuEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(theModificationmarksPackage_1.getAbstractModification());
		g2 = createEGenericType(theHardwarePackage.getBus());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEObject());
		g1.getETypeArguments().add(g2);
		asModifyBusEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(theModificationmarksPackage_1.getAbstractModification());
		g2 = createEGenericType(theHardwarePackage.getGateway());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEObject());
		g1.getETypeArguments().add(g2);
		asModifyGatewayEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(theModificationmarksPackage_1.getAbstractModification());
		g2 = createEGenericType(theHardwarePackage.getSignal());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEObject());
		g1.getETypeArguments().add(g2);
		asModifySignalEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(theModificationmarksPackage_1.getAbstractModification());
		g2 = createEGenericType(theHardwarePackage.getHarnessSegment());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEObject());
		g1.getETypeArguments().add(g2);
		asModifyHarnessEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(theModificationmarksPackage_1.getAbstractModification());
		g2 = createEGenericType(theDeploymentPackage.getAllocationEntry());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEObject());
		g1.getETypeArguments().add(g2);
		asModifyAllocationEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(theModificationmarksPackage_1.getAbstractModification());
		g2 = createEGenericType(theHardwarePackage.getSensor());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEObject());
		g1.getETypeArguments().add(g2);
		asModifySensorEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(theModificationmarksPackage_1.getAbstractModification());
		g2 = createEGenericType(theHardwarePackage.getActuator());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEObject());
		g1.getETypeArguments().add(g2);
		asModifyActuatorEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(theModificationmarksPackage_1.getAbstractModification());
		g2 = createEGenericType(theHardwarePackage.getPowerRail());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEObject());
		g1.getETypeArguments().add(g2);
		asModifyPowerRailEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(theModificationmarksPackage_1.getAbstractModification());
		g2 = createEGenericType(theHardwarePackage.getServiceInterface());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEObject());
		g1.getETypeArguments().add(g2);
		asModifyServiceEClass.getEGenericSuperTypes().add(g1);

		// Initialize classes, features, and operations; add parameters
		initEClass(asModificationRepositoryEClass, ASModificationRepository.class, "ASModificationRepository", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(asSeedModificationsEClass, ASSeedModifications.class, "ASSeedModifications", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getASSeedModifications_EcuModifications(), this.getASModifyEcu(), null, "ecuModifications", null, 0, -1, ASSeedModifications.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getASSeedModifications_DcuModifications(), this.getASModifyDcu(), null, "dcuModifications", null, 0, -1, ASSeedModifications.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getASSeedModifications_BusModifications(), this.getASModifyBus(), null, "busModifications", null, 0, -1, ASSeedModifications.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getASSeedModifications_GatewayModifications(), this.getASModifyGateway(), null, "gatewayModifications", null, 0, -1, ASSeedModifications.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getASSeedModifications_SignalModifications(), this.getASModifySignal(), null, "signalModifications", null, 0, -1, ASSeedModifications.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getASSeedModifications_HarnessModifications(), this.getASModifyHarness(), null, "harnessModifications", null, 0, -1, ASSeedModifications.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getASSeedModifications_AllocationModifications(), this.getASModifyAllocation(), null, "allocationModifications", null, 0, -1, ASSeedModifications.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getASSeedModifications_SensorModifications(), this.getASModifySensor(), null, "sensorModifications", null, 0, -1, ASSeedModifications.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getASSeedModifications_ActuatorModifications(), this.getASModifyActuator(), null, "actuatorModifications", null, 0, -1, ASSeedModifications.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getASSeedModifications_PowerRailModifications(), this.getASModifyPowerRail(), null, "powerRailModifications", null, 0, -1, ASSeedModifications.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getASSeedModifications_ServiceModifications(), this.getASModifyService(), null, "serviceModifications", null, 0, -1, ASSeedModifications.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(changePropagationDueToHardwareChangeEClass, ChangePropagationDueToHardwareChange.class, "ChangePropagationDueToHardwareChange", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getChangePropagationDueToHardwareChange_EcuModifications(), this.getASModifyEcu(), null, "ecuModifications", null, 0, -1, ChangePropagationDueToHardwareChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChangePropagationDueToHardwareChange_DcuModifications(), this.getASModifyDcu(), null, "dcuModifications", null, 0, -1, ChangePropagationDueToHardwareChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChangePropagationDueToHardwareChange_BusModifications(), this.getASModifyBus(), null, "busModifications", null, 0, -1, ChangePropagationDueToHardwareChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChangePropagationDueToHardwareChange_GatewayModifications(), this.getASModifyGateway(), null, "gatewayModifications", null, 0, -1, ChangePropagationDueToHardwareChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChangePropagationDueToHardwareChange_SignalModifications(), this.getASModifySignal(), null, "signalModifications", null, 0, -1, ChangePropagationDueToHardwareChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChangePropagationDueToHardwareChange_HarnessModifications(), this.getASModifyHarness(), null, "harnessModifications", null, 0, -1, ChangePropagationDueToHardwareChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChangePropagationDueToHardwareChange_AllocationModifications(), this.getASModifyAllocation(), null, "allocationModifications", null, 0, -1, ChangePropagationDueToHardwareChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChangePropagationDueToHardwareChange_SensorModifications(), this.getASModifySensor(), null, "sensorModifications", null, 0, -1, ChangePropagationDueToHardwareChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChangePropagationDueToHardwareChange_ActuatorModifications(), this.getASModifyActuator(), null, "actuatorModifications", null, 0, -1, ChangePropagationDueToHardwareChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChangePropagationDueToHardwareChange_PowerRailModifications(), this.getASModifyPowerRail(), null, "powerRailModifications", null, 0, -1, ChangePropagationDueToHardwareChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChangePropagationDueToHardwareChange_ServiceModifications(), this.getASModifyService(), null, "serviceModifications", null, 0, -1, ChangePropagationDueToHardwareChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(asModifyEcuEClass, ASModifyEcu.class, "ASModifyEcu", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getASModifyEcu_Replaced(), ecorePackage.getEBoolean(), "replaced", null, 0, 1, ASModifyEcu.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifyEcu_NeedsReflash(), ecorePackage.getEBoolean(), "needsReflash", null, 0, 1, ASModifyEcu.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifyEcu_NeedsSafetyReassessment(), ecorePackage.getEBoolean(), "needsSafetyReassessment", null, 0, 1, ASModifyEcu.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(asModifyDcuEClass, ASModifyDcu.class, "ASModifyDcu", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getASModifyDcu_NeedsReflash(), ecorePackage.getEBoolean(), "needsReflash", null, 0, 1, ASModifyDcu.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifyDcu_NeedsSafetyReassessment(), ecorePackage.getEBoolean(), "needsSafetyReassessment", null, 0, 1, ASModifyDcu.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(asModifyBusEClass, ASModifyBus.class, "ASModifyBus", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getASModifyBus_ProtocolChange(), ecorePackage.getEBoolean(), "protocolChange", null, 0, 1, ASModifyBus.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifyBus_NeedsMatrixRegeneration(), ecorePackage.getEBoolean(), "needsMatrixRegeneration", null, 0, 1, ASModifyBus.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifyBus_NeedsTimingReview(), ecorePackage.getEBoolean(), "needsTimingReview", null, 0, 1, ASModifyBus.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(asModifyGatewayEClass, ASModifyGateway.class, "ASModifyGateway", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getASModifyGateway_NeedsRoutingUpdate(), ecorePackage.getEBoolean(), "needsRoutingUpdate", null, 0, 1, ASModifyGateway.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(asModifySignalEClass, ASModifySignal.class, "ASModifySignal", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getASModifySignal_SemanticChange(), ecorePackage.getEBoolean(), "semanticChange", null, 0, 1, ASModifySignal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifySignal_NeedsMatrixRegeneration(), ecorePackage.getEBoolean(), "needsMatrixRegeneration", null, 0, 1, ASModifySignal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifySignal_TimingChange(), ecorePackage.getEBoolean(), "timingChange", null, 0, 1, ASModifySignal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifySignal_NeedsSecurityReassessment(), ecorePackage.getEBoolean(), "needsSecurityReassessment", null, 0, 1, ASModifySignal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifySignal_DeadlineViolated(), ecorePackage.getEBoolean(), "deadlineViolated", null, 0, 1, ASModifySignal.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(asModifyHarnessEClass, ASModifyHarness.class, "ASModifyHarness", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getASModifyHarness_NeedsRewiring(), ecorePackage.getEBoolean(), "needsRewiring", null, 0, 1, ASModifyHarness.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(asModifyAllocationEClass, ASModifyAllocation.class, "ASModifyAllocation", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getASModifyAllocation_ViolationType(), this.getConstraintViolationType(), "violationType", null, 0, 1, ASModifyAllocation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(asModifySensorEClass, ASModifySensor.class, "ASModifySensor", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getASModifySensor_Replaced(), ecorePackage.getEBoolean(), "replaced", null, 0, 1, ASModifySensor.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifySensor_RecalibrationRequired(), ecorePackage.getEBoolean(), "recalibrationRequired", null, 0, 1, ASModifySensor.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(asModifyActuatorEClass, ASModifyActuator.class, "ASModifyActuator", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getASModifyActuator_Replaced(), ecorePackage.getEBoolean(), "replaced", null, 0, 1, ASModifyActuator.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifyActuator_RecalibrationRequired(), ecorePackage.getEBoolean(), "recalibrationRequired", null, 0, 1, ASModifyActuator.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(asModifyPowerRailEClass, ASModifyPowerRail.class, "ASModifyPowerRail", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getASModifyPowerRail_NeedsFuseReview(), ecorePackage.getEBoolean(), "needsFuseReview", null, 0, 1, ASModifyPowerRail.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifyPowerRail_NeedsWiringReview(), ecorePackage.getEBoolean(), "needsWiringReview", null, 0, 1, ASModifyPowerRail.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(asModifyServiceEClass, ASModifyService.class, "ASModifyService", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getASModifyService_InterfaceChange(), ecorePackage.getEBoolean(), "interfaceChange", null, 0, 1, ASModifyService.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifyService_NeedsRedeployment(), ecorePackage.getEBoolean(), "needsRedeployment", null, 0, 1, ASModifyService.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getASModifyService_NeedsServiceMatrixRegeneration(), ecorePackage.getEBoolean(), "needsServiceMatrixRegeneration", null, 0, 1, ASModifyService.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(constraintViolationTypeEEnum, ConstraintViolationType.class, "ConstraintViolationType");
		addEEnumLiteral(constraintViolationTypeEEnum, ConstraintViolationType.NONE);
		addEEnumLiteral(constraintViolationTypeEEnum, ConstraintViolationType.UNALLOCATED);
		addEEnumLiteral(constraintViolationTypeEEnum, ConstraintViolationType.MULTIPLE_HOSTS);
		addEEnumLiteral(constraintViolationTypeEEnum, ConstraintViolationType.NO_BUS_PATH);
		addEEnumLiteral(constraintViolationTypeEEnum, ConstraintViolationType.BUS_OVERLOAD);
		addEEnumLiteral(constraintViolationTypeEEnum, ConstraintViolationType.INSUFFICIENT_RESOURCES);
		addEEnumLiteral(constraintViolationTypeEEnum, ConstraintViolationType.ASIL_MISMATCH);
		addEEnumLiteral(constraintViolationTypeEEnum, ConstraintViolationType.POWER_OVERLOAD);
		addEEnumLiteral(constraintViolationTypeEEnum, ConstraintViolationType.SECURITY_DOWNGRADE);
		addEEnumLiteral(constraintViolationTypeEEnum, ConstraintViolationType.TIMING_VIOLATION);

		// Create resource
		createResource(eNS_URI);
	}

} //ModificationmarksPackageImpl
