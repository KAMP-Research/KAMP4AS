/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.util;

import edu.kit.ipd.sdq.kamp4as.model.hardware.*;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage
 * @generated
 */
public class HardwareSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static HardwarePackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public HardwareSwitch() {
		if (modelPackage == null) {
			modelPackage = HardwarePackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case HardwarePackage.IDENTIFIER: {
				Identifier identifier = (Identifier)theEObject;
				T result = caseIdentifier(identifier);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.NAMED_ELEMENT: {
				NamedElement namedElement = (NamedElement)theEObject;
				T result = caseNamedElement(namedElement);
				if (result == null) result = caseIdentifier(namedElement);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.ENTITY: {
				Entity entity = (Entity)theEObject;
				T result = caseEntity(entity);
				if (result == null) result = caseNamedElement(entity);
				if (result == null) result = caseIdentifier(entity);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.EE_ARCHITECTURE: {
				EEArchitecture eeArchitecture = (EEArchitecture)theEObject;
				T result = caseEEArchitecture(eeArchitecture);
				if (result == null) result = caseEntity(eeArchitecture);
				if (result == null) result = caseNamedElement(eeArchitecture);
				if (result == null) result = caseIdentifier(eeArchitecture);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.NODE_REPOSITORY: {
				NodeRepository nodeRepository = (NodeRepository)theEObject;
				T result = caseNodeRepository(nodeRepository);
				if (result == null) result = caseEntity(nodeRepository);
				if (result == null) result = caseNamedElement(nodeRepository);
				if (result == null) result = caseIdentifier(nodeRepository);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.BUS_REPOSITORY: {
				BusRepository busRepository = (BusRepository)theEObject;
				T result = caseBusRepository(busRepository);
				if (result == null) result = caseEntity(busRepository);
				if (result == null) result = caseNamedElement(busRepository);
				if (result == null) result = caseIdentifier(busRepository);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.GATEWAY_REPOSITORY: {
				GatewayRepository gatewayRepository = (GatewayRepository)theEObject;
				T result = caseGatewayRepository(gatewayRepository);
				if (result == null) result = caseEntity(gatewayRepository);
				if (result == null) result = caseNamedElement(gatewayRepository);
				if (result == null) result = caseIdentifier(gatewayRepository);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.SIGNAL_REPOSITORY: {
				SignalRepository signalRepository = (SignalRepository)theEObject;
				T result = caseSignalRepository(signalRepository);
				if (result == null) result = caseEntity(signalRepository);
				if (result == null) result = caseNamedElement(signalRepository);
				if (result == null) result = caseIdentifier(signalRepository);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.HARNESS_REPOSITORY: {
				HarnessRepository harnessRepository = (HarnessRepository)theEObject;
				T result = caseHarnessRepository(harnessRepository);
				if (result == null) result = caseEntity(harnessRepository);
				if (result == null) result = caseNamedElement(harnessRepository);
				if (result == null) result = caseIdentifier(harnessRepository);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.POWER_REPOSITORY: {
				PowerRepository powerRepository = (PowerRepository)theEObject;
				T result = casePowerRepository(powerRepository);
				if (result == null) result = caseEntity(powerRepository);
				if (result == null) result = caseNamedElement(powerRepository);
				if (result == null) result = caseIdentifier(powerRepository);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.HW_NODE: {
				HwNode hwNode = (HwNode)theEObject;
				T result = caseHwNode(hwNode);
				if (result == null) result = caseEntity(hwNode);
				if (result == null) result = caseNamedElement(hwNode);
				if (result == null) result = caseIdentifier(hwNode);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.ECU: {
				ECU ecu = (ECU)theEObject;
				T result = caseECU(ecu);
				if (result == null) result = caseHwNode(ecu);
				if (result == null) result = caseEntity(ecu);
				if (result == null) result = caseNamedElement(ecu);
				if (result == null) result = caseIdentifier(ecu);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.DCU: {
				DCU dcu = (DCU)theEObject;
				T result = caseDCU(dcu);
				if (result == null) result = caseHwNode(dcu);
				if (result == null) result = caseEntity(dcu);
				if (result == null) result = caseNamedElement(dcu);
				if (result == null) result = caseIdentifier(dcu);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.SENSOR: {
				Sensor sensor = (Sensor)theEObject;
				T result = caseSensor(sensor);
				if (result == null) result = caseHwNode(sensor);
				if (result == null) result = caseEntity(sensor);
				if (result == null) result = caseNamedElement(sensor);
				if (result == null) result = caseIdentifier(sensor);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.ACTUATOR: {
				Actuator actuator = (Actuator)theEObject;
				T result = caseActuator(actuator);
				if (result == null) result = caseHwNode(actuator);
				if (result == null) result = caseEntity(actuator);
				if (result == null) result = caseNamedElement(actuator);
				if (result == null) result = caseIdentifier(actuator);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.BUS: {
				Bus bus = (Bus)theEObject;
				T result = caseBus(bus);
				if (result == null) result = caseEntity(bus);
				if (result == null) result = caseNamedElement(bus);
				if (result == null) result = caseIdentifier(bus);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.CAN_BUS: {
				CanBus canBus = (CanBus)theEObject;
				T result = caseCanBus(canBus);
				if (result == null) result = caseBus(canBus);
				if (result == null) result = caseEntity(canBus);
				if (result == null) result = caseNamedElement(canBus);
				if (result == null) result = caseIdentifier(canBus);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.CAN_FD_BUS: {
				CanFdBus canFdBus = (CanFdBus)theEObject;
				T result = caseCanFdBus(canFdBus);
				if (result == null) result = caseBus(canFdBus);
				if (result == null) result = caseEntity(canFdBus);
				if (result == null) result = caseNamedElement(canFdBus);
				if (result == null) result = caseIdentifier(canFdBus);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.FLEX_RAY_BUS: {
				FlexRayBus flexRayBus = (FlexRayBus)theEObject;
				T result = caseFlexRayBus(flexRayBus);
				if (result == null) result = caseBus(flexRayBus);
				if (result == null) result = caseEntity(flexRayBus);
				if (result == null) result = caseNamedElement(flexRayBus);
				if (result == null) result = caseIdentifier(flexRayBus);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.LIN_BUS: {
				LinBus linBus = (LinBus)theEObject;
				T result = caseLinBus(linBus);
				if (result == null) result = caseBus(linBus);
				if (result == null) result = caseEntity(linBus);
				if (result == null) result = caseNamedElement(linBus);
				if (result == null) result = caseIdentifier(linBus);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.AUTOMOTIVE_ETHERNET_BUS: {
				AutomotiveEthernetBus automotiveEthernetBus = (AutomotiveEthernetBus)theEObject;
				T result = caseAutomotiveEthernetBus(automotiveEthernetBus);
				if (result == null) result = caseBus(automotiveEthernetBus);
				if (result == null) result = caseEntity(automotiveEthernetBus);
				if (result == null) result = caseNamedElement(automotiveEthernetBus);
				if (result == null) result = caseIdentifier(automotiveEthernetBus);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.GATEWAY: {
				Gateway gateway = (Gateway)theEObject;
				T result = caseGateway(gateway);
				if (result == null) result = caseEntity(gateway);
				if (result == null) result = caseNamedElement(gateway);
				if (result == null) result = caseIdentifier(gateway);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.PORT: {
				Port port = (Port)theEObject;
				T result = casePort(port);
				if (result == null) result = caseEntity(port);
				if (result == null) result = caseNamedElement(port);
				if (result == null) result = caseIdentifier(port);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.SIGNAL: {
				Signal signal = (Signal)theEObject;
				T result = caseSignal(signal);
				if (result == null) result = caseEntity(signal);
				if (result == null) result = caseNamedElement(signal);
				if (result == null) result = caseIdentifier(signal);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.SIGNAL_PATH: {
				SignalPath signalPath = (SignalPath)theEObject;
				T result = caseSignalPath(signalPath);
				if (result == null) result = caseEntity(signalPath);
				if (result == null) result = caseNamedElement(signalPath);
				if (result == null) result = caseIdentifier(signalPath);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.HARNESS_SEGMENT: {
				HarnessSegment harnessSegment = (HarnessSegment)theEObject;
				T result = caseHarnessSegment(harnessSegment);
				if (result == null) result = caseEntity(harnessSegment);
				if (result == null) result = caseNamedElement(harnessSegment);
				if (result == null) result = caseIdentifier(harnessSegment);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.POWER_RAIL: {
				PowerRail powerRail = (PowerRail)theEObject;
				T result = casePowerRail(powerRail);
				if (result == null) result = caseEntity(powerRail);
				if (result == null) result = caseNamedElement(powerRail);
				if (result == null) result = caseIdentifier(powerRail);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.SERVICE_REPOSITORY: {
				ServiceRepository serviceRepository = (ServiceRepository)theEObject;
				T result = caseServiceRepository(serviceRepository);
				if (result == null) result = caseEntity(serviceRepository);
				if (result == null) result = caseNamedElement(serviceRepository);
				if (result == null) result = caseIdentifier(serviceRepository);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.SERVICE_INTERFACE: {
				ServiceInterface serviceInterface = (ServiceInterface)theEObject;
				T result = caseServiceInterface(serviceInterface);
				if (result == null) result = caseEntity(serviceInterface);
				if (result == null) result = caseNamedElement(serviceInterface);
				if (result == null) result = caseIdentifier(serviceInterface);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.SERVICE_OPERATION: {
				ServiceOperation serviceOperation = (ServiceOperation)theEObject;
				T result = caseServiceOperation(serviceOperation);
				if (result == null) result = caseEntity(serviceOperation);
				if (result == null) result = caseNamedElement(serviceOperation);
				if (result == null) result = caseIdentifier(serviceOperation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case HardwarePackage.SERVICE_INSTANCE: {
				ServiceInstance serviceInstance = (ServiceInstance)theEObject;
				T result = caseServiceInstance(serviceInstance);
				if (result == null) result = caseEntity(serviceInstance);
				if (result == null) result = caseNamedElement(serviceInstance);
				if (result == null) result = caseIdentifier(serviceInstance);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Identifier</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Identifier</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseIdentifier(Identifier object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamedElement(NamedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Entity</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Entity</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEntity(Entity object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EE Architecture</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EE Architecture</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEEArchitecture(EEArchitecture object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Node Repository</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Node Repository</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNodeRepository(NodeRepository object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bus Repository</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bus Repository</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBusRepository(BusRepository object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Gateway Repository</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Gateway Repository</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGatewayRepository(GatewayRepository object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Signal Repository</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Signal Repository</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSignalRepository(SignalRepository object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Harness Repository</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Harness Repository</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseHarnessRepository(HarnessRepository object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Power Repository</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Power Repository</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePowerRepository(PowerRepository object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Hw Node</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Hw Node</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseHwNode(HwNode object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>ECU</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>ECU</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseECU(ECU object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>DCU</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>DCU</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDCU(DCU object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Sensor</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Sensor</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSensor(Sensor object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Actuator</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Actuator</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseActuator(Actuator object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bus</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bus</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBus(Bus object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Can Bus</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Can Bus</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCanBus(CanBus object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Can Fd Bus</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Can Fd Bus</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCanFdBus(CanFdBus object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Flex Ray Bus</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Flex Ray Bus</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFlexRayBus(FlexRayBus object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Lin Bus</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Lin Bus</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLinBus(LinBus object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Automotive Ethernet Bus</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Automotive Ethernet Bus</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAutomotiveEthernetBus(AutomotiveEthernetBus object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Gateway</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Gateway</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGateway(Gateway object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Port</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Port</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePort(Port object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Signal</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Signal</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSignal(Signal object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Signal Path</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Signal Path</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSignalPath(SignalPath object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Harness Segment</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Harness Segment</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseHarnessSegment(HarnessSegment object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Power Rail</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Power Rail</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePowerRail(PowerRail object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Service Repository</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Service Repository</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseServiceRepository(ServiceRepository object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Service Interface</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Service Interface</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseServiceInterface(ServiceInterface object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Service Operation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Service Operation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseServiceOperation(ServiceOperation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Service Instance</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Service Instance</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseServiceInstance(ServiceInstance object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //HardwareSwitch
