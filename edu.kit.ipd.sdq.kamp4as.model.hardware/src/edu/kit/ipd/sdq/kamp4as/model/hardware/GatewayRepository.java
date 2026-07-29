/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;

import org.eclipse.emf.common.util.EList;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Gateway Repository</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.GatewayRepository#getGateways <em>Gateways</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getGatewayRepository()
 * @model
 * @generated
 */
public interface GatewayRepository extends Entity {

	/**
	 * Returns the value of the '<em><b>Gateways</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Gateways</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getGatewayRepository_Gateways()
	 * @model containment="true"
	 * @generated
	 */
	EList<Gateway> getGateways();
} // GatewayRepository
