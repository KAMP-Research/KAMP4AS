/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Port</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Port#getNode <em>Node</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Port#getBus <em>Bus</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getPort()
 * @model
 * @generated
 */
public interface Port extends Entity {

	/**
	 * Returns the value of the '<em><b>Node</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Node</em>' reference.
	 * @see #setNode(HwNode)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getPort_Node()
	 * @model required="true"
	 * @generated
	 */
	HwNode getNode();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Port#getNode <em>Node</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Node</em>' reference.
	 * @see #getNode()
	 * @generated
	 */
	void setNode(HwNode value);

	/**
	 * Returns the value of the '<em><b>Bus</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bus</em>' reference.
	 * @see #setBus(Bus)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getPort_Bus()
	 * @model
	 * @generated
	 */
	Bus getBus();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Port#getBus <em>Bus</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bus</em>' reference.
	 * @see #getBus()
	 * @generated
	 */
	void setBus(Bus value);
} // Port
