/**
 */
package edu.kit.ipd.sdq.kamp4as.model.deployment;

import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;

import org.eclipse.emf.ecore.EClass;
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
 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentFactory
 * @model kind="package"
 * @generated
 */
public interface DeploymentPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "deployment";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://sdq.ipd.kit.edu/kamp4as/deployment/1.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "asdep";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	DeploymentPackage eINSTANCE = edu.kit.ipd.sdq.kamp4as.model.deployment.impl.DeploymentPackageImpl.init();

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ASDeploymentImpl <em>AS Deployment</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ASDeploymentImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.DeploymentPackageImpl#getASDeployment()
	 * @generated
	 */
	int AS_DEPLOYMENT = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_DEPLOYMENT__ID = HardwarePackage.ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_DEPLOYMENT__ENTITY_NAME = HardwarePackage.ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Allocations</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_DEPLOYMENT__ALLOCATIONS = HardwarePackage.ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Signal Mappings</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_DEPLOYMENT__SIGNAL_MAPPINGS = HardwarePackage.ENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Service Mappings</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_DEPLOYMENT__SERVICE_MAPPINGS = HardwarePackage.ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>AS Deployment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_DEPLOYMENT_FEATURE_COUNT = HardwarePackage.ENTITY_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>AS Deployment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_DEPLOYMENT_OPERATION_COUNT = HardwarePackage.ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.AllocationEntryImpl <em>Allocation Entry</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.AllocationEntryImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.DeploymentPackageImpl#getAllocationEntry()
	 * @generated
	 */
	int ALLOCATION_ENTRY = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALLOCATION_ENTRY__ID = HardwarePackage.ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALLOCATION_ENTRY__ENTITY_NAME = HardwarePackage.ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Host</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALLOCATION_ENTRY__HOST = HardwarePackage.ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Assembly Context</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALLOCATION_ENTRY__ASSEMBLY_CONTEXT = HardwarePackage.ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Allocation Entry</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALLOCATION_ENTRY_FEATURE_COUNT = HardwarePackage.ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Allocation Entry</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALLOCATION_ENTRY_OPERATION_COUNT = HardwarePackage.ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.SignalMappingImpl <em>Signal Mapping</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.SignalMappingImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.DeploymentPackageImpl#getSignalMapping()
	 * @generated
	 */
	int SIGNAL_MAPPING = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_MAPPING__ID = HardwarePackage.ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_MAPPING__ENTITY_NAME = HardwarePackage.ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Signal</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_MAPPING__SIGNAL = HardwarePackage.ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Software Communication</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_MAPPING__SOFTWARE_COMMUNICATION = HardwarePackage.ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Signal Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_MAPPING_FEATURE_COUNT = HardwarePackage.ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Signal Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SIGNAL_MAPPING_OPERATION_COUNT = HardwarePackage.ENTITY_OPERATION_COUNT + 0;


	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ServiceMappingImpl <em>Service Mapping</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ServiceMappingImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.DeploymentPackageImpl#getServiceMapping()
	 * @generated
	 */
	int SERVICE_MAPPING = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_MAPPING__ID = HardwarePackage.ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_MAPPING__ENTITY_NAME = HardwarePackage.ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Service</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_MAPPING__SERVICE = HardwarePackage.ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Software Communication</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_MAPPING__SOFTWARE_COMMUNICATION = HardwarePackage.ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Service Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_MAPPING_FEATURE_COUNT = HardwarePackage.ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Service Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_MAPPING_OPERATION_COUNT = HardwarePackage.ENTITY_OPERATION_COUNT + 0;


	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment <em>AS Deployment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Deployment</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment
	 * @generated
	 */
	EClass getASDeployment();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment#getAllocations <em>Allocations</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Allocations</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment#getAllocations()
	 * @see #getASDeployment()
	 * @generated
	 */
	EReference getASDeployment_Allocations();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment#getSignalMappings <em>Signal Mappings</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Signal Mappings</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment#getSignalMappings()
	 * @see #getASDeployment()
	 * @generated
	 */
	EReference getASDeployment_SignalMappings();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment#getServiceMappings <em>Service Mappings</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Service Mappings</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment#getServiceMappings()
	 * @see #getASDeployment()
	 * @generated
	 */
	EReference getASDeployment_ServiceMappings();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry <em>Allocation Entry</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Allocation Entry</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry
	 * @generated
	 */
	EClass getAllocationEntry();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry#getHost <em>Host</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Host</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry#getHost()
	 * @see #getAllocationEntry()
	 * @generated
	 */
	EReference getAllocationEntry_Host();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry#getAssemblyContext <em>Assembly Context</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Assembly Context</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry#getAssemblyContext()
	 * @see #getAllocationEntry()
	 * @generated
	 */
	EReference getAllocationEntry_AssemblyContext();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping <em>Signal Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Signal Mapping</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping
	 * @generated
	 */
	EClass getSignalMapping();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping#getSignal <em>Signal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Signal</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping#getSignal()
	 * @see #getSignalMapping()
	 * @generated
	 */
	EReference getSignalMapping_Signal();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping#getSoftwareCommunication <em>Software Communication</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Software Communication</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping#getSoftwareCommunication()
	 * @see #getSignalMapping()
	 * @generated
	 */
	EReference getSignalMapping_SoftwareCommunication();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping <em>Service Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Service Mapping</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping
	 * @generated
	 */
	EClass getServiceMapping();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping#getService <em>Service</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Service</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping#getService()
	 * @see #getServiceMapping()
	 * @generated
	 */
	EReference getServiceMapping_Service();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping#getSoftwareCommunication <em>Software Communication</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Software Communication</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping#getSoftwareCommunication()
	 * @see #getServiceMapping()
	 * @generated
	 */
	EReference getServiceMapping_SoftwareCommunication();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	DeploymentFactory getDeploymentFactory();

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
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ASDeploymentImpl <em>AS Deployment</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ASDeploymentImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.DeploymentPackageImpl#getASDeployment()
		 * @generated
		 */
		EClass AS_DEPLOYMENT = eINSTANCE.getASDeployment();

		/**
		 * The meta object literal for the '<em><b>Allocations</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_DEPLOYMENT__ALLOCATIONS = eINSTANCE.getASDeployment_Allocations();

		/**
		 * The meta object literal for the '<em><b>Signal Mappings</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_DEPLOYMENT__SIGNAL_MAPPINGS = eINSTANCE.getASDeployment_SignalMappings();

		/**
		 * The meta object literal for the '<em><b>Service Mappings</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_DEPLOYMENT__SERVICE_MAPPINGS = eINSTANCE.getASDeployment_ServiceMappings();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.AllocationEntryImpl <em>Allocation Entry</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.AllocationEntryImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.DeploymentPackageImpl#getAllocationEntry()
		 * @generated
		 */
		EClass ALLOCATION_ENTRY = eINSTANCE.getAllocationEntry();

		/**
		 * The meta object literal for the '<em><b>Host</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ALLOCATION_ENTRY__HOST = eINSTANCE.getAllocationEntry_Host();

		/**
		 * The meta object literal for the '<em><b>Assembly Context</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ALLOCATION_ENTRY__ASSEMBLY_CONTEXT = eINSTANCE.getAllocationEntry_AssemblyContext();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.SignalMappingImpl <em>Signal Mapping</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.SignalMappingImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.DeploymentPackageImpl#getSignalMapping()
		 * @generated
		 */
		EClass SIGNAL_MAPPING = eINSTANCE.getSignalMapping();

		/**
		 * The meta object literal for the '<em><b>Signal</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNAL_MAPPING__SIGNAL = eINSTANCE.getSignalMapping_Signal();

		/**
		 * The meta object literal for the '<em><b>Software Communication</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SIGNAL_MAPPING__SOFTWARE_COMMUNICATION = eINSTANCE.getSignalMapping_SoftwareCommunication();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ServiceMappingImpl <em>Service Mapping</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ServiceMappingImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.deployment.impl.DeploymentPackageImpl#getServiceMapping()
		 * @generated
		 */
		EClass SERVICE_MAPPING = eINSTANCE.getServiceMapping();

		/**
		 * The meta object literal for the '<em><b>Service</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SERVICE_MAPPING__SERVICE = eINSTANCE.getServiceMapping_Service();

		/**
		 * The meta object literal for the '<em><b>Software Communication</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SERVICE_MAPPING__SOFTWARE_COMMUNICATION = eINSTANCE.getServiceMapping_SoftwareCommunication();

	}

} //DeploymentPackage
