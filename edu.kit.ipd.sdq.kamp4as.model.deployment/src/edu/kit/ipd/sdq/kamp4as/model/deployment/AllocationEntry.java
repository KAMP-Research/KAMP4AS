/**
 */
package edu.kit.ipd.sdq.kamp4as.model.deployment;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Entity;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Allocation Entry</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry#getHost <em>Host</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry#getAssemblyContext <em>Assembly Context</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getAllocationEntry()
 * @model
 * @generated
 */
public interface AllocationEntry extends Entity {
	/**
	 * Returns the value of the '<em><b>Host</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Host</em>' reference.
	 * @see #setHost(HwNode)
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getAllocationEntry_Host()
	 * @model required="true"
	 * @generated
	 */
	HwNode getHost();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry#getHost <em>Host</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Host</em>' reference.
	 * @see #getHost()
	 * @generated
	 */
	void setHost(HwNode value);

	/**
	 * Returns the value of the '<em><b>Assembly Context</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Assembly Context</em>' reference.
	 * @see #setAssemblyContext(EObject)
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage#getAllocationEntry_AssemblyContext()
	 * @model required="true"
	 *        annotation="http://sdq.ipd.kit.edu/kamp4as/PCM-Bindung boundTo='org.palladiosimulator.pcm.core.composition.AssemblyContext'"
	 * @generated
	 */
	EObject getAssemblyContext();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry#getAssemblyContext <em>Assembly Context</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Assembly Context</em>' reference.
	 * @see #getAssemblyContext()
	 * @generated
	 */
	void setAssemblyContext(EObject value);

} // AllocationEntry
