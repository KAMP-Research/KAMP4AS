/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Service Interface</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getServiceId <em>Service Id</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getMajorVersion <em>Major Version</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getMinorVersion <em>Minor Version</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getOperations <em>Operations</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceInterface()
 * @model
 * @generated
 */
public interface ServiceInterface extends Entity {
	/**
	 * Returns the value of the '<em><b>Service Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Service Id</em>' attribute.
	 * @see #setServiceId(int)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceInterface_ServiceId()
	 * @model
	 * @generated
	 */
	int getServiceId();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getServiceId <em>Service Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Service Id</em>' attribute.
	 * @see #getServiceId()
	 * @generated
	 */
	void setServiceId(int value);

	/**
	 * Returns the value of the '<em><b>Major Version</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Major Version</em>' attribute.
	 * @see #setMajorVersion(int)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceInterface_MajorVersion()
	 * @model
	 * @generated
	 */
	int getMajorVersion();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getMajorVersion <em>Major Version</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Major Version</em>' attribute.
	 * @see #getMajorVersion()
	 * @generated
	 */
	void setMajorVersion(int value);

	/**
	 * Returns the value of the '<em><b>Minor Version</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Minor Version</em>' attribute.
	 * @see #setMinorVersion(int)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceInterface_MinorVersion()
	 * @model
	 * @generated
	 */
	int getMinorVersion();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getMinorVersion <em>Minor Version</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Minor Version</em>' attribute.
	 * @see #getMinorVersion()
	 * @generated
	 */
	void setMinorVersion(int value);

	/**
	 * Returns the value of the '<em><b>Operations</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperation}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Operations</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceInterface_Operations()
	 * @model containment="true"
	 * @generated
	 */
	EList<ServiceOperation> getOperations();

} // ServiceInterface
