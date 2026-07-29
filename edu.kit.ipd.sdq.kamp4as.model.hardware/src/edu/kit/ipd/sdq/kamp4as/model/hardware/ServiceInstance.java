/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Service Instance</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getService <em>Service</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getProvider <em>Provider</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getConsumers <em>Consumers</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getBoundTo <em>Bound To</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getBinding <em>Binding</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceInstance()
 * @model
 * @generated
 */
public interface ServiceInstance extends Entity {
	/**
	 * Returns the value of the '<em><b>Service</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Service</em>' reference.
	 * @see #setService(ServiceInterface)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceInstance_Service()
	 * @model required="true"
	 * @generated
	 */
	ServiceInterface getService();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getService <em>Service</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Service</em>' reference.
	 * @see #getService()
	 * @generated
	 */
	void setService(ServiceInterface value);

	/**
	 * Returns the value of the '<em><b>Provider</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Provider</em>' reference.
	 * @see #setProvider(HwNode)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceInstance_Provider()
	 * @model
	 * @generated
	 */
	HwNode getProvider();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getProvider <em>Provider</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Provider</em>' reference.
	 * @see #getProvider()
	 * @generated
	 */
	void setProvider(HwNode value);

	/**
	 * Returns the value of the '<em><b>Consumers</b></em>' reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Consumers</em>' reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceInstance_Consumers()
	 * @model
	 * @generated
	 */
	EList<HwNode> getConsumers();

	/**
	 * Returns the value of the '<em><b>Bound To</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bound To</em>' reference.
	 * @see #setBoundTo(Bus)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceInstance_BoundTo()
	 * @model
	 * @generated
	 */
	Bus getBoundTo();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getBoundTo <em>Bound To</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bound To</em>' reference.
	 * @see #getBoundTo()
	 * @generated
	 */
	void setBoundTo(Bus value);

	/**
	 * Returns the value of the '<em><b>Binding</b></em>' attribute.
	 * The literals are from the enumeration {@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceBinding}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Binding</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceBinding
	 * @see #setBinding(ServiceBinding)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getServiceInstance_Binding()
	 * @model
	 * @generated
	 */
	ServiceBinding getBinding();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getBinding <em>Binding</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Binding</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceBinding
	 * @see #getBinding()
	 * @generated
	 */
	void setBinding(ServiceBinding value);

} // ServiceInstance
