/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Service Operation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperation#getKind <em>Kind</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceOperation()
 * @model
 * @generated
 */
public interface ServiceOperation extends Entity {
	/**
	 * Returns the value of the '<em><b>Kind</b></em>' attribute.
	 * The literals are from the enumeration {@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperationKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kind</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperationKind
	 * @see #setKind(ServiceOperationKind)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceOperation_Kind()
	 * @model
	 * @generated
	 */
	ServiceOperationKind getKind();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperation#getKind <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Kind</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperationKind
	 * @see #getKind()
	 * @generated
	 */
	void setKind(ServiceOperationKind value);

} // ServiceOperation
