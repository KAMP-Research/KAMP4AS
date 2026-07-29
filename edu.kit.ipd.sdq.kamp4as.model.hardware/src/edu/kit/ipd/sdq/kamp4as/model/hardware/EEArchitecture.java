/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>EE Architecture</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getNodeRepository <em>Node Repository</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getBusRepository <em>Bus Repository</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getGatewayRepository <em>Gateway Repository</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getSignalRepository <em>Signal Repository</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getHarnessRepository <em>Harness Repository</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getPowerRepository <em>Power Repository</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getServiceRepository <em>Service Repository</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getEEArchitecture()
 * @model
 * @generated
 */
public interface EEArchitecture extends Entity {

	/**
	 * Returns the value of the '<em><b>Node Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Node Repository</em>' containment reference.
	 * @see #setNodeRepository(NodeRepository)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getEEArchitecture_NodeRepository()
	 * @model containment="true" required="true"
	 * @generated
	 */
	NodeRepository getNodeRepository();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getNodeRepository <em>Node Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Node Repository</em>' containment reference.
	 * @see #getNodeRepository()
	 * @generated
	 */
	void setNodeRepository(NodeRepository value);

	/**
	 * Returns the value of the '<em><b>Bus Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bus Repository</em>' containment reference.
	 * @see #setBusRepository(BusRepository)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getEEArchitecture_BusRepository()
	 * @model containment="true" required="true"
	 * @generated
	 */
	BusRepository getBusRepository();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getBusRepository <em>Bus Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bus Repository</em>' containment reference.
	 * @see #getBusRepository()
	 * @generated
	 */
	void setBusRepository(BusRepository value);

	/**
	 * Returns the value of the '<em><b>Gateway Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Gateway Repository</em>' containment reference.
	 * @see #setGatewayRepository(GatewayRepository)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getEEArchitecture_GatewayRepository()
	 * @model containment="true" required="true"
	 * @generated
	 */
	GatewayRepository getGatewayRepository();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getGatewayRepository <em>Gateway Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Gateway Repository</em>' containment reference.
	 * @see #getGatewayRepository()
	 * @generated
	 */
	void setGatewayRepository(GatewayRepository value);

	/**
	 * Returns the value of the '<em><b>Signal Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Signal Repository</em>' containment reference.
	 * @see #setSignalRepository(SignalRepository)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getEEArchitecture_SignalRepository()
	 * @model containment="true" required="true"
	 * @generated
	 */
	SignalRepository getSignalRepository();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getSignalRepository <em>Signal Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Signal Repository</em>' containment reference.
	 * @see #getSignalRepository()
	 * @generated
	 */
	void setSignalRepository(SignalRepository value);

	/**
	 * Returns the value of the '<em><b>Harness Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Harness Repository</em>' containment reference.
	 * @see #setHarnessRepository(HarnessRepository)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getEEArchitecture_HarnessRepository()
	 * @model containment="true" required="true"
	 * @generated
	 */
	HarnessRepository getHarnessRepository();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getHarnessRepository <em>Harness Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Harness Repository</em>' containment reference.
	 * @see #getHarnessRepository()
	 * @generated
	 */
	void setHarnessRepository(HarnessRepository value);

	/**
	 * Returns the value of the '<em><b>Power Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Power Repository</em>' containment reference.
	 * @see #setPowerRepository(PowerRepository)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getEEArchitecture_PowerRepository()
	 * @model containment="true"
	 * @generated
	 */
	PowerRepository getPowerRepository();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getPowerRepository <em>Power Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Power Repository</em>' containment reference.
	 * @see #getPowerRepository()
	 * @generated
	 */
	void setPowerRepository(PowerRepository value);

	/**
	 * Returns the value of the '<em><b>Service Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Service Repository</em>' containment reference.
	 * @see #setServiceRepository(ServiceRepository)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getEEArchitecture_ServiceRepository()
	 * @model containment="true"
	 * @generated
	 */
	ServiceRepository getServiceRepository();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getServiceRepository <em>Service Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Service Repository</em>' containment reference.
	 * @see #getServiceRepository()
	 * @generated
	 */
	void setServiceRepository(ServiceRepository value);
} // EEArchitecture
