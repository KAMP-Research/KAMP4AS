/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.ChangePropagationStep;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Change Propagation Due To Hardware Change</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getEcuModifications <em>Ecu Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getDcuModifications <em>Dcu Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getBusModifications <em>Bus Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getGatewayModifications <em>Gateway Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getSignalModifications <em>Signal Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getHarnessModifications <em>Harness Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getAllocationModifications <em>Allocation Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getSensorModifications <em>Sensor Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getActuatorModifications <em>Actuator Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getPowerRailModifications <em>Power Rail Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getServiceModifications <em>Service Modifications</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getChangePropagationDueToHardwareChange()
 * @model
 * @generated
 */
public interface ChangePropagationDueToHardwareChange extends ChangePropagationStep {
	/**
	 * Returns the value of the '<em><b>Ecu Modifications</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ecu Modifications</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getChangePropagationDueToHardwareChange_EcuModifications()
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
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getChangePropagationDueToHardwareChange_DcuModifications()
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
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getChangePropagationDueToHardwareChange_BusModifications()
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
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getChangePropagationDueToHardwareChange_GatewayModifications()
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
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getChangePropagationDueToHardwareChange_SignalModifications()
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
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getChangePropagationDueToHardwareChange_HarnessModifications()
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
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getChangePropagationDueToHardwareChange_AllocationModifications()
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
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getChangePropagationDueToHardwareChange_SensorModifications()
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
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getChangePropagationDueToHardwareChange_ActuatorModifications()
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
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getChangePropagationDueToHardwareChange_PowerRailModifications()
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
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getChangePropagationDueToHardwareChange_ServiceModifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<ASModifyService> getServiceModifications();

} // ChangePropagationDueToHardwareChange
