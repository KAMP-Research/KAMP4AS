/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage
 * @generated
 */
public interface HardwareFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	HardwareFactory eINSTANCE = edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwareFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>EE Architecture</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>EE Architecture</em>'.
	 * @generated
	 */
	EEArchitecture createEEArchitecture();

	/**
	 * Returns a new object of class '<em>Node Repository</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Node Repository</em>'.
	 * @generated
	 */
	NodeRepository createNodeRepository();

	/**
	 * Returns a new object of class '<em>Bus Repository</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Bus Repository</em>'.
	 * @generated
	 */
	BusRepository createBusRepository();

	/**
	 * Returns a new object of class '<em>Gateway Repository</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Gateway Repository</em>'.
	 * @generated
	 */
	GatewayRepository createGatewayRepository();

	/**
	 * Returns a new object of class '<em>Signal Repository</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Signal Repository</em>'.
	 * @generated
	 */
	SignalRepository createSignalRepository();

	/**
	 * Returns a new object of class '<em>Harness Repository</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Harness Repository</em>'.
	 * @generated
	 */
	HarnessRepository createHarnessRepository();

	/**
	 * Returns a new object of class '<em>Power Repository</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Power Repository</em>'.
	 * @generated
	 */
	PowerRepository createPowerRepository();

	/**
	 * Returns a new object of class '<em>ECU</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>ECU</em>'.
	 * @generated
	 */
	ECU createECU();

	/**
	 * Returns a new object of class '<em>DCU</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>DCU</em>'.
	 * @generated
	 */
	DCU createDCU();

	/**
	 * Returns a new object of class '<em>Sensor</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Sensor</em>'.
	 * @generated
	 */
	Sensor createSensor();

	/**
	 * Returns a new object of class '<em>Actuator</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Actuator</em>'.
	 * @generated
	 */
	Actuator createActuator();

	/**
	 * Returns a new object of class '<em>Can Bus</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Can Bus</em>'.
	 * @generated
	 */
	CanBus createCanBus();

	/**
	 * Returns a new object of class '<em>Can Fd Bus</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Can Fd Bus</em>'.
	 * @generated
	 */
	CanFdBus createCanFdBus();

	/**
	 * Returns a new object of class '<em>Flex Ray Bus</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Flex Ray Bus</em>'.
	 * @generated
	 */
	FlexRayBus createFlexRayBus();

	/**
	 * Returns a new object of class '<em>Lin Bus</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Lin Bus</em>'.
	 * @generated
	 */
	LinBus createLinBus();

	/**
	 * Returns a new object of class '<em>Automotive Ethernet Bus</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Automotive Ethernet Bus</em>'.
	 * @generated
	 */
	AutomotiveEthernetBus createAutomotiveEthernetBus();

	/**
	 * Returns a new object of class '<em>Gateway</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Gateway</em>'.
	 * @generated
	 */
	Gateway createGateway();

	/**
	 * Returns a new object of class '<em>Port</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Port</em>'.
	 * @generated
	 */
	Port createPort();

	/**
	 * Returns a new object of class '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Signal</em>'.
	 * @generated
	 */
	Signal createSignal();

	/**
	 * Returns a new object of class '<em>Signal Path</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Signal Path</em>'.
	 * @generated
	 */
	SignalPath createSignalPath();

	/**
	 * Returns a new object of class '<em>Harness Segment</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Harness Segment</em>'.
	 * @generated
	 */
	HarnessSegment createHarnessSegment();

	/**
	 * Returns a new object of class '<em>Power Rail</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Power Rail</em>'.
	 * @generated
	 */
	PowerRail createPowerRail();

	/**
	 * Returns a new object of class '<em>Service Repository</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Service Repository</em>'.
	 * @generated
	 */
	ServiceRepository createServiceRepository();

	/**
	 * Returns a new object of class '<em>Service Interface</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Service Interface</em>'.
	 * @generated
	 */
	ServiceInterface createServiceInterface();

	/**
	 * Returns a new object of class '<em>Service Operation</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Service Operation</em>'.
	 * @generated
	 */
	ServiceOperation createServiceOperation();

	/**
	 * Returns a new object of class '<em>Service Instance</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Service Instance</em>'.
	 * @generated
	 */
	ServiceInstance createServiceInstance();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	HardwarePackage getHardwarePackage();

} //HardwareFactory
