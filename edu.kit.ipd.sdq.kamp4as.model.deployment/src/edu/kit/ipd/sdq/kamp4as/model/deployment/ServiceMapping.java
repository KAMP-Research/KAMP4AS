/**
 */
package edu.kit.ipd.sdq.kamp4as.model.deployment;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Entity;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Service Mapping</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping#getService <em>Service</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping#getSoftwareCommunication <em>Software Communication</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getServiceMapping()
 * @model
 * @generated
 */
public interface ServiceMapping extends Entity {
	/**
	 * Returns the value of the '<em><b>Service</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Service</em>' reference.
	 * @see #setService(ServiceInterface)
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getServiceMapping_Service()
	 * @model required="true"
	 * @generated
	 */
	ServiceInterface getService();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping#getService <em>Service</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Service</em>' reference.
	 * @see #getService()
	 * @generated
	 */
	void setService(ServiceInterface value);

	/**
	 * Returns the value of the '<em><b>Software Communication</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Software Communication</em>' reference.
	 * @see #setSoftwareCommunication(EObject)
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getServiceMapping_SoftwareCommunication()
	 * @model required="true"
	 *        annotation="http://sdq.ipd.kit.edu/kamp4as/PCM-Bindung boundTo='org.palladiosimulator.pcm.repository.Signature (the PCM operation corresponding to the service)'"
	 * @generated
	 */
	EObject getSoftwareCommunication();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping#getSoftwareCommunication <em>Software Communication</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Software Communication</em>' reference.
	 * @see #getSoftwareCommunication()
	 * @generated
	 */
	void setSoftwareCommunication(EObject value);

} // ServiceMapping
