/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractSeedModifications;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Seed Modifications</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getEcuModifications <em>Ecu Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getDcuModifications <em>Dcu Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getBusModifications <em>Bus Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getGatewayModifications <em>Gateway Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getSignalModifications <em>Signal Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getHarnessModifications <em>Harness Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getAllocationModifications <em>Allocation Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getSensorModifications <em>Sensor Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getActuatorModifications <em>Actuator Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getPowerRailModifications <em>Power Rail Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getServiceModifications <em>Service Modifications</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASSeedModifications()
 * @model
 * @generated
 */
public interface ASSeedModifications extends AbstractSeedModifications {
	/**
	 * Returns the value of the '<em><b>Ecu Modifications</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ecu Modifications</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASSeedModifications_EcuModifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<ASModifyEcu> getEcuModifications();

	/**
	 * Returns the value of the '<em><b>Dcu Modifications</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Dcu Modifications</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASSeedModifications_DcuModifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<ASModifyDcu> getDcuModifications();

	/**
	 * Returns the value of the '<em><b>Bus Modifications</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bus Modifications</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASSeedModifications_BusModifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<ASModifyBus> getBusModifications();

	/**
	 * Returns the value of the '<em><b>Gateway Modifications</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyGateway}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Gateway Modifications</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASSeedModifications_GatewayModifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<ASModifyGateway> getGatewayModifications();

	/**
	 * Returns the value of the '<em><b>Signal Modifications</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Signal Modifications</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASSeedModifications_SignalModifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<ASModifySignal> getSignalModifications();

	/**
	 * Returns the value of the '<em><b>Harness Modifications</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyHarness}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Harness Modifications</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASSeedModifications_HarnessModifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<ASModifyHarness> getHarnessModifications();

	/**
	 * Returns the value of the '<em><b>Allocation Modifications</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Allocation Modifications</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASSeedModifications_AllocationModifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<ASModifyAllocation> getAllocationModifications();

	/**
	 * Returns the value of the '<em><b>Sensor Modifications</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySensor}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sensor Modifications</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASSeedModifications_SensorModifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<ASModifySensor> getSensorModifications();

	/**
	 * Returns the value of the '<em><b>Actuator Modifications</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Actuator Modifications</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASSeedModifications_ActuatorModifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<ASModifyActuator> getActuatorModifications();

	/**
	 * Returns the value of the '<em><b>Power Rail Modifications</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Power Rail Modifications</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASSeedModifications_PowerRailModifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<ASModifyPowerRail> getPowerRailModifications();

	/**
	 * Returns the value of the '<em><b>Service Modifications</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Service Modifications</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASSeedModifications_ServiceModifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<ASModifyService> getServiceModifications();

} // ASSeedModifications
