/**
 */
package edu.kit.ipd.sdq.kamp4as.model.deployment;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage
 * @generated
 */
public interface DeploymentFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	DeploymentFactory eINSTANCE = edu.kit.ipd.sdq.kamp4as.model.deployment.impl.DeploymentFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>AS Deployment</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>AS Deployment</em>'.
	 * @generated
	 */
	ASDeployment createASDeployment();

	/**
	 * Returns a new object of class '<em>Allocation Entry</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Allocation Entry</em>'.
	 * @generated
	 */
	AllocationEntry createAllocationEntry();

	/**
	 * Returns a new object of class '<em>Signal Mapping</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Signal Mapping</em>'.
	 * @generated
	 */
	SignalMapping createSignalMapping();

	/**
	 * Returns a new object of class '<em>Service Mapping</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Service Mapping</em>'.
	 * @generated
	 */
	ServiceMapping createServiceMapping();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	DeploymentPackage getDeploymentPackage();

} //DeploymentFactory
