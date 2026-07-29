/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage
 * @generated
 */
public interface ModificationmarksFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ModificationmarksFactory eINSTANCE = edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>AS Modification Repository</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Modification Repository</em>'.
	 * @generated
	 */
	ASModificationRepository createASModificationRepository();

	/**
	 * Returns a new object of class '<em>AS Seed Modifications</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Seed Modifications</em>'.
	 * @generated
	 */
	ASSeedModifications createASSeedModifications();

	/**
	 * Returns a new object of class '<em>Change Propagation Due To Hardware Change</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Change Propagation Due To Hardware Change</em>'.
	 * @generated
	 */
	ChangePropagationDueToHardwareChange createChangePropagationDueToHardwareChange();

	/**
	 * Returns a new object of class '<em>AS Modify Ecu</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Modify Ecu</em>'.
	 * @generated
	 */
	ASModifyEcu createASModifyEcu();

	/**
	 * Returns a new object of class '<em>AS Modify Dcu</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Modify Dcu</em>'.
	 * @generated
	 */
	ASModifyDcu createASModifyDcu();

	/**
	 * Returns a new object of class '<em>AS Modify Bus</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Modify Bus</em>'.
	 * @generated
	 */
	ASModifyBus createASModifyBus();

	/**
	 * Returns a new object of class '<em>AS Modify Gateway</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Modify Gateway</em>'.
	 * @generated
	 */
	ASModifyGateway createASModifyGateway();

	/**
	 * Returns a new object of class '<em>AS Modify Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Modify Signal</em>'.
	 * @generated
	 */
	ASModifySignal createASModifySignal();

	/**
	 * Returns a new object of class '<em>AS Modify Harness</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Modify Harness</em>'.
	 * @generated
	 */
	ASModifyHarness createASModifyHarness();

	/**
	 * Returns a new object of class '<em>AS Modify Allocation</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Modify Allocation</em>'.
	 * @generated
	 */
	ASModifyAllocation createASModifyAllocation();

	/**
	 * Returns a new object of class '<em>AS Modify Sensor</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Modify Sensor</em>'.
	 * @generated
	 */
	ASModifySensor createASModifySensor();

	/**
	 * Returns a new object of class '<em>AS Modify Actuator</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Modify Actuator</em>'.
	 * @generated
	 */
	ASModifyActuator createASModifyActuator();

	/**
	 * Returns a new object of class '<em>AS Modify Power Rail</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Modify Power Rail</em>'.
	 * @generated
	 */
	ASModifyPowerRail createASModifyPowerRail();

	/**
	 * Returns a new object of class '<em>AS Modify Service</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Modify Service</em>'.
	 * @generated
	 */
	ASModifyService createASModifyService();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	ModificationmarksPackage getModificationmarksPackage();

} //ModificationmarksFactory
