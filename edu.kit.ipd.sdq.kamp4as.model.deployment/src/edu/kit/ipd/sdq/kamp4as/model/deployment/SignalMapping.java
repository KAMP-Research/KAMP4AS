/**
 */
package edu.kit.ipd.sdq.kamp4as.model.deployment;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Entity;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Signal Mapping</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping#getSignal <em>Signal</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping#getSoftwareCommunication <em>Software Communication</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getSignalMapping()
 * @model
 * @generated
 */
public interface SignalMapping extends Entity {
	/**
	 * Returns the value of the '<em><b>Signal</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Signal</em>' reference.
	 * @see #setSignal(Signal)
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getSignalMapping_Signal()
	 * @model required="true"
	 * @generated
	 */
	Signal getSignal();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping#getSignal <em>Signal</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Signal</em>' reference.
	 * @see #getSignal()
	 * @generated
	 */
	void setSignal(Signal value);

	/**
	 * Returns the value of the '<em><b>Software Communication</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Software Communication</em>' reference.
	 * @see #setSoftwareCommunication(EObject)
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getSignalMapping_SoftwareCommunication()
	 * @model required="true"
	 *        annotation="http://sdq.ipd.kit.edu/kamp4as/PCM-Bindung boundTo='org.palladiosimulator.pcm.repository.Signature (superclass of OperationSignature; covers the signal-to-operation mapping)' alternativen='For role/connector granularity it can be retyped to OperationRequiredRole resp. AssemblyConnector; the delegate handles Signature/Interface/Role/Component/DataType generically.'"
	 * @generated
	 */
	EObject getSoftwareCommunication();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping#getSoftwareCommunication <em>Software Communication</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Software Communication</em>' reference.
	 * @see #getSoftwareCommunication()
	 * @generated
	 */
	void setSoftwareCommunication(EObject value);

} // SignalMapping
