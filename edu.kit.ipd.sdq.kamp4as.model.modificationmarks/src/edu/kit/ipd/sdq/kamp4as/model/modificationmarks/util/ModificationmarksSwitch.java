/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.util;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractChangePropagationStep;
import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;
import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModificationRepository;
import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractSeedModifications;
import edu.kit.ipd.sdq.kamp.model.modificationmarks.ChangePropagationStep;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.*;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage
 * @generated
 */
public class ModificationmarksSwitch<T1> extends Switch<T1> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static ModificationmarksPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ModificationmarksSwitch() {
		if (modelPackage == null) {
			modelPackage = ModificationmarksPackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T1 doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case ModificationmarksPackage.AS_MODIFICATION_REPOSITORY: {
				ASModificationRepository asModificationRepository = (ASModificationRepository)theEObject;
				T1 result = caseASModificationRepository(asModificationRepository);
				if (result == null) result = caseAbstractModificationRepository(asModificationRepository);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.AS_SEED_MODIFICATIONS: {
				ASSeedModifications asSeedModifications = (ASSeedModifications)theEObject;
				T1 result = caseASSeedModifications(asSeedModifications);
				if (result == null) result = caseAbstractSeedModifications(asSeedModifications);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE: {
				ChangePropagationDueToHardwareChange changePropagationDueToHardwareChange = (ChangePropagationDueToHardwareChange)theEObject;
				T1 result = caseChangePropagationDueToHardwareChange(changePropagationDueToHardwareChange);
				if (result == null) result = caseChangePropagationStep(changePropagationDueToHardwareChange);
				if (result == null) result = caseAbstractChangePropagationStep(changePropagationDueToHardwareChange);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.AS_MODIFY_ECU: {
				ASModifyEcu asModifyEcu = (ASModifyEcu)theEObject;
				T1 result = caseASModifyEcu(asModifyEcu);
				if (result == null) result = caseAbstractModification(asModifyEcu);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.AS_MODIFY_DCU: {
				ASModifyDcu asModifyDcu = (ASModifyDcu)theEObject;
				T1 result = caseASModifyDcu(asModifyDcu);
				if (result == null) result = caseAbstractModification(asModifyDcu);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.AS_MODIFY_BUS: {
				ASModifyBus asModifyBus = (ASModifyBus)theEObject;
				T1 result = caseASModifyBus(asModifyBus);
				if (result == null) result = caseAbstractModification(asModifyBus);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.AS_MODIFY_GATEWAY: {
				ASModifyGateway asModifyGateway = (ASModifyGateway)theEObject;
				T1 result = caseASModifyGateway(asModifyGateway);
				if (result == null) result = caseAbstractModification(asModifyGateway);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.AS_MODIFY_SIGNAL: {
				ASModifySignal asModifySignal = (ASModifySignal)theEObject;
				T1 result = caseASModifySignal(asModifySignal);
				if (result == null) result = caseAbstractModification(asModifySignal);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.AS_MODIFY_HARNESS: {
				ASModifyHarness asModifyHarness = (ASModifyHarness)theEObject;
				T1 result = caseASModifyHarness(asModifyHarness);
				if (result == null) result = caseAbstractModification(asModifyHarness);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.AS_MODIFY_ALLOCATION: {
				ASModifyAllocation asModifyAllocation = (ASModifyAllocation)theEObject;
				T1 result = caseASModifyAllocation(asModifyAllocation);
				if (result == null) result = caseAbstractModification(asModifyAllocation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.AS_MODIFY_SENSOR: {
				ASModifySensor asModifySensor = (ASModifySensor)theEObject;
				T1 result = caseASModifySensor(asModifySensor);
				if (result == null) result = caseAbstractModification(asModifySensor);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.AS_MODIFY_ACTUATOR: {
				ASModifyActuator asModifyActuator = (ASModifyActuator)theEObject;
				T1 result = caseASModifyActuator(asModifyActuator);
				if (result == null) result = caseAbstractModification(asModifyActuator);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.AS_MODIFY_POWER_RAIL: {
				ASModifyPowerRail asModifyPowerRail = (ASModifyPowerRail)theEObject;
				T1 result = caseASModifyPowerRail(asModifyPowerRail);
				if (result == null) result = caseAbstractModification(asModifyPowerRail);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ModificationmarksPackage.AS_MODIFY_SERVICE: {
				ASModifyService asModifyService = (ASModifyService)theEObject;
				T1 result = caseASModifyService(asModifyService);
				if (result == null) result = caseAbstractModification(asModifyService);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Modification Repository</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Modification Repository</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASModificationRepository(ASModificationRepository object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Seed Modifications</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Seed Modifications</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASSeedModifications(ASSeedModifications object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Change Propagation Due To Hardware Change</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Change Propagation Due To Hardware Change</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseChangePropagationDueToHardwareChange(ChangePropagationDueToHardwareChange object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Modify Ecu</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Modify Ecu</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASModifyEcu(ASModifyEcu object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Modify Dcu</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Modify Dcu</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASModifyDcu(ASModifyDcu object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Modify Bus</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Modify Bus</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASModifyBus(ASModifyBus object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Modify Gateway</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Modify Gateway</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASModifyGateway(ASModifyGateway object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Modify Signal</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Modify Signal</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASModifySignal(ASModifySignal object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Modify Harness</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Modify Harness</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASModifyHarness(ASModifyHarness object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Modify Allocation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Modify Allocation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASModifyAllocation(ASModifyAllocation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Modify Sensor</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Modify Sensor</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASModifySensor(ASModifySensor object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Modify Actuator</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Modify Actuator</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASModifyActuator(ASModifyActuator object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Modify Power Rail</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Modify Power Rail</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASModifyPowerRail(ASModifyPowerRail object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Modify Service</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Modify Service</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseASModifyService(ASModifyService object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Modification Repository</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Modification Repository</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public <S extends AbstractSeedModifications, T extends AbstractChangePropagationStep> T1 caseAbstractModificationRepository(AbstractModificationRepository<S, T> object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Seed Modifications</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Seed Modifications</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseAbstractSeedModifications(AbstractSeedModifications object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Change Propagation Step</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Change Propagation Step</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseAbstractChangePropagationStep(AbstractChangePropagationStep object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Change Propagation Step</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Change Propagation Step</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T1 caseChangePropagationStep(ChangePropagationStep object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Modification</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Modification</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public <S, T> T1 caseAbstractModification(AbstractModification<S, T> object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T1 defaultCase(EObject object) {
		return null;
	}

} //ModificationmarksSwitch
