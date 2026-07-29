/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Named Element</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.NamedElement#getEntityName <em>Entity Name</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getNamedElement()
 * @model abstract="true"
 * @generated
 */
public interface NamedElement extends Identifier {

	/**
	 * Returns the value of the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Entity Name</em>' attribute.
	 * @see #setEntityName(String)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getNamedElement_EntityName()
	 * @model
	 * @generated
	 */
	String getEntityName();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.NamedElement#getEntityName <em>Entity Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Entity Name</em>' attribute.
	 * @see #getEntityName()
	 * @generated
	 */
	void setEntityName(String value);
} // NamedElement
