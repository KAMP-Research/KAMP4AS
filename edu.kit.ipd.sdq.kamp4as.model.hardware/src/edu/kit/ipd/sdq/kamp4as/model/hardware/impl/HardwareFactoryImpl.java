/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.impl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class HardwareFactoryImpl extends EFactoryImpl implements HardwareFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static HardwareFactory init() {
		try {
			HardwareFactory theHardwareFactory = (HardwareFactory)EPackage.Registry.INSTANCE.getEFactory(HardwarePackage.eNS_URI);
			if (theHardwareFactory != null) {
				return theHardwareFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new HardwareFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public HardwareFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case HardwarePackage.EE_ARCHITECTURE: return createEEArchitecture();
			case HardwarePackage.NODE_REPOSITORY: return createNodeRepository();
			case HardwarePackage.BUS_REPOSITORY: return createBusRepository();
			case HardwarePackage.GATEWAY_REPOSITORY: return createGatewayRepository();
			case HardwarePackage.SIGNAL_REPOSITORY: return createSignalRepository();
			case HardwarePackage.HARNESS_REPOSITORY: return createHarnessRepository();
			case HardwarePackage.POWER_REPOSITORY: return createPowerRepository();
			case HardwarePackage.ECU: return createECU();
			case HardwarePackage.DCU: return createDCU();
			case HardwarePackage.SENSOR: return createSensor();
			case HardwarePackage.ACTUATOR: return createActuator();
			case HardwarePackage.CAN_BUS: return createCanBus();
			case HardwarePackage.CAN_FD_BUS: return createCanFdBus();
			case HardwarePackage.FLEX_RAY_BUS: return createFlexRayBus();
			case HardwarePackage.LIN_BUS: return createLinBus();
			case HardwarePackage.AUTOMOTIVE_ETHERNET_BUS: return createAutomotiveEthernetBus();
			case HardwarePackage.GATEWAY: return createGateway();
			case HardwarePackage.PORT: return createPort();
			case HardwarePackage.SIGNAL: return createSignal();
			case HardwarePackage.SIGNAL_PATH: return createSignalPath();
			case HardwarePackage.HARNESS_SEGMENT: return createHarnessSegment();
			case HardwarePackage.POWER_RAIL: return createPowerRail();
			case HardwarePackage.SERVICE_REPOSITORY: return createServiceRepository();
			case HardwarePackage.SERVICE_INTERFACE: return createServiceInterface();
			case HardwarePackage.SERVICE_OPERATION: return createServiceOperation();
			case HardwarePackage.SERVICE_INSTANCE: return createServiceInstance();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
			case HardwarePackage.ASIL_LEVEL:
				return createAsilLevelFromString(eDataType, initialValue);
			case HardwarePackage.CAL_LEVEL:
				return createCalLevelFromString(eDataType, initialValue);
			case HardwarePackage.SERVICE_BINDING:
				return createServiceBindingFromString(eDataType, initialValue);
			case HardwarePackage.SERVICE_OPERATION_KIND:
				return createServiceOperationKindFromString(eDataType, initialValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
			case HardwarePackage.ASIL_LEVEL:
				return convertAsilLevelToString(eDataType, instanceValue);
			case HardwarePackage.CAL_LEVEL:
				return convertCalLevelToString(eDataType, instanceValue);
			case HardwarePackage.SERVICE_BINDING:
				return convertServiceBindingToString(eDataType, instanceValue);
			case HardwarePackage.SERVICE_OPERATION_KIND:
				return convertServiceOperationKindToString(eDataType, instanceValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEArchitecture createEEArchitecture() {
		EEArchitectureImpl eeArchitecture = new EEArchitectureImpl();
		return eeArchitecture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NodeRepository createNodeRepository() {
		NodeRepositoryImpl nodeRepository = new NodeRepositoryImpl();
		return nodeRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BusRepository createBusRepository() {
		BusRepositoryImpl busRepository = new BusRepositoryImpl();
		return busRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public GatewayRepository createGatewayRepository() {
		GatewayRepositoryImpl gatewayRepository = new GatewayRepositoryImpl();
		return gatewayRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SignalRepository createSignalRepository() {
		SignalRepositoryImpl signalRepository = new SignalRepositoryImpl();
		return signalRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HarnessRepository createHarnessRepository() {
		HarnessRepositoryImpl harnessRepository = new HarnessRepositoryImpl();
		return harnessRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PowerRepository createPowerRepository() {
		PowerRepositoryImpl powerRepository = new PowerRepositoryImpl();
		return powerRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ECU createECU() {
		ECUImpl ecu = new ECUImpl();
		return ecu;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DCU createDCU() {
		DCUImpl dcu = new DCUImpl();
		return dcu;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Sensor createSensor() {
		SensorImpl sensor = new SensorImpl();
		return sensor;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Actuator createActuator() {
		ActuatorImpl actuator = new ActuatorImpl();
		return actuator;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CanBus createCanBus() {
		CanBusImpl canBus = new CanBusImpl();
		return canBus;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CanFdBus createCanFdBus() {
		CanFdBusImpl canFdBus = new CanFdBusImpl();
		return canFdBus;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FlexRayBus createFlexRayBus() {
		FlexRayBusImpl flexRayBus = new FlexRayBusImpl();
		return flexRayBus;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LinBus createLinBus() {
		LinBusImpl linBus = new LinBusImpl();
		return linBus;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AutomotiveEthernetBus createAutomotiveEthernetBus() {
		AutomotiveEthernetBusImpl automotiveEthernetBus = new AutomotiveEthernetBusImpl();
		return automotiveEthernetBus;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Gateway createGateway() {
		GatewayImpl gateway = new GatewayImpl();
		return gateway;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Port createPort() {
		PortImpl port = new PortImpl();
		return port;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Signal createSignal() {
		SignalImpl signal = new SignalImpl();
		return signal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SignalPath createSignalPath() {
		SignalPathImpl signalPath = new SignalPathImpl();
		return signalPath;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HarnessSegment createHarnessSegment() {
		HarnessSegmentImpl harnessSegment = new HarnessSegmentImpl();
		return harnessSegment;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PowerRail createPowerRail() {
		PowerRailImpl powerRail = new PowerRailImpl();
		return powerRail;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ServiceRepository createServiceRepository() {
		ServiceRepositoryImpl serviceRepository = new ServiceRepositoryImpl();
		return serviceRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ServiceInterface createServiceInterface() {
		ServiceInterfaceImpl serviceInterface = new ServiceInterfaceImpl();
		return serviceInterface;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ServiceOperation createServiceOperation() {
		ServiceOperationImpl serviceOperation = new ServiceOperationImpl();
		return serviceOperation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ServiceInstance createServiceInstance() {
		ServiceInstanceImpl serviceInstance = new ServiceInstanceImpl();
		return serviceInstance;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AsilLevel createAsilLevelFromString(EDataType eDataType, String initialValue) {
		AsilLevel result = AsilLevel.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertAsilLevelToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CalLevel createCalLevelFromString(EDataType eDataType, String initialValue) {
		CalLevel result = CalLevel.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertCalLevelToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ServiceBinding createServiceBindingFromString(EDataType eDataType, String initialValue) {
		ServiceBinding result = ServiceBinding.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertServiceBindingToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ServiceOperationKind createServiceOperationKindFromString(EDataType eDataType, String initialValue) {
		ServiceOperationKind result = ServiceOperationKind.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertServiceOperationKindToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HardwarePackage getHardwarePackage() {
		return (HardwarePackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static HardwarePackage getPackage() {
		return HardwarePackage.eINSTANCE;
	}

} //HardwareFactoryImpl
