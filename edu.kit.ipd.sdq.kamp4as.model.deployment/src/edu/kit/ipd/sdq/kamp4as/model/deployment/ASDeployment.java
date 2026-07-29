/**
 */
package edu.kit.ipd.sdq.kamp4as.model.deployment;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Entity;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Deployment</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment#getAllocations <em>Allocations</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment#getSignalMappings <em>Signal Mappings</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment#getServiceMappings <em>Service Mappings</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getASDeployment()
 * @model
 * @generated
 */
public interface ASDeployment extends Entity {
	/**
	 * Returns the value of the '<em><b>Allocations</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Allocations</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getASDeployment_Allocations()
	 * @model containment="true"
	 * @generated
	 */
	EList<AllocationEntry> getAllocations();

	/**
	 * Returns the value of the '<em><b>Signal Mappings</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Signal Mappings</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getASDeployment_SignalMappings()
	 * @model containment="true"
	 * @generated
	 */
	EList<SignalMapping> getSignalMappings();

	/**
	 * Returns the value of the '<em><b>Service Mappings</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Service Mappings</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getASDeployment_ServiceMappings()
	 * @model containment="true"
	 * @generated
	 */
	EList<ServiceMapping> getServiceMappings();

} // ASDeployment
