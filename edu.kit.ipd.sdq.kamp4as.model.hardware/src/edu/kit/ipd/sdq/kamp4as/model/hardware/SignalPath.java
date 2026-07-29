/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;

import org.eclipse.emf.common.util.EList;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Signal Path</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath#getHops <em>Hops</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath#getGateways <em>Gateways</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignalPath()
 * @model
 * @generated
 */
public interface SignalPath extends Entity {

	/**
	 * Returns the value of the '<em><b>Hops</b></em>' reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Hops</em>' reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignalPath_Hops()
	 * @model
	 * @generated
	 */
	EList<Bus> getHops();

	/**
	 * Returns the value of the '<em><b>Gateways</b></em>' reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Gateways</em>' reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignalPath_Gateways()
	 * @model
	 * @generated
	 */
	EList<Gateway> getGateways();
} // SignalPath
