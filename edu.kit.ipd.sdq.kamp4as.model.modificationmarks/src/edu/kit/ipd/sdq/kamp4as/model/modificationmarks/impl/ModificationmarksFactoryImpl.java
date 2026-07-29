/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ModificationmarksFactoryImpl extends EFactoryImpl implements ModificationmarksFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static ModificationmarksFactory init() {
		try {
			ModificationmarksFactory theModificationmarksFactory = (ModificationmarksFactory)EPackage.Registry.INSTANCE.getEFactory(ModificationmarksPackage.eNS_URI);
			if (theModificationmarksFactory != null) {
				return theModificationmarksFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new ModificationmarksFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ModificationmarksFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case ModificationmarksPackage.AS_MODIFICATION_REPOSITORY: return createASModificationRepository();
			case ModificationmarksPackage.AS_SEED_MODIFICATIONS: return createASSeedModifications();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE: return createChangePropagationDueToHardwareChange();
			case ModificationmarksPackage.AS_MODIFY_ECU: return createASModifyEcu();
			case ModificationmarksPackage.AS_MODIFY_DCU: return createASModifyDcu();
			case ModificationmarksPackage.AS_MODIFY_BUS: return createASModifyBus();
			case ModificationmarksPackage.AS_MODIFY_GATEWAY: return createASModifyGateway();
			case ModificationmarksPackage.AS_MODIFY_SIGNAL: return createASModifySignal();
			case ModificationmarksPackage.AS_MODIFY_HARNESS: return createASModifyHarness();
			case ModificationmarksPackage.AS_MODIFY_ALLOCATION: return createASModifyAllocation();
			case ModificationmarksPackage.AS_MODIFY_SENSOR: return createASModifySensor();
			case ModificationmarksPackage.AS_MODIFY_ACTUATOR: return createASModifyActuator();
			case ModificationmarksPackage.AS_MODIFY_POWER_RAIL: return createASModifyPowerRail();
			case ModificationmarksPackage.AS_MODIFY_SERVICE: return createASModifyService();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
			case ModificationmarksPackage.CONSTRAINT_VIOLATION_TYPE:
				return createConstraintViolationTypeFromString(eDataType, initialValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
			case ModificationmarksPackage.CONSTRAINT_VIOLATION_TYPE:
				return convertConstraintViolationTypeToString(eDataType, instanceValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASModificationRepository createASModificationRepository() {
		ASModificationRepositoryImpl asModificationRepository = new ASModificationRepositoryImpl();
		return asModificationRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASSeedModifications createASSeedModifications() {
		ASSeedModificationsImpl asSeedModifications = new ASSeedModificationsImpl();
		return asSeedModifications;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ChangePropagationDueToHardwareChange createChangePropagationDueToHardwareChange() {
		ChangePropagationDueToHardwareChangeImpl changePropagationDueToHardwareChange = new ChangePropagationDueToHardwareChangeImpl();
		return changePropagationDueToHardwareChange;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASModifyEcu createASModifyEcu() {
		ASModifyEcuImpl asModifyEcu = new ASModifyEcuImpl();
		return asModifyEcu;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASModifyDcu createASModifyDcu() {
		ASModifyDcuImpl asModifyDcu = new ASModifyDcuImpl();
		return asModifyDcu;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASModifyBus createASModifyBus() {
		ASModifyBusImpl asModifyBus = new ASModifyBusImpl();
		return asModifyBus;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASModifyGateway createASModifyGateway() {
		ASModifyGatewayImpl asModifyGateway = new ASModifyGatewayImpl();
		return asModifyGateway;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASModifySignal createASModifySignal() {
		ASModifySignalImpl asModifySignal = new ASModifySignalImpl();
		return asModifySignal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASModifyHarness createASModifyHarness() {
		ASModifyHarnessImpl asModifyHarness = new ASModifyHarnessImpl();
		return asModifyHarness;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASModifyAllocation createASModifyAllocation() {
		ASModifyAllocationImpl asModifyAllocation = new ASModifyAllocationImpl();
		return asModifyAllocation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASModifySensor createASModifySensor() {
		ASModifySensorImpl asModifySensor = new ASModifySensorImpl();
		return asModifySensor;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASModifyActuator createASModifyActuator() {
		ASModifyActuatorImpl asModifyActuator = new ASModifyActuatorImpl();
		return asModifyActuator;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASModifyPowerRail createASModifyPowerRail() {
		ASModifyPowerRailImpl asModifyPowerRail = new ASModifyPowerRailImpl();
		return asModifyPowerRail;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASModifyService createASModifyService() {
		ASModifyServiceImpl asModifyService = new ASModifyServiceImpl();
		return asModifyService;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ConstraintViolationType createConstraintViolationTypeFromString(EDataType eDataType, String initialValue) {
		ConstraintViolationType result = ConstraintViolationType.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertConstraintViolationTypeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ModificationmarksPackage getModificationmarksPackage() {
		return (ModificationmarksPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static ModificationmarksPackage getPackage() {
		return ModificationmarksPackage.eINSTANCE;
	}

} //ModificationmarksFactoryImpl
