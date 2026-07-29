/**
 */
package edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations;

import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;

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
 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsFactory
 * @model kind="package"
 * @generated
 */
public interface FieldofactivityannotationsPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "fieldofactivityannotations";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://sdq.ipd.kit.edu/kamp4as/fieldofactivity/1.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "asfoa";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	FieldofactivityannotationsPackage eINSTANCE = edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl.init();

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ASFieldOfActivityAnnotationRepositoryImpl <em>AS Field Of Activity Annotation Repository</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ASFieldOfActivityAnnotationRepositoryImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getASFieldOfActivityAnnotationRepository()
	 * @generated
	 */
	int AS_FIELD_OF_ACTIVITY_ANNOTATION_REPOSITORY = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_FIELD_OF_ACTIVITY_ANNOTATION_REPOSITORY__ID = HardwarePackage.ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_FIELD_OF_ACTIVITY_ANNOTATION_REPOSITORY__ENTITY_NAME = HardwarePackage.ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Annotations</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_FIELD_OF_ACTIVITY_ANNOTATION_REPOSITORY__ANNOTATIONS = HardwarePackage.ENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>AS Field Of Activity Annotation Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_FIELD_OF_ACTIVITY_ANNOTATION_REPOSITORY_FEATURE_COUNT = HardwarePackage.ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>AS Field Of Activity Annotation Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_FIELD_OF_ACTIVITY_ANNOTATION_REPOSITORY_OPERATION_COUNT = HardwarePackage.ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ElementActivityAnnotationImpl <em>Element Activity Annotation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ElementActivityAnnotationImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getElementActivityAnnotation()
	 * @generated
	 */
	int ELEMENT_ACTIVITY_ANNOTATION = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_ACTIVITY_ANNOTATION__ID = HardwarePackage.ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_ACTIVITY_ANNOTATION__ENTITY_NAME = HardwarePackage.ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Annotated Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_ACTIVITY_ANNOTATION__ANNOTATED_ELEMENT = HardwarePackage.ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Artifacts</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS = HardwarePackage.ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Element Activity Annotation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_ACTIVITY_ANNOTATION_FEATURE_COUNT = HardwarePackage.ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Element Activity Annotation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENT_ACTIVITY_ANNOTATION_OPERATION_COUNT = HardwarePackage.ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ActivityArtifactImpl <em>Activity Artifact</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ActivityArtifactImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getActivityArtifact()
	 * @generated
	 */
	int ACTIVITY_ARTIFACT = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTIVITY_ARTIFACT__ID = HardwarePackage.ENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTIVITY_ARTIFACT__ENTITY_NAME = HardwarePackage.ENTITY__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE = HardwarePackage.ENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTIVITY_ARTIFACT__TOOL_CHAIN = HardwarePackage.ENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Activity Artifact</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTIVITY_ARTIFACT_FEATURE_COUNT = HardwarePackage.ENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Activity Artifact</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTIVITY_ARTIFACT_OPERATION_COUNT = HardwarePackage.ENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FlashImageImpl <em>Flash Image</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FlashImageImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getFlashImage()
	 * @generated
	 */
	int FLASH_IMAGE = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLASH_IMAGE__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLASH_IMAGE__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLASH_IMAGE__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLASH_IMAGE__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Flash Image</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLASH_IMAGE_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Flash Image</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLASH_IMAGE_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.BusMatrixImpl <em>Bus Matrix</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.BusMatrixImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getBusMatrix()
	 * @generated
	 */
	int BUS_MATRIX = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_MATRIX__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_MATRIX__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_MATRIX__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_MATRIX__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Bus Matrix</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_MATRIX_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Bus Matrix</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BUS_MATRIX_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.GatewayConfigImpl <em>Gateway Config</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.GatewayConfigImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getGatewayConfig()
	 * @generated
	 */
	int GATEWAY_CONFIG = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_CONFIG__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_CONFIG__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_CONFIG__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_CONFIG__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Gateway Config</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_CONFIG_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Gateway Config</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GATEWAY_CONFIG_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.HarnessDrawingImpl <em>Harness Drawing</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.HarnessDrawingImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getHarnessDrawing()
	 * @generated
	 */
	int HARNESS_DRAWING = 6;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_DRAWING__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_DRAWING__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_DRAWING__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_DRAWING__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Harness Drawing</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_DRAWING_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Harness Drawing</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HARNESS_DRAWING_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.DiagnosticSpecImpl <em>Diagnostic Spec</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.DiagnosticSpecImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getDiagnosticSpec()
	 * @generated
	 */
	int DIAGNOSTIC_SPEC = 7;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIAGNOSTIC_SPEC__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIAGNOSTIC_SPEC__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIAGNOSTIC_SPEC__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIAGNOSTIC_SPEC__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Diagnostic Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIAGNOSTIC_SPEC_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Diagnostic Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIAGNOSTIC_SPEC_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.CalibrationImpl <em>Calibration</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.CalibrationImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getCalibration()
	 * @generated
	 */
	int CALIBRATION = 8;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALIBRATION__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALIBRATION__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALIBRATION__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALIBRATION__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Calibration</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALIBRATION_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Calibration</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALIBRATION_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ResidualBusSimulationImpl <em>Residual Bus Simulation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ResidualBusSimulationImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getResidualBusSimulation()
	 * @generated
	 */
	int RESIDUAL_BUS_SIMULATION = 9;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESIDUAL_BUS_SIMULATION__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESIDUAL_BUS_SIMULATION__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESIDUAL_BUS_SIMULATION__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESIDUAL_BUS_SIMULATION__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Residual Bus Simulation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESIDUAL_BUS_SIMULATION_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Residual Bus Simulation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESIDUAL_BUS_SIMULATION_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.HilSetupImpl <em>Hil Setup</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.HilSetupImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getHilSetup()
	 * @generated
	 */
	int HIL_SETUP = 10;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HIL_SETUP__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HIL_SETUP__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HIL_SETUP__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HIL_SETUP__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Hil Setup</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HIL_SETUP_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Hil Setup</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HIL_SETUP_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.TestCaseImpl <em>Test Case</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.TestCaseImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getTestCase()
	 * @generated
	 */
	int TEST_CASE = 11;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEST_CASE__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEST_CASE__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEST_CASE__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEST_CASE__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Test Case</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEST_CASE_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Test Case</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEST_CASE_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.PowerDistributionSchematicImpl <em>Power Distribution Schematic</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.PowerDistributionSchematicImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getPowerDistributionSchematic()
	 * @generated
	 */
	int POWER_DISTRIBUTION_SCHEMATIC = 12;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_DISTRIBUTION_SCHEMATIC__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_DISTRIBUTION_SCHEMATIC__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_DISTRIBUTION_SCHEMATIC__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_DISTRIBUTION_SCHEMATIC__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Power Distribution Schematic</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_DISTRIBUTION_SCHEMATIC_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Power Distribution Schematic</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POWER_DISTRIBUTION_SCHEMATIC_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.SafetyCaseImpl <em>Safety Case</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.SafetyCaseImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getSafetyCase()
	 * @generated
	 */
	int SAFETY_CASE = 13;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SAFETY_CASE__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SAFETY_CASE__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SAFETY_CASE__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SAFETY_CASE__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Safety Case</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SAFETY_CASE_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Safety Case</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SAFETY_CASE_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.SecurityCaseImpl <em>Security Case</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.SecurityCaseImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getSecurityCase()
	 * @generated
	 */
	int SECURITY_CASE = 14;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECURITY_CASE__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECURITY_CASE__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECURITY_CASE__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECURITY_CASE__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Security Case</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECURITY_CASE_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Security Case</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECURITY_CASE_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.KeyMaterialImpl <em>Key Material</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.KeyMaterialImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getKeyMaterial()
	 * @generated
	 */
	int KEY_MATERIAL = 15;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEY_MATERIAL__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEY_MATERIAL__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEY_MATERIAL__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEY_MATERIAL__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Key Material</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEY_MATERIAL_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Key Material</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEY_MATERIAL_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ServiceInterfaceDescriptionImpl <em>Service Interface Description</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ServiceInterfaceDescriptionImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getServiceInterfaceDescription()
	 * @generated
	 */
	int SERVICE_INTERFACE_DESCRIPTION = 16;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE_DESCRIPTION__ID = ACTIVITY_ARTIFACT__ID;

	/**
	 * The feature id for the '<em><b>Entity Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE_DESCRIPTION__ENTITY_NAME = ACTIVITY_ARTIFACT__ENTITY_NAME;

	/**
	 * The feature id for the '<em><b>Responsible Role</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE_DESCRIPTION__RESPONSIBLE_ROLE = ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE;

	/**
	 * The feature id for the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE_DESCRIPTION__TOOL_CHAIN = ACTIVITY_ARTIFACT__TOOL_CHAIN;

	/**
	 * The number of structural features of the '<em>Service Interface Description</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE_DESCRIPTION_FEATURE_COUNT = ACTIVITY_ARTIFACT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Service Interface Description</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_INTERFACE_DESCRIPTION_OPERATION_COUNT = ACTIVITY_ARTIFACT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASRole <em>AS Role</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASRole
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getASRole()
	 * @generated
	 */
	int AS_ROLE = 17;


	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASFieldOfActivityAnnotationRepository <em>AS Field Of Activity Annotation Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Field Of Activity Annotation Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASFieldOfActivityAnnotationRepository
	 * @generated
	 */
	EClass getASFieldOfActivityAnnotationRepository();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASFieldOfActivityAnnotationRepository#getAnnotations <em>Annotations</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Annotations</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASFieldOfActivityAnnotationRepository#getAnnotations()
	 * @see #getASFieldOfActivityAnnotationRepository()
	 * @generated
	 */
	EReference getASFieldOfActivityAnnotationRepository_Annotations();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation <em>Element Activity Annotation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Element Activity Annotation</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation
	 * @generated
	 */
	EClass getElementActivityAnnotation();

	/**
	 * Returns the meta object for the reference '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation#getAnnotatedElement <em>Annotated Element</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Annotated Element</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation#getAnnotatedElement()
	 * @see #getElementActivityAnnotation()
	 * @generated
	 */
	EReference getElementActivityAnnotation_AnnotatedElement();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation#getArtifacts <em>Artifacts</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Artifacts</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation#getArtifacts()
	 * @see #getElementActivityAnnotation()
	 * @generated
	 */
	EReference getElementActivityAnnotation_Artifacts();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact <em>Activity Artifact</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Activity Artifact</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact
	 * @generated
	 */
	EClass getActivityArtifact();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact#getResponsibleRole <em>Responsible Role</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Responsible Role</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact#getResponsibleRole()
	 * @see #getActivityArtifact()
	 * @generated
	 */
	EAttribute getActivityArtifact_ResponsibleRole();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact#getToolChain <em>Tool Chain</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Tool Chain</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact#getToolChain()
	 * @see #getActivityArtifact()
	 * @generated
	 */
	EAttribute getActivityArtifact_ToolChain();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FlashImage <em>Flash Image</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Flash Image</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FlashImage
	 * @generated
	 */
	EClass getFlashImage();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.BusMatrix <em>Bus Matrix</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Bus Matrix</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.BusMatrix
	 * @generated
	 */
	EClass getBusMatrix();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.GatewayConfig <em>Gateway Config</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Gateway Config</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.GatewayConfig
	 * @generated
	 */
	EClass getGatewayConfig();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.HarnessDrawing <em>Harness Drawing</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Harness Drawing</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.HarnessDrawing
	 * @generated
	 */
	EClass getHarnessDrawing();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.DiagnosticSpec <em>Diagnostic Spec</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Diagnostic Spec</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.DiagnosticSpec
	 * @generated
	 */
	EClass getDiagnosticSpec();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.Calibration <em>Calibration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Calibration</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.Calibration
	 * @generated
	 */
	EClass getCalibration();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ResidualBusSimulation <em>Residual Bus Simulation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Residual Bus Simulation</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ResidualBusSimulation
	 * @generated
	 */
	EClass getResidualBusSimulation();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.HilSetup <em>Hil Setup</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Hil Setup</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.HilSetup
	 * @generated
	 */
	EClass getHilSetup();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.TestCase <em>Test Case</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Test Case</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.TestCase
	 * @generated
	 */
	EClass getTestCase();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.PowerDistributionSchematic <em>Power Distribution Schematic</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Power Distribution Schematic</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.PowerDistributionSchematic
	 * @generated
	 */
	EClass getPowerDistributionSchematic();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.SafetyCase <em>Safety Case</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Safety Case</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.SafetyCase
	 * @generated
	 */
	EClass getSafetyCase();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.SecurityCase <em>Security Case</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Security Case</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.SecurityCase
	 * @generated
	 */
	EClass getSecurityCase();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.KeyMaterial <em>Key Material</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Key Material</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.KeyMaterial
	 * @generated
	 */
	EClass getKeyMaterial();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ServiceInterfaceDescription <em>Service Interface Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Service Interface Description</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ServiceInterfaceDescription
	 * @generated
	 */
	EClass getServiceInterfaceDescription();

	/**
	 * Returns the meta object for enum '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASRole <em>AS Role</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>AS Role</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASRole
	 * @generated
	 */
	EEnum getASRole();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	FieldofactivityannotationsFactory getFieldofactivityannotationsFactory();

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
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ASFieldOfActivityAnnotationRepositoryImpl <em>AS Field Of Activity Annotation Repository</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ASFieldOfActivityAnnotationRepositoryImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getASFieldOfActivityAnnotationRepository()
		 * @generated
		 */
		EClass AS_FIELD_OF_ACTIVITY_ANNOTATION_REPOSITORY = eINSTANCE.getASFieldOfActivityAnnotationRepository();

		/**
		 * The meta object literal for the '<em><b>Annotations</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_FIELD_OF_ACTIVITY_ANNOTATION_REPOSITORY__ANNOTATIONS = eINSTANCE.getASFieldOfActivityAnnotationRepository_Annotations();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ElementActivityAnnotationImpl <em>Element Activity Annotation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ElementActivityAnnotationImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getElementActivityAnnotation()
		 * @generated
		 */
		EClass ELEMENT_ACTIVITY_ANNOTATION = eINSTANCE.getElementActivityAnnotation();

		/**
		 * The meta object literal for the '<em><b>Annotated Element</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ELEMENT_ACTIVITY_ANNOTATION__ANNOTATED_ELEMENT = eINSTANCE.getElementActivityAnnotation_AnnotatedElement();

		/**
		 * The meta object literal for the '<em><b>Artifacts</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS = eINSTANCE.getElementActivityAnnotation_Artifacts();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ActivityArtifactImpl <em>Activity Artifact</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ActivityArtifactImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getActivityArtifact()
		 * @generated
		 */
		EClass ACTIVITY_ARTIFACT = eINSTANCE.getActivityArtifact();

		/**
		 * The meta object literal for the '<em><b>Responsible Role</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE = eINSTANCE.getActivityArtifact_ResponsibleRole();

		/**
		 * The meta object literal for the '<em><b>Tool Chain</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ACTIVITY_ARTIFACT__TOOL_CHAIN = eINSTANCE.getActivityArtifact_ToolChain();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FlashImageImpl <em>Flash Image</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FlashImageImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getFlashImage()
		 * @generated
		 */
		EClass FLASH_IMAGE = eINSTANCE.getFlashImage();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.BusMatrixImpl <em>Bus Matrix</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.BusMatrixImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getBusMatrix()
		 * @generated
		 */
		EClass BUS_MATRIX = eINSTANCE.getBusMatrix();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.GatewayConfigImpl <em>Gateway Config</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.GatewayConfigImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getGatewayConfig()
		 * @generated
		 */
		EClass GATEWAY_CONFIG = eINSTANCE.getGatewayConfig();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.HarnessDrawingImpl <em>Harness Drawing</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.HarnessDrawingImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getHarnessDrawing()
		 * @generated
		 */
		EClass HARNESS_DRAWING = eINSTANCE.getHarnessDrawing();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.DiagnosticSpecImpl <em>Diagnostic Spec</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.DiagnosticSpecImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getDiagnosticSpec()
		 * @generated
		 */
		EClass DIAGNOSTIC_SPEC = eINSTANCE.getDiagnosticSpec();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.CalibrationImpl <em>Calibration</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.CalibrationImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getCalibration()
		 * @generated
		 */
		EClass CALIBRATION = eINSTANCE.getCalibration();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ResidualBusSimulationImpl <em>Residual Bus Simulation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ResidualBusSimulationImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getResidualBusSimulation()
		 * @generated
		 */
		EClass RESIDUAL_BUS_SIMULATION = eINSTANCE.getResidualBusSimulation();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.HilSetupImpl <em>Hil Setup</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.HilSetupImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getHilSetup()
		 * @generated
		 */
		EClass HIL_SETUP = eINSTANCE.getHilSetup();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.TestCaseImpl <em>Test Case</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.TestCaseImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getTestCase()
		 * @generated
		 */
		EClass TEST_CASE = eINSTANCE.getTestCase();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.PowerDistributionSchematicImpl <em>Power Distribution Schematic</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.PowerDistributionSchematicImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getPowerDistributionSchematic()
		 * @generated
		 */
		EClass POWER_DISTRIBUTION_SCHEMATIC = eINSTANCE.getPowerDistributionSchematic();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.SafetyCaseImpl <em>Safety Case</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.SafetyCaseImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getSafetyCase()
		 * @generated
		 */
		EClass SAFETY_CASE = eINSTANCE.getSafetyCase();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.SecurityCaseImpl <em>Security Case</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.SecurityCaseImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getSecurityCase()
		 * @generated
		 */
		EClass SECURITY_CASE = eINSTANCE.getSecurityCase();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.KeyMaterialImpl <em>Key Material</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.KeyMaterialImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getKeyMaterial()
		 * @generated
		 */
		EClass KEY_MATERIAL = eINSTANCE.getKeyMaterial();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ServiceInterfaceDescriptionImpl <em>Service Interface Description</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ServiceInterfaceDescriptionImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getServiceInterfaceDescription()
		 * @generated
		 */
		EClass SERVICE_INTERFACE_DESCRIPTION = eINSTANCE.getServiceInterfaceDescription();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASRole <em>AS Role</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASRole
		 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.FieldofactivityannotationsPackageImpl#getASRole()
		 * @generated
		 */
		EEnum AS_ROLE = eINSTANCE.getASRole();

	}

} //FieldofactivityannotationsPackage
