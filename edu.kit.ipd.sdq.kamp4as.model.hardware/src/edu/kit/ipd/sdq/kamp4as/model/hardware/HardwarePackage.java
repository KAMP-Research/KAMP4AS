/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwareFactory
 * @model kind="package"
 * @generated
 */
public interface HardwarePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "hardware";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://sdq.ipd.kit.edu/kamp4as/hardware/1.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "ashw";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	HardwarePackage eINSTANCE = edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl.init();

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.IdentifierImpl <em>Identifier</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.IdentifierImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getIdentifier()
	 * @generated
	 */
	int IDENTIFIER = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IDENTIFIER__ID = 0;

	/**
	 * The number of structural features of the '<em>Identifier</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IDENTIFIER_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Identifier</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IDENTIFIER_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.NamedElementImpl <em>Named Element</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.NamedElementImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getNamedElement()
	 * @generated
	 */
	int NAMED_ELEMENT = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__ID = IDENTIFIER__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__ENTITY_NAME = IDENTIFIER_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Named Element</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT_FEATURE_COUNT = IDENTIFIER_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Named Element</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT_OPERATION_COUNT = IDENTIFIER_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EntityImpl <em>Entity</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EntityImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getEntity()
	 * @generated
	 */
	int ENTITY = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTITY__ID = NAMED_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTITY__ENTITY_NAME = NAMED_ELEMENT__ENTITY_NAME;

	/**
	 * The number of structural features of the '<em>Entity</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTITY_FEATURE_COUNT = NAMED_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Entity</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTITY_OPERATION_COUNT = NAMED_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EEArchitectureImpl <em>EE Architecture</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EEArchitectureImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getEEArchitecture()
	 * @generated
	 */
	int EE_ARCHITECTURE = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EE_ARCHITECTURE__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EE_ARCHITECTURE__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Node Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EE_ARCHITECTURE__NODE_REPOSITORY = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Bus Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EE_ARCHITECTURE__BUS_REPOSITORY = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Gateway Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EE_ARCHITECTURE__GATEWAY_REPOSITORY = ENTITY_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Signal Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EE_ARCHITECTURE__SIGNAL_REPOSITORY = ENTITY_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Harness Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EE_ARCHITECTURE__HARNESS_REPOSITORY = ENTITY_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Power Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EE_ARCHITECTURE__POWER_REPOSITORY = ENTITY_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Service Repository</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EE_ARCHITECTURE__SERVICE_REPOSITORY = ENTITY_FEATURE_COUNT + 6;

	/**
	 * The number of structural features of the '<em>EE Architecture</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EE_ARCHITECTURE_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 7;

	/**
	 * The number of operations of the '<em>EE Architecture</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EE_ARCHITECTURE_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.NodeRepositoryImpl <em>Node Repository</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.NodeRepositoryImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getNodeRepository()
	 * @generated
	 */
	int NODE_REPOSITORY = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NODE_REPOSITORY__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NODE_REPOSITORY__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Nodes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NODE_REPOSITORY__NODES = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Node Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NODE_REPOSITORY_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Node Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NODE_REPOSITORY_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusRepositoryImpl <em>Bus Repository</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusRepositoryImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getBusRepository()
	 * @generated
	 */
	int BUS_REPOSITORY = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_REPOSITORY__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_REPOSITORY__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Buses</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_REPOSITORY__BUSES = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Bus Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_REPOSITORY_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Bus Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_REPOSITORY_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.GatewayRepositoryImpl <em>Gateway Repository</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.GatewayRepositoryImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getGatewayRepository()
	 * @generated
	 */
	int GATEWAY_REPOSITORY = 6;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_REPOSITORY__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_REPOSITORY__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Gateways</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_REPOSITORY__GATEWAYS = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Gateway Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_REPOSITORY_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Gateway Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_REPOSITORY_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalRepositoryImpl <em>Signal Repository</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalRepositoryImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getSignalRepository()
	 * @generated
	 */
	int SIGNAL_REPOSITORY = 7;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_REPOSITORY__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_REPOSITORY__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Signals</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_REPOSITORY__SIGNALS = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Signal Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_REPOSITORY_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Signal Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_REPOSITORY_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HarnessRepositoryImpl <em>Harness Repository</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HarnessRepositoryImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getHarnessRepository()
	 * @generated
	 */
	int HARNESS_REPOSITORY = 8;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_REPOSITORY__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_REPOSITORY__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Segments</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_REPOSITORY__SEGMENTS = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Harness Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_REPOSITORY_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Harness Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_REPOSITORY_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRepositoryImpl <em>Power Repository</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRepositoryImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getPowerRepository()
	 * @generated
	 */
	int POWER_REPOSITORY = 9;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_REPOSITORY__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_REPOSITORY__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Rails</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_REPOSITORY__RAILS = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Power Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_REPOSITORY_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Power Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_REPOSITORY_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HwNodeImpl <em>Hw Node</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HwNodeImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getHwNode()
	 * @generated
	 */
	int HW_NODE = 10;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HW_NODE__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HW_NODE__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Ports</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HW_NODE__PORTS = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Asil</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HW_NODE__ASIL = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Power Consumption Watts</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HW_NODE__POWER_CONSUMPTION_WATTS = ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Hw Node</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HW_NODE_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Hw Node</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HW_NODE_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ECUImpl <em>ECU</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ECUImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getECU()
	 * @generated
	 */
	int ECU = 11;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECU__ID = HW_NODE__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECU__ENTITY_NAME = HW_NODE__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Ports</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECU__PORTS = HW_NODE__PORTS;

	/**
	 * The feature id for the '<em><b>Asil</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECU__ASIL = HW_NODE__ASIL;

	/**
	 * The feature id for the '<em><b>Power Consumption Watts</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECU__POWER_CONSUMPTION_WATTS = HW_NODE__POWER_CONSUMPTION_WATTS;

	/**
	 * The feature id for the '<em><b>Cpu Capacity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECU__CPU_CAPACITY = HW_NODE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Memory Capacity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECU__MEMORY_CAPACITY = HW_NODE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>ECU</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECU_FEATURE_COUNT = HW_NODE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>ECU</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECU_OPERATION_COUNT = HW_NODE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.DCUImpl <em>DCU</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.DCUImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getDCU()
	 * @generated
	 */
	int DCU = 12;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCU__ID = HW_NODE__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCU__ENTITY_NAME = HW_NODE__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Ports</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCU__PORTS = HW_NODE__PORTS;

	/**
	 * The feature id for the '<em><b>Asil</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCU__ASIL = HW_NODE__ASIL;

	/**
	 * The feature id for the '<em><b>Power Consumption Watts</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCU__POWER_CONSUMPTION_WATTS = HW_NODE__POWER_CONSUMPTION_WATTS;

	/**
	 * The feature id for the '<em><b>Domain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCU__DOMAIN = HW_NODE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Managed Ecus</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCU__MANAGED_ECUS = HW_NODE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>DCU</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCU_FEATURE_COUNT = HW_NODE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>DCU</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCU_OPERATION_COUNT = HW_NODE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SensorImpl <em>Sensor</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SensorImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getSensor()
	 * @generated
	 */
	int SENSOR = 13;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__ID = HW_NODE__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__ENTITY_NAME = HW_NODE__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Ports</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__PORTS = HW_NODE__PORTS;

	/**
	 * The feature id for the '<em><b>Asil</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__ASIL = HW_NODE__ASIL;

	/**
	 * The feature id for the '<em><b>Power Consumption Watts</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__POWER_CONSUMPTION_WATTS = HW_NODE__POWER_CONSUMPTION_WATTS;

	/**
	 * The feature id for the '<em><b>Sensor Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__SENSOR_TYPE = HW_NODE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Data Rate Bits Per Second</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR__DATA_RATE_BITS_PER_SECOND = HW_NODE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Sensor</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR_FEATURE_COUNT = HW_NODE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Sensor</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR_OPERATION_COUNT = HW_NODE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ActuatorImpl <em>Actuator</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ActuatorImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getActuator()
	 * @generated
	 */
	int ACTUATOR = 14;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTUATOR__ID = HW_NODE__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTUATOR__ENTITY_NAME = HW_NODE__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Ports</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTUATOR__PORTS = HW_NODE__PORTS;

	/**
	 * The feature id for the '<em><b>Asil</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTUATOR__ASIL = HW_NODE__ASIL;

	/**
	 * The feature id for the '<em><b>Power Consumption Watts</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTUATOR__POWER_CONSUMPTION_WATTS = HW_NODE__POWER_CONSUMPTION_WATTS;

	/**
	 * The feature id for the '<em><b>Actuator Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTUATOR__ACTUATOR_TYPE = HW_NODE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Actuator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTUATOR_FEATURE_COUNT = HW_NODE_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Actuator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTUATOR_OPERATION_COUNT = HW_NODE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusImpl <em>Bus</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getBus()
	 * @generated
	 */
	int BUS = 15;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Baudrate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS__BAUDRATE = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Current Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS__CURRENT_BUS_LOAD = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Max Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS__MAX_BUS_LOAD = ENTITY_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Attached Nodes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS__ATTACHED_NODES = ENTITY_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Security Zone</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS__SECURITY_ZONE = ENTITY_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.CanBusImpl <em>Can Bus</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.CanBusImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getCanBus()
	 * @generated
	 */
	int CAN_BUS = 16;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_BUS__ID = BUS__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_BUS__ENTITY_NAME = BUS__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Baudrate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_BUS__BAUDRATE = BUS__BAUDRATE;

	/**
	 * The feature id for the '<em><b>Current Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_BUS__CURRENT_BUS_LOAD = BUS__CURRENT_BUS_LOAD;

	/**
	 * The feature id for the '<em><b>Max Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_BUS__MAX_BUS_LOAD = BUS__MAX_BUS_LOAD;

	/**
	 * The feature id for the '<em><b>Attached Nodes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_BUS__ATTACHED_NODES = BUS__ATTACHED_NODES;

	/**
	 * The feature id for the '<em><b>Security Zone</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_BUS__SECURITY_ZONE = BUS__SECURITY_ZONE;

	/**
	 * The number of structural features of the '<em>Can Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_BUS_FEATURE_COUNT = BUS_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Can Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_BUS_OPERATION_COUNT = BUS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.CanFdBusImpl <em>Can Fd Bus</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.CanFdBusImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getCanFdBus()
	 * @generated
	 */
	int CAN_FD_BUS = 17;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_FD_BUS__ID = BUS__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_FD_BUS__ENTITY_NAME = BUS__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Baudrate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_FD_BUS__BAUDRATE = BUS__BAUDRATE;

	/**
	 * The feature id for the '<em><b>Current Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_FD_BUS__CURRENT_BUS_LOAD = BUS__CURRENT_BUS_LOAD;

	/**
	 * The feature id for the '<em><b>Max Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_FD_BUS__MAX_BUS_LOAD = BUS__MAX_BUS_LOAD;

	/**
	 * The feature id for the '<em><b>Attached Nodes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_FD_BUS__ATTACHED_NODES = BUS__ATTACHED_NODES;

	/**
	 * The feature id for the '<em><b>Security Zone</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_FD_BUS__SECURITY_ZONE = BUS__SECURITY_ZONE;

	/**
	 * The number of structural features of the '<em>Can Fd Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_FD_BUS_FEATURE_COUNT = BUS_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Can Fd Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CAN_FD_BUS_OPERATION_COUNT = BUS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.FlexRayBusImpl <em>Flex Ray Bus</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.FlexRayBusImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getFlexRayBus()
	 * @generated
	 */
	int FLEX_RAY_BUS = 18;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLEX_RAY_BUS__ID = BUS__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLEX_RAY_BUS__ENTITY_NAME = BUS__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Baudrate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLEX_RAY_BUS__BAUDRATE = BUS__BAUDRATE;

	/**
	 * The feature id for the '<em><b>Current Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLEX_RAY_BUS__CURRENT_BUS_LOAD = BUS__CURRENT_BUS_LOAD;

	/**
	 * The feature id for the '<em><b>Max Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLEX_RAY_BUS__MAX_BUS_LOAD = BUS__MAX_BUS_LOAD;

	/**
	 * The feature id for the '<em><b>Attached Nodes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLEX_RAY_BUS__ATTACHED_NODES = BUS__ATTACHED_NODES;

	/**
	 * The feature id for the '<em><b>Security Zone</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLEX_RAY_BUS__SECURITY_ZONE = BUS__SECURITY_ZONE;

	/**
	 * The number of structural features of the '<em>Flex Ray Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLEX_RAY_BUS_FEATURE_COUNT = BUS_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Flex Ray Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLEX_RAY_BUS_OPERATION_COUNT = BUS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.LinBusImpl <em>Lin Bus</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.LinBusImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getLinBus()
	 * @generated
	 */
	int LIN_BUS = 19;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIN_BUS__ID = BUS__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIN_BUS__ENTITY_NAME = BUS__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Baudrate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIN_BUS__BAUDRATE = BUS__BAUDRATE;

	/**
	 * The feature id for the '<em><b>Current Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIN_BUS__CURRENT_BUS_LOAD = BUS__CURRENT_BUS_LOAD;

	/**
	 * The feature id for the '<em><b>Max Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIN_BUS__MAX_BUS_LOAD = BUS__MAX_BUS_LOAD;

	/**
	 * The feature id for the '<em><b>Attached Nodes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIN_BUS__ATTACHED_NODES = BUS__ATTACHED_NODES;

	/**
	 * The feature id for the '<em><b>Security Zone</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIN_BUS__SECURITY_ZONE = BUS__SECURITY_ZONE;

	/**
	 * The number of structural features of the '<em>Lin Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIN_BUS_FEATURE_COUNT = BUS_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Lin Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIN_BUS_OPERATION_COUNT = BUS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.AutomotiveEthernetBusImpl <em>Automotive Ethernet Bus</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.AutomotiveEthernetBusImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getAutomotiveEthernetBus()
	 * @generated
	 */
	int AUTOMOTIVE_ETHERNET_BUS = 20;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMOTIVE_ETHERNET_BUS__ID = BUS__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMOTIVE_ETHERNET_BUS__ENTITY_NAME = BUS__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Baudrate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMOTIVE_ETHERNET_BUS__BAUDRATE = BUS__BAUDRATE;

	/**
	 * The feature id for the '<em><b>Current Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMOTIVE_ETHERNET_BUS__CURRENT_BUS_LOAD = BUS__CURRENT_BUS_LOAD;

	/**
	 * The feature id for the '<em><b>Max Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMOTIVE_ETHERNET_BUS__MAX_BUS_LOAD = BUS__MAX_BUS_LOAD;

	/**
	 * The feature id for the '<em><b>Attached Nodes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMOTIVE_ETHERNET_BUS__ATTACHED_NODES = BUS__ATTACHED_NODES;

	/**
	 * The feature id for the '<em><b>Security Zone</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMOTIVE_ETHERNET_BUS__SECURITY_ZONE = BUS__SECURITY_ZONE;

	/**
	 * The number of structural features of the '<em>Automotive Ethernet Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMOTIVE_ETHERNET_BUS_FEATURE_COUNT = BUS_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Automotive Ethernet Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOMOTIVE_ETHERNET_BUS_OPERATION_COUNT = BUS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.GatewayImpl <em>Gateway</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.GatewayImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getGateway()
	 * @generated
	 */
	int GATEWAY = 21;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Connected Buses</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY__CONNECTED_BUSES = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Routed Paths</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY__ROUTED_PATHS = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Forwarding Latency Ms</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY__FORWARDING_LATENCY_MS = ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Gateway</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Gateway</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PortImpl <em>Port</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PortImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getPort()
	 * @generated
	 */
	int PORT = 22;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Node</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT__NODE = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Bus</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT__BUS = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Port</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Port</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl <em>Signal</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getSignal()
	 * @generated
	 */
	int SIGNAL = 23;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Payload Bytes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__PAYLOAD_BYTES = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Cycle Time Ms</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__CYCLE_TIME_MS = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Asil</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__ASIL = ENTITY_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Cal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__CAL = ENTITY_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Authentic</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__AUTHENTIC = ENTITY_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Confidential</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__CONFIDENTIAL = ENTITY_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Max Latency Ms</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__MAX_LATENCY_MS = ENTITY_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>Carried By</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__CARRIED_BY = ENTITY_FEATURE_COUNT + 7;

	/**
	 * The feature id for the '<em><b>Sender Port</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__SENDER_PORT = ENTITY_FEATURE_COUNT + 8;

	/**
	 * The feature id for the '<em><b>Receiver Ports</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__RECEIVER_PORTS = ENTITY_FEATURE_COUNT + 9;

	/**
	 * The feature id for the '<em><b>Path</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL__PATH = ENTITY_FEATURE_COUNT + 10;

	/**
	 * The number of structural features of the '<em>Signal</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 11;

	/**
	 * The number of operations of the '<em>Signal</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalPathImpl <em>Signal Path</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalPathImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getSignalPath()
	 * @generated
	 */
	int SIGNAL_PATH = 24;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_PATH__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_PATH__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Hops</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_PATH__HOPS = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Gateways</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_PATH__GATEWAYS = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Signal Path</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_PATH_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Signal Path</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_PATH_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HarnessSegmentImpl <em>Harness Segment</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HarnessSegmentImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getHarnessSegment()
	 * @generated
	 */
	int HARNESS_SEGMENT = 25;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_SEGMENT__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_SEGMENT__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Connector</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_SEGMENT__CONNECTOR = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Connects</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_SEGMENT__CONNECTS = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Harness Segment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_SEGMENT_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Harness Segment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_SEGMENT_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRailImpl <em>Power Rail</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRailImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getPowerRail()
	 * @generated
	 */
	int POWER_RAIL = 26;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_RAIL__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_RAIL__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Voltage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_RAIL__VOLTAGE = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Max Power Watts</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_RAIL__MAX_POWER_WATTS = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Fuse Rating Amps</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_RAIL__FUSE_RATING_AMPS = ENTITY_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Supplied Nodes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_RAIL__SUPPLIED_NODES = ENTITY_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Power Rail</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_RAIL_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Power Rail</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_RAIL_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceRepositoryImpl <em>Service Repository</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceRepositoryImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getServiceRepository()
	 * @generated
	 */
	int SERVICE_REPOSITORY = 27;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_REPOSITORY__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_REPOSITORY__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Services</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_REPOSITORY__SERVICES = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Instances</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_REPOSITORY__INSTANCES = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Service Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_REPOSITORY_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Service Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_REPOSITORY_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInterfaceImpl <em>Service Interface</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInterfaceImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getServiceInterface()
	 * @generated
	 */
	int SERVICE_INTERFACE = 28;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Service Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE__SERVICE_ID = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Major Version</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE__MAJOR_VERSION = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Minor Version</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE__MINOR_VERSION = ENTITY_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Operations</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE__OPERATIONS = ENTITY_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Service Interface</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Service Interface</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceOperationImpl <em>Service Operation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceOperationImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getServiceOperation()
	 * @generated
	 */
	int SERVICE_OPERATION = 29;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_OPERATION__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_OPERATION__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Kind</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_OPERATION__KIND = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Service Operation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_OPERATION_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Service Operation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_OPERATION_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInstanceImpl <em>Service Instance</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInstanceImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getServiceInstance()
	 * @generated
	 */
	int SERVICE_INSTANCE = 30;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INSTANCE__ID = ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INSTANCE__ENTITY_NAME = ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Service</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INSTANCE__SERVICE = ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Provider</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INSTANCE__PROVIDER = ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Consumers</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INSTANCE__CONSUMERS = ENTITY_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Bound To</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INSTANCE__BOUND_TO = ENTITY_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Binding</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INSTANCE__BINDING = ENTITY_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Service Instance</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INSTANCE_FEATURE_COUNT = ENTITY_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Service Instance</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INSTANCE_OPERATION_COUNT = ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel <em>Asil Level</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getAsilLevel()
	 * @generated
	 */
	int ASIL_LEVEL = 31;


	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel <em>Cal Level</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getCalLevel()
	 * @generated
	 */
	int CAL_LEVEL = 32;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceBinding <em>Service Binding</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceBinding
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getServiceBinding()
	 * @generated
	 */
	int SERVICE_BINDING = 33;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperationKind <em>Service Operation Kind</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperationKind
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getServiceOperationKind()
	 * @generated
	 */
	int SERVICE_OPERATION_KIND = 34;


	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Identifier <em>Identifier</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Identifier</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Identifier
	 * @generated
	 */
	EClass getIdentifier();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Identifier#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Identifier#getId()
	 * @see #getIdentifier()
	 * @generated
	 */
	EAttribute getIdentifier_Id();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.NamedElement <em>Named Element</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Named Element</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.NamedElement
	 * @generated
	 */
	EClass getNamedElement();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.NamedElement#getEntityName <em>Entity Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Entity Name</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.NamedElement#getEntityName()
	 * @see #getNamedElement()
	 * @generated
	 */
	EAttribute getNamedElement_EntityName();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Entity <em>Entity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Entity</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Entity
	 * @generated
	 */
	EClass getEntity();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture <em>EE Architecture</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>EE Architecture</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture
	 * @generated
	 */
	EClass getEEArchitecture();

	/**
	 * Returns the meta object for the containment reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getNodeRepository <em>Node Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Node Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getNodeRepository()
	 * @see #getEEArchitecture()
	 * @generated
	 */
	EReference getEEArchitecture_NodeRepository();

	/**
	 * Returns the meta object for the containment reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getBusRepository <em>Bus Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Bus Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getBusRepository()
	 * @see #getEEArchitecture()
	 * @generated
	 */
	EReference getEEArchitecture_BusRepository();

	/**
	 * Returns the meta object for the containment reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getGatewayRepository <em>Gateway Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Gateway Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getGatewayRepository()
	 * @see #getEEArchitecture()
	 * @generated
	 */
	EReference getEEArchitecture_GatewayRepository();

	/**
	 * Returns the meta object for the containment reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getSignalRepository <em>Signal Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Signal Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getSignalRepository()
	 * @see #getEEArchitecture()
	 * @generated
	 */
	EReference getEEArchitecture_SignalRepository();

	/**
	 * Returns the meta object for the containment reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getHarnessRepository <em>Harness Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Harness Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getHarnessRepository()
	 * @see #getEEArchitecture()
	 * @generated
	 */
	EReference getEEArchitecture_HarnessRepository();

	/**
	 * Returns the meta object for the containment reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getPowerRepository <em>Power Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Power Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getPowerRepository()
	 * @see #getEEArchitecture()
	 * @generated
	 */
	EReference getEEArchitecture_PowerRepository();

	/**
	 * Returns the meta object for the containment reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getServiceRepository <em>Service Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Service Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture#getServiceRepository()
	 * @see #getEEArchitecture()
	 * @generated
	 */
	EReference getEEArchitecture_ServiceRepository();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.NodeRepository <em>Node Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Node Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.NodeRepository
	 * @generated
	 */
	EClass getNodeRepository();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.NodeRepository#getNodes <em>Nodes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Nodes</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.NodeRepository#getNodes()
	 * @see #getNodeRepository()
	 * @generated
	 */
	EReference getNodeRepository_Nodes();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.BusRepository <em>Bus Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Bus Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.BusRepository
	 * @generated
	 */
	EClass getBusRepository();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.BusRepository#getBuses <em>Buses</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Buses</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.BusRepository#getBuses()
	 * @see #getBusRepository()
	 * @generated
	 */
	EReference getBusRepository_Buses();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.GatewayRepository <em>Gateway Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Gateway Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.GatewayRepository
	 * @generated
	 */
	EClass getGatewayRepository();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.GatewayRepository#getGateways <em>Gateways</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Gateways</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.GatewayRepository#getGateways()
	 * @see #getGatewayRepository()
	 * @generated
	 */
	EReference getGatewayRepository_Gateways();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.SignalRepository <em>Signal Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Signal Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.SignalRepository
	 * @generated
	 */
	EClass getSignalRepository();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.SignalRepository#getSignals <em>Signals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Signals</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.SignalRepository#getSignals()
	 * @see #getSignalRepository()
	 * @generated
	 */
	EReference getSignalRepository_Signals();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessRepository <em>Harness Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Harness Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessRepository
	 * @generated
	 */
	EClass getHarnessRepository();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessRepository#getSegments <em>Segments</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Segments</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessRepository#getSegments()
	 * @see #getHarnessRepository()
	 * @generated
	 */
	EReference getHarnessRepository_Segments();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRepository <em>Power Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Power Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRepository
	 * @generated
	 */
	EClass getPowerRepository();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRepository#getRails <em>Rails</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Rails</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRepository#getRails()
	 * @see #getPowerRepository()
	 * @generated
	 */
	EReference getPowerRepository_Rails();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode <em>Hw Node</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Hw Node</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode
	 * @generated
	 */
	EClass getHwNode();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode#getPorts <em>Ports</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ports</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode#getPorts()
	 * @see #getHwNode()
	 * @generated
	 */
	EReference getHwNode_Ports();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode#getAsil <em>Asil</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Asil</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode#getAsil()
	 * @see #getHwNode()
	 * @generated
	 */
	EAttribute getHwNode_Asil();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode#getPowerConsumptionWatts <em>Power Consumption Watts</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Power Consumption Watts</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode#getPowerConsumptionWatts()
	 * @see #getHwNode()
	 * @generated
	 */
	EAttribute getHwNode_PowerConsumptionWatts();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ECU <em>ECU</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>ECU</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ECU
	 * @generated
	 */
	EClass getECU();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ECU#getCpuCapacity <em>Cpu Capacity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cpu Capacity</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ECU#getCpuCapacity()
	 * @see #getECU()
	 * @generated
	 */
	EAttribute getECU_CpuCapacity();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ECU#getMemoryCapacity <em>Memory Capacity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Memory Capacity</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ECU#getMemoryCapacity()
	 * @see #getECU()
	 * @generated
	 */
	EAttribute getECU_MemoryCapacity();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.DCU <em>DCU</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>DCU</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.DCU
	 * @generated
	 */
	EClass getDCU();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.DCU#getDomain <em>Domain</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Domain</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.DCU#getDomain()
	 * @see #getDCU()
	 * @generated
	 */
	EAttribute getDCU_Domain();

	/**
	 * Returns the meta object for the reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.DCU#getManagedEcus <em>Managed Ecus</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Managed Ecus</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.DCU#getManagedEcus()
	 * @see #getDCU()
	 * @generated
	 */
	EReference getDCU_ManagedEcus();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor <em>Sensor</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Sensor</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor
	 * @generated
	 */
	EClass getSensor();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor#getSensorType <em>Sensor Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Sensor Type</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor#getSensorType()
	 * @see #getSensor()
	 * @generated
	 */
	EAttribute getSensor_SensorType();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor#getDataRateBitsPerSecond <em>Data Rate Bits Per Second</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Data Rate Bits Per Second</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor#getDataRateBitsPerSecond()
	 * @see #getSensor()
	 * @generated
	 */
	EAttribute getSensor_DataRateBitsPerSecond();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Actuator <em>Actuator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Actuator</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Actuator
	 * @generated
	 */
	EClass getActuator();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Actuator#getActuatorType <em>Actuator Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Actuator Type</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Actuator#getActuatorType()
	 * @see #getActuator()
	 * @generated
	 */
	EAttribute getActuator_ActuatorType();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus <em>Bus</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Bus</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Bus
	 * @generated
	 */
	EClass getBus();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getBaudrate <em>Baudrate</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Baudrate</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getBaudrate()
	 * @see #getBus()
	 * @generated
	 */
	EAttribute getBus_Baudrate();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getCurrentBusLoad <em>Current Bus Load</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Current Bus Load</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getCurrentBusLoad()
	 * @see #getBus()
	 * @generated
	 */
	EAttribute getBus_CurrentBusLoad();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getMaxBusLoad <em>Max Bus Load</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Bus Load</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getMaxBusLoad()
	 * @see #getBus()
	 * @generated
	 */
	EAttribute getBus_MaxBusLoad();

	/**
	 * Returns the meta object for the reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getAttachedNodes <em>Attached Nodes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Attached Nodes</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getAttachedNodes()
	 * @see #getBus()
	 * @generated
	 */
	EReference getBus_AttachedNodes();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getSecurityZone <em>Security Zone</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Security Zone</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getSecurityZone()
	 * @see #getBus()
	 * @generated
	 */
	EAttribute getBus_SecurityZone();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.CanBus <em>Can Bus</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Can Bus</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.CanBus
	 * @generated
	 */
	EClass getCanBus();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.CanFdBus <em>Can Fd Bus</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Can Fd Bus</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.CanFdBus
	 * @generated
	 */
	EClass getCanFdBus();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.FlexRayBus <em>Flex Ray Bus</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Flex Ray Bus</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.FlexRayBus
	 * @generated
	 */
	EClass getFlexRayBus();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.LinBus <em>Lin Bus</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Lin Bus</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.LinBus
	 * @generated
	 */
	EClass getLinBus();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.AutomotiveEthernetBus <em>Automotive Ethernet Bus</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Automotive Ethernet Bus</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.AutomotiveEthernetBus
	 * @generated
	 */
	EClass getAutomotiveEthernetBus();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway <em>Gateway</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Gateway</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway
	 * @generated
	 */
	EClass getGateway();

	/**
	 * Returns the meta object for the reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway#getConnectedBuses <em>Connected Buses</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Connected Buses</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway#getConnectedBuses()
	 * @see #getGateway()
	 * @generated
	 */
	EReference getGateway_ConnectedBuses();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway#getRoutedPaths <em>Routed Paths</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Routed Paths</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway#getRoutedPaths()
	 * @see #getGateway()
	 * @generated
	 */
	EReference getGateway_RoutedPaths();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway#getForwardingLatencyMs <em>Forwarding Latency Ms</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Forwarding Latency Ms</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway#getForwardingLatencyMs()
	 * @see #getGateway()
	 * @generated
	 */
	EAttribute getGateway_ForwardingLatencyMs();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Port <em>Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Port</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Port
	 * @generated
	 */
	EClass getPort();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Port#getNode <em>Node</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Node</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Port#getNode()
	 * @see #getPort()
	 * @generated
	 */
	EReference getPort_Node();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Port#getBus <em>Bus</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Bus</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Port#getBus()
	 * @see #getPort()
	 * @generated
	 */
	EReference getPort_Bus();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal <em>Signal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Signal</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Signal
	 * @generated
	 */
	EClass getSignal();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getPayloadBytes <em>Payload Bytes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Payload Bytes</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getPayloadBytes()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_PayloadBytes();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getCycleTimeMs <em>Cycle Time Ms</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cycle Time Ms</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getCycleTimeMs()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_CycleTimeMs();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getAsil <em>Asil</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Asil</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getAsil()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_Asil();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getCal <em>Cal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cal</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getCal()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_Cal();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#isAuthentic <em>Authentic</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Authentic</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#isAuthentic()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_Authentic();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#isConfidential <em>Confidential</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Confidential</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#isConfidential()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_Confidential();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getMaxLatencyMs <em>Max Latency Ms</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Latency Ms</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getMaxLatencyMs()
	 * @see #getSignal()
	 * @generated
	 */
	EAttribute getSignal_MaxLatencyMs();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getCarriedBy <em>Carried By</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Carried By</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getCarriedBy()
	 * @see #getSignal()
	 * @generated
	 */
	EReference getSignal_CarriedBy();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getSenderPort <em>Sender Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Sender Port</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getSenderPort()
	 * @see #getSignal()
	 * @generated
	 */
	EReference getSignal_SenderPort();

	/**
	 * Returns the meta object for the reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getReceiverPorts <em>Receiver Ports</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Receiver Ports</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getReceiverPorts()
	 * @see #getSignal()
	 * @generated
	 */
	EReference getSignal_ReceiverPorts();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getPath <em>Path</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Path</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getPath()
	 * @see #getSignal()
	 * @generated
	 */
	EReference getSignal_Path();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath <em>Signal Path</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Signal Path</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath
	 * @generated
	 */
	EClass getSignalPath();

	/**
	 * Returns the meta object for the reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath#getHops <em>Hops</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Hops</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath#getHops()
	 * @see #getSignalPath()
	 * @generated
	 */
	EReference getSignalPath_Hops();

	/**
	 * Returns the meta object for the reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath#getGateways <em>Gateways</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Gateways</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath#getGateways()
	 * @see #getSignalPath()
	 * @generated
	 */
	EReference getSignalPath_Gateways();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessSegment <em>Harness Segment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Harness Segment</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessSegment
	 * @generated
	 */
	EClass getHarnessSegment();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessSegment#getConnector <em>Connector</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Connector</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessSegment#getConnector()
	 * @see #getHarnessSegment()
	 * @generated
	 */
	EAttribute getHarnessSegment_Connector();

	/**
	 * Returns the meta object for the reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessSegment#getConnects <em>Connects</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Connects</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessSegment#getConnects()
	 * @see #getHarnessSegment()
	 * @generated
	 */
	EReference getHarnessSegment_Connects();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail <em>Power Rail</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Power Rail</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail
	 * @generated
	 */
	EClass getPowerRail();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getVoltage <em>Voltage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Voltage</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getVoltage()
	 * @see #getPowerRail()
	 * @generated
	 */
	EAttribute getPowerRail_Voltage();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getMaxPowerWatts <em>Max Power Watts</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Power Watts</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getMaxPowerWatts()
	 * @see #getPowerRail()
	 * @generated
	 */
	EAttribute getPowerRail_MaxPowerWatts();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getFuseRatingAmps <em>Fuse Rating Amps</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Fuse Rating Amps</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getFuseRatingAmps()
	 * @see #getPowerRail()
	 * @generated
	 */
	EAttribute getPowerRail_FuseRatingAmps();

	/**
	 * Returns the meta object for the reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getSuppliedNodes <em>Supplied Nodes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Supplied Nodes</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getSuppliedNodes()
	 * @see #getPowerRail()
	 * @generated
	 */
	EReference getPowerRail_SuppliedNodes();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceRepository <em>Service Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Service Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceRepository
	 * @generated
	 */
	EClass getServiceRepository();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceRepository#getServices <em>Services</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Services</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceRepository#getServices()
	 * @see #getServiceRepository()
	 * @generated
	 */
	EReference getServiceRepository_Services();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceRepository#getInstances <em>Instances</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Instances</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceRepository#getInstances()
	 * @see #getServiceRepository()
	 * @generated
	 */
	EReference getServiceRepository_Instances();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface <em>Service Interface</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Service Interface</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface
	 * @generated
	 */
	EClass getServiceInterface();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getServiceId <em>Service Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Service Id</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getServiceId()
	 * @see #getServiceInterface()
	 * @generated
	 */
	EAttribute getServiceInterface_ServiceId();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getMajorVersion <em>Major Version</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Major Version</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getMajorVersion()
	 * @see #getServiceInterface()
	 * @generated
	 */
	EAttribute getServiceInterface_MajorVersion();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getMinorVersion <em>Minor Version</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Minor Version</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getMinorVersion()
	 * @see #getServiceInterface()
	 * @generated
	 */
	EAttribute getServiceInterface_MinorVersion();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getOperations <em>Operations</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Operations</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface#getOperations()
	 * @see #getServiceInterface()
	 * @generated
	 */
	EReference getServiceInterface_Operations();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperation <em>Service Operation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Service Operation</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperation
	 * @generated
	 */
	EClass getServiceOperation();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperation#getKind <em>Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Kind</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperation#getKind()
	 * @see #getServiceOperation()
	 * @generated
	 */
	EAttribute getServiceOperation_Kind();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance <em>Service Instance</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Service Instance</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance
	 * @generated
	 */
	EClass getServiceInstance();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getService <em>Service</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Service</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getService()
	 * @see #getServiceInstance()
	 * @generated
	 */
	EReference getServiceInstance_Service();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getProvider <em>Provider</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Provider</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getProvider()
	 * @see #getServiceInstance()
	 * @generated
	 */
	EReference getServiceInstance_Provider();

	/**
	 * Returns the meta object for the reference list '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getConsumers <em>Consumers</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Consumers</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getConsumers()
	 * @see #getServiceInstance()
	 * @generated
	 */
	EReference getServiceInstance_Consumers();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getBoundTo <em>Bound To</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Bound To</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getBoundTo()
	 * @see #getServiceInstance()
	 * @generated
	 */
	EReference getServiceInstance_BoundTo();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getBinding <em>Binding</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Binding</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance#getBinding()
	 * @see #getServiceInstance()
	 * @generated
	 */
	EAttribute getServiceInstance_Binding();

	/**
	 * Returns the meta object for enum '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel <em>Asil Level</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Asil Level</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel
	 * @generated
	 */
	EEnum getAsilLevel();

	/**
	 * Returns the meta object for enum '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel <em>Cal Level</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Cal Level</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel
	 * @generated
	 */
	EEnum getCalLevel();

	/**
	 * Returns the meta object for enum '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceBinding <em>Service Binding</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Service Binding</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceBinding
	 * @generated
	 */
	EEnum getServiceBinding();

	/**
	 * Returns the meta object for enum '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperationKind <em>Service Operation Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Service Operation Kind</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperationKind
	 * @generated
	 */
	EEnum getServiceOperationKind();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	HardwareFactory getHardwareFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.IdentifierImpl <em>Identifier</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.IdentifierImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getIdentifier()
		 * @generated
		 */
		EClass IDENTIFIER = eINSTANCE.getIdentifier();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute IDENTIFIER__ID = eINSTANCE.getIdentifier_Id();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.NamedElementImpl <em>Named Element</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.NamedElementImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getNamedElement()
		 * @generated
		 */
		EClass NAMED_ELEMENT = eINSTANCE.getNamedElement();

		/**
		 * The meta object literal for the '<em><b>Entity Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NAMED_ELEMENT__ENTITY_NAME = eINSTANCE.getNamedElement_EntityName();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EntityImpl <em>Entity</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EntityImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getEntity()
		 * @generated
		 */
		EClass ENTITY = eINSTANCE.getEntity();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EEArchitectureImpl <em>EE Architecture</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EEArchitectureImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getEEArchitecture()
		 * @generated
		 */
		EClass EE_ARCHITECTURE = eINSTANCE.getEEArchitecture();

		/**
		 * The meta object literal for the '<em><b>Node Repository</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EE_ARCHITECTURE__NODE_REPOSITORY = eINSTANCE.getEEArchitecture_NodeRepository();

		/**
		 * The meta object literal for the '<em><b>Bus Repository</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EE_ARCHITECTURE__BUS_REPOSITORY = eINSTANCE.getEEArchitecture_BusRepository();

		/**
		 * The meta object literal for the '<em><b>Gateway Repository</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EE_ARCHITECTURE__GATEWAY_REPOSITORY = eINSTANCE.getEEArchitecture_GatewayRepository();

		/**
		 * The meta object literal for the '<em><b>Signal Repository</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EE_ARCHITECTURE__SIGNAL_REPOSITORY = eINSTANCE.getEEArchitecture_SignalRepository();

		/**
		 * The meta object literal for the '<em><b>Harness Repository</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EE_ARCHITECTURE__HARNESS_REPOSITORY = eINSTANCE.getEEArchitecture_HarnessRepository();

		/**
		 * The meta object literal for the '<em><b>Power Repository</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EE_ARCHITECTURE__POWER_REPOSITORY = eINSTANCE.getEEArchitecture_PowerRepository();

		/**
		 * The meta object literal for the '<em><b>Service Repository</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EE_ARCHITECTURE__SERVICE_REPOSITORY = eINSTANCE.getEEArchitecture_ServiceRepository();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.NodeRepositoryImpl <em>Node Repository</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.NodeRepositoryImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getNodeRepository()
		 * @generated
		 */
		EClass NODE_REPOSITORY = eINSTANCE.getNodeRepository();

		/**
		 * The meta object literal for the '<em><b>Nodes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NODE_REPOSITORY__NODES = eINSTANCE.getNodeRepository_Nodes();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusRepositoryImpl <em>Bus Repository</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusRepositoryImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getBusRepository()
		 * @generated
		 */
		EClass BUS_REPOSITORY = eINSTANCE.getBusRepository();

		/**
		 * The meta object literal for the '<em><b>Buses</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference BUS_REPOSITORY__BUSES = eINSTANCE.getBusRepository_Buses();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.GatewayRepositoryImpl <em>Gateway Repository</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.GatewayRepositoryImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getGatewayRepository()
		 * @generated
		 */
		EClass GATEWAY_REPOSITORY = eINSTANCE.getGatewayRepository();

		/**
		 * The meta object literal for the '<em><b>Gateways</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GATEWAY_REPOSITORY__GATEWAYS = eINSTANCE.getGatewayRepository_Gateways();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalRepositoryImpl <em>Signal Repository</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalRepositoryImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getSignalRepository()
		 * @generated
		 */
		EClass SIGNAL_REPOSITORY = eINSTANCE.getSignalRepository();

		/**
		 * The meta object literal for the '<em><b>Signals</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNAL_REPOSITORY__SIGNALS = eINSTANCE.getSignalRepository_Signals();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HarnessRepositoryImpl <em>Harness Repository</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HarnessRepositoryImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getHarnessRepository()
		 * @generated
		 */
		EClass HARNESS_REPOSITORY = eINSTANCE.getHarnessRepository();

		/**
		 * The meta object literal for the '<em><b>Segments</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference HARNESS_REPOSITORY__SEGMENTS = eINSTANCE.getHarnessRepository_Segments();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRepositoryImpl <em>Power Repository</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRepositoryImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getPowerRepository()
		 * @generated
		 */
		EClass POWER_REPOSITORY = eINSTANCE.getPowerRepository();

		/**
		 * The meta object literal for the '<em><b>Rails</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference POWER_REPOSITORY__RAILS = eINSTANCE.getPowerRepository_Rails();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HwNodeImpl <em>Hw Node</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HwNodeImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getHwNode()
		 * @generated
		 */
		EClass HW_NODE = eINSTANCE.getHwNode();

		/**
		 * The meta object literal for the '<em><b>Ports</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference HW_NODE__PORTS = eINSTANCE.getHwNode_Ports();

		/**
		 * The meta object literal for the '<em><b>Asil</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HW_NODE__ASIL = eINSTANCE.getHwNode_Asil();

		/**
		 * The meta object literal for the '<em><b>Power Consumption Watts</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HW_NODE__POWER_CONSUMPTION_WATTS = eINSTANCE.getHwNode_PowerConsumptionWatts();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ECUImpl <em>ECU</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ECUImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getECU()
		 * @generated
		 */
		EClass ECU = eINSTANCE.getECU();

		/**
		 * The meta object literal for the '<em><b>Cpu Capacity</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ECU__CPU_CAPACITY = eINSTANCE.getECU_CpuCapacity();

		/**
		 * The meta object literal for the '<em><b>Memory Capacity</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ECU__MEMORY_CAPACITY = eINSTANCE.getECU_MemoryCapacity();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.DCUImpl <em>DCU</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.DCUImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getDCU()
		 * @generated
		 */
		EClass DCU = eINSTANCE.getDCU();

		/**
		 * The meta object literal for the '<em><b>Domain</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCU__DOMAIN = eINSTANCE.getDCU_Domain();

		/**
		 * The meta object literal for the '<em><b>Managed Ecus</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference DCU__MANAGED_ECUS = eINSTANCE.getDCU_ManagedEcus();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SensorImpl <em>Sensor</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SensorImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getSensor()
		 * @generated
		 */
		EClass SENSOR = eINSTANCE.getSensor();

		/**
		 * The meta object literal for the '<em><b>Sensor Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SENSOR__SENSOR_TYPE = eINSTANCE.getSensor_SensorType();

		/**
		 * The meta object literal for the '<em><b>Data Rate Bits Per Second</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SENSOR__DATA_RATE_BITS_PER_SECOND = eINSTANCE.getSensor_DataRateBitsPerSecond();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ActuatorImpl <em>Actuator</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ActuatorImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getActuator()
		 * @generated
		 */
		EClass ACTUATOR = eINSTANCE.getActuator();

		/**
		 * The meta object literal for the '<em><b>Actuator Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ACTUATOR__ACTUATOR_TYPE = eINSTANCE.getActuator_ActuatorType();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusImpl <em>Bus</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getBus()
		 * @generated
		 */
		EClass BUS = eINSTANCE.getBus();

		/**
		 * The meta object literal for the '<em><b>Baudrate</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BUS__BAUDRATE = eINSTANCE.getBus_Baudrate();

		/**
		 * The meta object literal for the '<em><b>Current Bus Load</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BUS__CURRENT_BUS_LOAD = eINSTANCE.getBus_CurrentBusLoad();

		/**
		 * The meta object literal for the '<em><b>Max Bus Load</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BUS__MAX_BUS_LOAD = eINSTANCE.getBus_MaxBusLoad();

		/**
		 * The meta object literal for the '<em><b>Attached Nodes</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference BUS__ATTACHED_NODES = eINSTANCE.getBus_AttachedNodes();

		/**
		 * The meta object literal for the '<em><b>Security Zone</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BUS__SECURITY_ZONE = eINSTANCE.getBus_SecurityZone();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.CanBusImpl <em>Can Bus</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.CanBusImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getCanBus()
		 * @generated
		 */
		EClass CAN_BUS = eINSTANCE.getCanBus();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.CanFdBusImpl <em>Can Fd Bus</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.CanFdBusImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getCanFdBus()
		 * @generated
		 */
		EClass CAN_FD_BUS = eINSTANCE.getCanFdBus();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.FlexRayBusImpl <em>Flex Ray Bus</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.FlexRayBusImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getFlexRayBus()
		 * @generated
		 */
		EClass FLEX_RAY_BUS = eINSTANCE.getFlexRayBus();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.LinBusImpl <em>Lin Bus</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.LinBusImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getLinBus()
		 * @generated
		 */
		EClass LIN_BUS = eINSTANCE.getLinBus();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.AutomotiveEthernetBusImpl <em>Automotive Ethernet Bus</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.AutomotiveEthernetBusImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getAutomotiveEthernetBus()
		 * @generated
		 */
		EClass AUTOMOTIVE_ETHERNET_BUS = eINSTANCE.getAutomotiveEthernetBus();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.GatewayImpl <em>Gateway</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.GatewayImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getGateway()
		 * @generated
		 */
		EClass GATEWAY = eINSTANCE.getGateway();

		/**
		 * The meta object literal for the '<em><b>Connected Buses</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GATEWAY__CONNECTED_BUSES = eINSTANCE.getGateway_ConnectedBuses();

		/**
		 * The meta object literal for the '<em><b>Routed Paths</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GATEWAY__ROUTED_PATHS = eINSTANCE.getGateway_RoutedPaths();

		/**
		 * The meta object literal for the '<em><b>Forwarding Latency Ms</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GATEWAY__FORWARDING_LATENCY_MS = eINSTANCE.getGateway_ForwardingLatencyMs();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PortImpl <em>Port</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PortImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getPort()
		 * @generated
		 */
		EClass PORT = eINSTANCE.getPort();

		/**
		 * The meta object literal for the '<em><b>Node</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PORT__NODE = eINSTANCE.getPort_Node();

		/**
		 * The meta object literal for the '<em><b>Bus</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PORT__BUS = eINSTANCE.getPort_Bus();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl <em>Signal</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getSignal()
		 * @generated
		 */
		EClass SIGNAL = eINSTANCE.getSignal();

		/**
		 * The meta object literal for the '<em><b>Payload Bytes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__PAYLOAD_BYTES = eINSTANCE.getSignal_PayloadBytes();

		/**
		 * The meta object literal for the '<em><b>Cycle Time Ms</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__CYCLE_TIME_MS = eINSTANCE.getSignal_CycleTimeMs();

		/**
		 * The meta object literal for the '<em><b>Asil</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__ASIL = eINSTANCE.getSignal_Asil();

		/**
		 * The meta object literal for the '<em><b>Cal</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__CAL = eINSTANCE.getSignal_Cal();

		/**
		 * The meta object literal for the '<em><b>Authentic</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__AUTHENTIC = eINSTANCE.getSignal_Authentic();

		/**
		 * The meta object literal for the '<em><b>Confidential</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__CONFIDENTIAL = eINSTANCE.getSignal_Confidential();

		/**
		 * The meta object literal for the '<em><b>Max Latency Ms</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SIGNAL__MAX_LATENCY_MS = eINSTANCE.getSignal_MaxLatencyMs();

		/**
		 * The meta object literal for the '<em><b>Carried By</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNAL__CARRIED_BY = eINSTANCE.getSignal_CarriedBy();

		/**
		 * The meta object literal for the '<em><b>Sender Port</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNAL__SENDER_PORT = eINSTANCE.getSignal_SenderPort();

		/**
		 * The meta object literal for the '<em><b>Receiver Ports</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNAL__RECEIVER_PORTS = eINSTANCE.getSignal_ReceiverPorts();

		/**
		 * The meta object literal for the '<em><b>Path</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNAL__PATH = eINSTANCE.getSignal_Path();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalPathImpl <em>Signal Path</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalPathImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getSignalPath()
		 * @generated
		 */
		EClass SIGNAL_PATH = eINSTANCE.getSignalPath();

		/**
		 * The meta object literal for the '<em><b>Hops</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNAL_PATH__HOPS = eINSTANCE.getSignalPath_Hops();

		/**
		 * The meta object literal for the '<em><b>Gateways</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNAL_PATH__GATEWAYS = eINSTANCE.getSignalPath_Gateways();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HarnessSegmentImpl <em>Harness Segment</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HarnessSegmentImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getHarnessSegment()
		 * @generated
		 */
		EClass HARNESS_SEGMENT = eINSTANCE.getHarnessSegment();

		/**
		 * The meta object literal for the '<em><b>Connector</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HARNESS_SEGMENT__CONNECTOR = eINSTANCE.getHarnessSegment_Connector();

		/**
		 * The meta object literal for the '<em><b>Connects</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference HARNESS_SEGMENT__CONNECTS = eINSTANCE.getHarnessSegment_Connects();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRailImpl <em>Power Rail</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRailImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getPowerRail()
		 * @generated
		 */
		EClass POWER_RAIL = eINSTANCE.getPowerRail();

		/**
		 * The meta object literal for the '<em><b>Voltage</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute POWER_RAIL__VOLTAGE = eINSTANCE.getPowerRail_Voltage();

		/**
		 * The meta object literal for the '<em><b>Max Power Watts</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute POWER_RAIL__MAX_POWER_WATTS = eINSTANCE.getPowerRail_MaxPowerWatts();

		/**
		 * The meta object literal for the '<em><b>Fuse Rating Amps</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute POWER_RAIL__FUSE_RATING_AMPS = eINSTANCE.getPowerRail_FuseRatingAmps();

		/**
		 * The meta object literal for the '<em><b>Supplied Nodes</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference POWER_RAIL__SUPPLIED_NODES = eINSTANCE.getPowerRail_SuppliedNodes();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceRepositoryImpl <em>Service Repository</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceRepositoryImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getServiceRepository()
		 * @generated
		 */
		EClass SERVICE_REPOSITORY = eINSTANCE.getServiceRepository();

		/**
		 * The meta object literal for the '<em><b>Services</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SERVICE_REPOSITORY__SERVICES = eINSTANCE.getServiceRepository_Services();

		/**
		 * The meta object literal for the '<em><b>Instances</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SERVICE_REPOSITORY__INSTANCES = eINSTANCE.getServiceRepository_Instances();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInterfaceImpl <em>Service Interface</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInterfaceImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getServiceInterface()
		 * @generated
		 */
		EClass SERVICE_INTERFACE = eINSTANCE.getServiceInterface();

		/**
		 * The meta object literal for the '<em><b>Service Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SERVICE_INTERFACE__SERVICE_ID = eINSTANCE.getServiceInterface_ServiceId();

		/**
		 * The meta object literal for the '<em><b>Major Version</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SERVICE_INTERFACE__MAJOR_VERSION = eINSTANCE.getServiceInterface_MajorVersion();

		/**
		 * The meta object literal for the '<em><b>Minor Version</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SERVICE_INTERFACE__MINOR_VERSION = eINSTANCE.getServiceInterface_MinorVersion();

		/**
		 * The meta object literal for the '<em><b>Operations</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SERVICE_INTERFACE__OPERATIONS = eINSTANCE.getServiceInterface_Operations();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceOperationImpl <em>Service Operation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceOperationImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getServiceOperation()
		 * @generated
		 */
		EClass SERVICE_OPERATION = eINSTANCE.getServiceOperation();

		/**
		 * The meta object literal for the '<em><b>Kind</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SERVICE_OPERATION__KIND = eINSTANCE.getServiceOperation_Kind();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInstanceImpl <em>Service Instance</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInstanceImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getServiceInstance()
		 * @generated
		 */
		EClass SERVICE_INSTANCE = eINSTANCE.getServiceInstance();

		/**
		 * The meta object literal for the '<em><b>Service</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SERVICE_INSTANCE__SERVICE = eINSTANCE.getServiceInstance_Service();

		/**
		 * The meta object literal for the '<em><b>Provider</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SERVICE_INSTANCE__PROVIDER = eINSTANCE.getServiceInstance_Provider();

		/**
		 * The meta object literal for the '<em><b>Consumers</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SERVICE_INSTANCE__CONSUMERS = eINSTANCE.getServiceInstance_Consumers();

		/**
		 * The meta object literal for the '<em><b>Bound To</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SERVICE_INSTANCE__BOUND_TO = eINSTANCE.getServiceInstance_BoundTo();

		/**
		 * The meta object literal for the '<em><b>Binding</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SERVICE_INSTANCE__BINDING = eINSTANCE.getServiceInstance_Binding();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel <em>Asil Level</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getAsilLevel()
		 * @generated
		 */
		EEnum ASIL_LEVEL = eINSTANCE.getAsilLevel();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel <em>Cal Level</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getCalLevel()
		 * @generated
		 */
		EEnum CAL_LEVEL = eINSTANCE.getCalLevel();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceBinding <em>Service Binding</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceBinding
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getServiceBinding()
		 * @generated
		 */
		EEnum SERVICE_BINDING = eINSTANCE.getServiceBinding();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperationKind <em>Service Operation Kind</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceOperationKind
		 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HardwarePackageImpl#getServiceOperationKind()
		 * @generated
		 */
		EEnum SERVICE_OPERATION_KIND = eINSTANCE.getServiceOperationKind();

	}

} //HardwarePackage
