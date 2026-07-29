/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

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
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksFactory
 * @model kind="package"
 * @generated
 */
public interface ModificationmarksPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "modificationmarks";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://sdq.ipd.kit.edu/KAMP4ASModificationmarks/1.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "asmm";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ModificationmarksPackage eINSTANCE = edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl.init();

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModificationRepositoryImpl <em>AS Modification Repository</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModificationRepositoryImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModificationRepository()
	 * @generated
	 */
	int AS_MODIFICATION_REPOSITORY = 0;

	/**
	 * The feature id for the '<em><b>Seed Modifications</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFICATION_REPOSITORY__SEED_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_REPOSITORY__SEED_MODIFICATIONS;

	/**
	 * The feature id for the '<em><b>Change Propagation Steps</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFICATION_REPOSITORY__CHANGE_PROPAGATION_STEPS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_REPOSITORY__CHANGE_PROPAGATION_STEPS;

	/**
	 * The number of structural features of the '<em>AS Modification Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFICATION_REPOSITORY_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_REPOSITORY_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>AS Modification Repository</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFICATION_REPOSITORY_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_REPOSITORY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASSeedModificationsImpl <em>AS Seed Modifications</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASSeedModificationsImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASSeedModifications()
	 * @generated
	 */
	int AS_SEED_MODIFICATIONS = 1;

	/**
	 * The feature id for the '<em><b>Ecu Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS__ECU_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Dcu Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS__DCU_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Bus Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS__BUS_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Gateway Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS__GATEWAY_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Signal Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS__SIGNAL_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Harness Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS__HARNESS_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Allocation Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS__ALLOCATION_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>Sensor Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS__SENSOR_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_FEATURE_COUNT + 7;

	/**
	 * The feature id for the '<em><b>Actuator Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS__ACTUATOR_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_FEATURE_COUNT + 8;

	/**
	 * The feature id for the '<em><b>Power Rail Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS__POWER_RAIL_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_FEATURE_COUNT + 9;

	/**
	 * The feature id for the '<em><b>Service Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS__SERVICE_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_FEATURE_COUNT + 10;

	/**
	 * The number of structural features of the '<em>AS Seed Modifications</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_FEATURE_COUNT + 11;

	/**
	 * The number of operations of the '<em>AS Seed Modifications</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_SEED_MODIFICATIONS_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_SEED_MODIFICATIONS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl <em>Change Propagation Due To Hardware Change</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getChangePropagationDueToHardwareChange()
	 * @generated
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE = 2;

	/**
	 * The feature id for the '<em><b>Ecu Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ECU_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Dcu Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__DCU_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Bus Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__BUS_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Gateway Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__GATEWAY_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Signal Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SIGNAL_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Harness Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__HARNESS_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Allocation Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ALLOCATION_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>Sensor Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SENSOR_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_FEATURE_COUNT + 7;

	/**
	 * The feature id for the '<em><b>Actuator Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ACTUATOR_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_FEATURE_COUNT + 8;

	/**
	 * The feature id for the '<em><b>Power Rail Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__POWER_RAIL_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_FEATURE_COUNT + 9;

	/**
	 * The feature id for the '<em><b>Service Modifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SERVICE_MODIFICATIONS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_FEATURE_COUNT + 10;

	/**
	 * The number of structural features of the '<em>Change Propagation Due To Hardware Change</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_FEATURE_COUNT + 11;

	/**
	 * The number of operations of the '<em>Change Propagation Due To Hardware Change</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.CHANGE_PROPAGATION_STEP_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyEcuImpl <em>AS Modify Ecu</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyEcuImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyEcu()
	 * @generated
	 */
	int AS_MODIFY_ECU = 3;

	/**
	 * The feature id for the '<em><b>Affected Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ECU__AFFECTED_ELEMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__AFFECTED_ELEMENT;

	/**
	 * The feature id for the '<em><b>Causing Elements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ECU__CAUSING_ELEMENTS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__CAUSING_ELEMENTS;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ECU__ID = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__ID;

	/**
	 * The feature id for the '<em><b>Toolderived</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ECU__TOOLDERIVED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__TOOLDERIVED;

	/**
	 * The feature id for the '<em><b>User Decision</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ECU__USER_DECISION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__USER_DECISION;

	/**
	 * The feature id for the '<em><b>Replaced</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ECU__REPLACED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Needs Reflash</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ECU__NEEDS_REFLASH = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Needs Safety Reassessment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ECU__NEEDS_SAFETY_REASSESSMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>AS Modify Ecu</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ECU_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>AS Modify Ecu</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ECU_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyDcuImpl <em>AS Modify Dcu</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyDcuImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyDcu()
	 * @generated
	 */
	int AS_MODIFY_DCU = 4;

	/**
	 * The feature id for the '<em><b>Affected Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_DCU__AFFECTED_ELEMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__AFFECTED_ELEMENT;

	/**
	 * The feature id for the '<em><b>Causing Elements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_DCU__CAUSING_ELEMENTS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__CAUSING_ELEMENTS;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_DCU__ID = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__ID;

	/**
	 * The feature id for the '<em><b>Toolderived</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_DCU__TOOLDERIVED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__TOOLDERIVED;

	/**
	 * The feature id for the '<em><b>User Decision</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_DCU__USER_DECISION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__USER_DECISION;

	/**
	 * The feature id for the '<em><b>Needs Reflash</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_DCU__NEEDS_REFLASH = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Needs Safety Reassessment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_DCU__NEEDS_SAFETY_REASSESSMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>AS Modify Dcu</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_DCU_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>AS Modify Dcu</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_DCU_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyBusImpl <em>AS Modify Bus</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyBusImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyBus()
	 * @generated
	 */
	int AS_MODIFY_BUS = 5;

	/**
	 * The feature id for the '<em><b>Affected Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_BUS__AFFECTED_ELEMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__AFFECTED_ELEMENT;

	/**
	 * The feature id for the '<em><b>Causing Elements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_BUS__CAUSING_ELEMENTS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__CAUSING_ELEMENTS;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_BUS__ID = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__ID;

	/**
	 * The feature id for the '<em><b>Toolderived</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_BUS__TOOLDERIVED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__TOOLDERIVED;

	/**
	 * The feature id for the '<em><b>User Decision</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_BUS__USER_DECISION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__USER_DECISION;

	/**
	 * The feature id for the '<em><b>Protocol Change</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_BUS__PROTOCOL_CHANGE = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Needs Matrix Regeneration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_BUS__NEEDS_MATRIX_REGENERATION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Needs Timing Review</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_BUS__NEEDS_TIMING_REVIEW = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>AS Modify Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_BUS_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>AS Modify Bus</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_BUS_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyGatewayImpl <em>AS Modify Gateway</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyGatewayImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyGateway()
	 * @generated
	 */
	int AS_MODIFY_GATEWAY = 6;

	/**
	 * The feature id for the '<em><b>Affected Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_GATEWAY__AFFECTED_ELEMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__AFFECTED_ELEMENT;

	/**
	 * The feature id for the '<em><b>Causing Elements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_GATEWAY__CAUSING_ELEMENTS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__CAUSING_ELEMENTS;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_GATEWAY__ID = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__ID;

	/**
	 * The feature id for the '<em><b>Toolderived</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_GATEWAY__TOOLDERIVED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__TOOLDERIVED;

	/**
	 * The feature id for the '<em><b>User Decision</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_GATEWAY__USER_DECISION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__USER_DECISION;

	/**
	 * The feature id for the '<em><b>Needs Routing Update</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_GATEWAY__NEEDS_ROUTING_UPDATE = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>AS Modify Gateway</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_GATEWAY_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>AS Modify Gateway</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_GATEWAY_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySignalImpl <em>AS Modify Signal</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySignalImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifySignal()
	 * @generated
	 */
	int AS_MODIFY_SIGNAL = 7;

	/**
	 * The feature id for the '<em><b>Affected Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SIGNAL__AFFECTED_ELEMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__AFFECTED_ELEMENT;

	/**
	 * The feature id for the '<em><b>Causing Elements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SIGNAL__CAUSING_ELEMENTS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__CAUSING_ELEMENTS;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SIGNAL__ID = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__ID;

	/**
	 * The feature id for the '<em><b>Toolderived</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SIGNAL__TOOLDERIVED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__TOOLDERIVED;

	/**
	 * The feature id for the '<em><b>User Decision</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SIGNAL__USER_DECISION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__USER_DECISION;

	/**
	 * The feature id for the '<em><b>Semantic Change</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SIGNAL__SEMANTIC_CHANGE = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Needs Matrix Regeneration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SIGNAL__NEEDS_MATRIX_REGENERATION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Timing Change</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SIGNAL__TIMING_CHANGE = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Needs Security Reassessment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SIGNAL__NEEDS_SECURITY_REASSESSMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Deadline Violated</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SIGNAL__DEADLINE_VIOLATED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>AS Modify Signal</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SIGNAL_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>AS Modify Signal</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SIGNAL_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyHarnessImpl <em>AS Modify Harness</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyHarnessImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyHarness()
	 * @generated
	 */
	int AS_MODIFY_HARNESS = 8;

	/**
	 * The feature id for the '<em><b>Affected Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_HARNESS__AFFECTED_ELEMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__AFFECTED_ELEMENT;

	/**
	 * The feature id for the '<em><b>Causing Elements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_HARNESS__CAUSING_ELEMENTS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__CAUSING_ELEMENTS;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_HARNESS__ID = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__ID;

	/**
	 * The feature id for the '<em><b>Toolderived</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_HARNESS__TOOLDERIVED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__TOOLDERIVED;

	/**
	 * The feature id for the '<em><b>User Decision</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_HARNESS__USER_DECISION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__USER_DECISION;

	/**
	 * The feature id for the '<em><b>Needs Rewiring</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_HARNESS__NEEDS_REWIRING = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>AS Modify Harness</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_HARNESS_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>AS Modify Harness</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_HARNESS_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyAllocationImpl <em>AS Modify Allocation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyAllocationImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyAllocation()
	 * @generated
	 */
	int AS_MODIFY_ALLOCATION = 9;

	/**
	 * The feature id for the '<em><b>Affected Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ALLOCATION__AFFECTED_ELEMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__AFFECTED_ELEMENT;

	/**
	 * The feature id for the '<em><b>Causing Elements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ALLOCATION__CAUSING_ELEMENTS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__CAUSING_ELEMENTS;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ALLOCATION__ID = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__ID;

	/**
	 * The feature id for the '<em><b>Toolderived</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ALLOCATION__TOOLDERIVED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__TOOLDERIVED;

	/**
	 * The feature id for the '<em><b>User Decision</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ALLOCATION__USER_DECISION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__USER_DECISION;

	/**
	 * The feature id for the '<em><b>Violation Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ALLOCATION__VIOLATION_TYPE = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>AS Modify Allocation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ALLOCATION_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>AS Modify Allocation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ALLOCATION_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySensorImpl <em>AS Modify Sensor</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySensorImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifySensor()
	 * @generated
	 */
	int AS_MODIFY_SENSOR = 10;

	/**
	 * The feature id for the '<em><b>Affected Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SENSOR__AFFECTED_ELEMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__AFFECTED_ELEMENT;

	/**
	 * The feature id for the '<em><b>Causing Elements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SENSOR__CAUSING_ELEMENTS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__CAUSING_ELEMENTS;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SENSOR__ID = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__ID;

	/**
	 * The feature id for the '<em><b>Toolderived</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SENSOR__TOOLDERIVED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__TOOLDERIVED;

	/**
	 * The feature id for the '<em><b>User Decision</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SENSOR__USER_DECISION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__USER_DECISION;

	/**
	 * The feature id for the '<em><b>Replaced</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SENSOR__REPLACED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Recalibration Required</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SENSOR__RECALIBRATION_REQUIRED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>AS Modify Sensor</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SENSOR_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>AS Modify Sensor</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SENSOR_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyActuatorImpl <em>AS Modify Actuator</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyActuatorImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyActuator()
	 * @generated
	 */
	int AS_MODIFY_ACTUATOR = 11;

	/**
	 * The feature id for the '<em><b>Affected Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ACTUATOR__AFFECTED_ELEMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__AFFECTED_ELEMENT;

	/**
	 * The feature id for the '<em><b>Causing Elements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ACTUATOR__CAUSING_ELEMENTS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__CAUSING_ELEMENTS;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ACTUATOR__ID = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__ID;

	/**
	 * The feature id for the '<em><b>Toolderived</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ACTUATOR__TOOLDERIVED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__TOOLDERIVED;

	/**
	 * The feature id for the '<em><b>User Decision</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ACTUATOR__USER_DECISION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__USER_DECISION;

	/**
	 * The feature id for the '<em><b>Replaced</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ACTUATOR__REPLACED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Recalibration Required</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ACTUATOR__RECALIBRATION_REQUIRED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>AS Modify Actuator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ACTUATOR_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>AS Modify Actuator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_ACTUATOR_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyPowerRailImpl <em>AS Modify Power Rail</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyPowerRailImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyPowerRail()
	 * @generated
	 */
	int AS_MODIFY_POWER_RAIL = 12;

	/**
	 * The feature id for the '<em><b>Affected Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_POWER_RAIL__AFFECTED_ELEMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__AFFECTED_ELEMENT;

	/**
	 * The feature id for the '<em><b>Causing Elements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_POWER_RAIL__CAUSING_ELEMENTS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__CAUSING_ELEMENTS;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_POWER_RAIL__ID = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__ID;

	/**
	 * The feature id for the '<em><b>Toolderived</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_POWER_RAIL__TOOLDERIVED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__TOOLDERIVED;

	/**
	 * The feature id for the '<em><b>User Decision</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_POWER_RAIL__USER_DECISION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__USER_DECISION;

	/**
	 * The feature id for the '<em><b>Needs Fuse Review</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_POWER_RAIL__NEEDS_FUSE_REVIEW = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Needs Wiring Review</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_POWER_RAIL__NEEDS_WIRING_REVIEW = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>AS Modify Power Rail</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_POWER_RAIL_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>AS Modify Power Rail</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_POWER_RAIL_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyServiceImpl <em>AS Modify Service</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyServiceImpl
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyService()
	 * @generated
	 */
	int AS_MODIFY_SERVICE = 13;

	/**
	 * The feature id for the '<em><b>Affected Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SERVICE__AFFECTED_ELEMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__AFFECTED_ELEMENT;

	/**
	 * The feature id for the '<em><b>Causing Elements</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SERVICE__CAUSING_ELEMENTS = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__CAUSING_ELEMENTS;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SERVICE__ID = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__ID;

	/**
	 * The feature id for the '<em><b>Toolderived</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SERVICE__TOOLDERIVED = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__TOOLDERIVED;

	/**
	 * The feature id for the '<em><b>User Decision</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SERVICE__USER_DECISION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION__USER_DECISION;

	/**
	 * The feature id for the '<em><b>Interface Change</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SERVICE__INTERFACE_CHANGE = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Needs Redeployment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SERVICE__NEEDS_REDEPLOYMENT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Needs Service Matrix Regeneration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SERVICE__NEEDS_SERVICE_MATRIX_REGENERATION = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>AS Modify Service</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SERVICE_FEATURE_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>AS Modify Service</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AS_MODIFY_SERVICE_OPERATION_COUNT = edu.kit.ipd.sdq.kamp.model.modificationmarks.ModificationmarksPackage.ABSTRACT_MODIFICATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType <em>Constraint Violation Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getConstraintViolationType()
	 * @generated
	 */
	int CONSTRAINT_VIOLATION_TYPE = 14;


	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository <em>AS Modification Repository</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Modification Repository</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModificationRepository
	 * @generated
	 */
	EClass getASModificationRepository();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications <em>AS Seed Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Seed Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications
	 * @generated
	 */
	EClass getASSeedModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getEcuModifications <em>Ecu Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ecu Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getEcuModifications()
	 * @see #getASSeedModifications()
	 * @generated
	 */
	EReference getASSeedModifications_EcuModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getDcuModifications <em>Dcu Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Dcu Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getDcuModifications()
	 * @see #getASSeedModifications()
	 * @generated
	 */
	EReference getASSeedModifications_DcuModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getBusModifications <em>Bus Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Bus Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getBusModifications()
	 * @see #getASSeedModifications()
	 * @generated
	 */
	EReference getASSeedModifications_BusModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getGatewayModifications <em>Gateway Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Gateway Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getGatewayModifications()
	 * @see #getASSeedModifications()
	 * @generated
	 */
	EReference getASSeedModifications_GatewayModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getSignalModifications <em>Signal Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Signal Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getSignalModifications()
	 * @see #getASSeedModifications()
	 * @generated
	 */
	EReference getASSeedModifications_SignalModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getHarnessModifications <em>Harness Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Harness Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getHarnessModifications()
	 * @see #getASSeedModifications()
	 * @generated
	 */
	EReference getASSeedModifications_HarnessModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getAllocationModifications <em>Allocation Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Allocation Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getAllocationModifications()
	 * @see #getASSeedModifications()
	 * @generated
	 */
	EReference getASSeedModifications_AllocationModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getSensorModifications <em>Sensor Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Sensor Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getSensorModifications()
	 * @see #getASSeedModifications()
	 * @generated
	 */
	EReference getASSeedModifications_SensorModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getActuatorModifications <em>Actuator Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Actuator Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getActuatorModifications()
	 * @see #getASSeedModifications()
	 * @generated
	 */
	EReference getASSeedModifications_ActuatorModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getPowerRailModifications <em>Power Rail Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Power Rail Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getPowerRailModifications()
	 * @see #getASSeedModifications()
	 * @generated
	 */
	EReference getASSeedModifications_PowerRailModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getServiceModifications <em>Service Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Service Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASSeedModifications#getServiceModifications()
	 * @see #getASSeedModifications()
	 * @generated
	 */
	EReference getASSeedModifications_ServiceModifications();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange <em>Change Propagation Due To Hardware Change</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Change Propagation Due To Hardware Change</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange
	 * @generated
	 */
	EClass getChangePropagationDueToHardwareChange();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getEcuModifications <em>Ecu Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ecu Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getEcuModifications()
	 * @see #getChangePropagationDueToHardwareChange()
	 * @generated
	 */
	EReference getChangePropagationDueToHardwareChange_EcuModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getDcuModifications <em>Dcu Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Dcu Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getDcuModifications()
	 * @see #getChangePropagationDueToHardwareChange()
	 * @generated
	 */
	EReference getChangePropagationDueToHardwareChange_DcuModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getBusModifications <em>Bus Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Bus Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getBusModifications()
	 * @see #getChangePropagationDueToHardwareChange()
	 * @generated
	 */
	EReference getChangePropagationDueToHardwareChange_BusModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getGatewayModifications <em>Gateway Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Gateway Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getGatewayModifications()
	 * @see #getChangePropagationDueToHardwareChange()
	 * @generated
	 */
	EReference getChangePropagationDueToHardwareChange_GatewayModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getSignalModifications <em>Signal Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Signal Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getSignalModifications()
	 * @see #getChangePropagationDueToHardwareChange()
	 * @generated
	 */
	EReference getChangePropagationDueToHardwareChange_SignalModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getHarnessModifications <em>Harness Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Harness Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getHarnessModifications()
	 * @see #getChangePropagationDueToHardwareChange()
	 * @generated
	 */
	EReference getChangePropagationDueToHardwareChange_HarnessModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getAllocationModifications <em>Allocation Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Allocation Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getAllocationModifications()
	 * @see #getChangePropagationDueToHardwareChange()
	 * @generated
	 */
	EReference getChangePropagationDueToHardwareChange_AllocationModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getSensorModifications <em>Sensor Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Sensor Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getSensorModifications()
	 * @see #getChangePropagationDueToHardwareChange()
	 * @generated
	 */
	EReference getChangePropagationDueToHardwareChange_SensorModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getActuatorModifications <em>Actuator Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Actuator Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getActuatorModifications()
	 * @see #getChangePropagationDueToHardwareChange()
	 * @generated
	 */
	EReference getChangePropagationDueToHardwareChange_ActuatorModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getPowerRailModifications <em>Power Rail Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Power Rail Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getPowerRailModifications()
	 * @see #getChangePropagationDueToHardwareChange()
	 * @generated
	 */
	EReference getChangePropagationDueToHardwareChange_PowerRailModifications();

	/**
	 * Returns the meta object for the containment reference list '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getServiceModifications <em>Service Modifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Service Modifications</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange#getServiceModifications()
	 * @see #getChangePropagationDueToHardwareChange()
	 * @generated
	 */
	EReference getChangePropagationDueToHardwareChange_ServiceModifications();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu <em>AS Modify Ecu</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Modify Ecu</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu
	 * @generated
	 */
	EClass getASModifyEcu();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu#isReplaced <em>Replaced</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Replaced</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu#isReplaced()
	 * @see #getASModifyEcu()
	 * @generated
	 */
	EAttribute getASModifyEcu_Replaced();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu#isNeedsReflash <em>Needs Reflash</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Reflash</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu#isNeedsReflash()
	 * @see #getASModifyEcu()
	 * @generated
	 */
	EAttribute getASModifyEcu_NeedsReflash();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu#isNeedsSafetyReassessment <em>Needs Safety Reassessment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Safety Reassessment</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu#isNeedsSafetyReassessment()
	 * @see #getASModifyEcu()
	 * @generated
	 */
	EAttribute getASModifyEcu_NeedsSafetyReassessment();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu <em>AS Modify Dcu</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Modify Dcu</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu
	 * @generated
	 */
	EClass getASModifyDcu();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu#isNeedsReflash <em>Needs Reflash</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Reflash</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu#isNeedsReflash()
	 * @see #getASModifyDcu()
	 * @generated
	 */
	EAttribute getASModifyDcu_NeedsReflash();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu#isNeedsSafetyReassessment <em>Needs Safety Reassessment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Safety Reassessment</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu#isNeedsSafetyReassessment()
	 * @see #getASModifyDcu()
	 * @generated
	 */
	EAttribute getASModifyDcu_NeedsSafetyReassessment();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus <em>AS Modify Bus</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Modify Bus</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus
	 * @generated
	 */
	EClass getASModifyBus();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus#isProtocolChange <em>Protocol Change</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Protocol Change</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus#isProtocolChange()
	 * @see #getASModifyBus()
	 * @generated
	 */
	EAttribute getASModifyBus_ProtocolChange();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus#isNeedsMatrixRegeneration <em>Needs Matrix Regeneration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Matrix Regeneration</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus#isNeedsMatrixRegeneration()
	 * @see #getASModifyBus()
	 * @generated
	 */
	EAttribute getASModifyBus_NeedsMatrixRegeneration();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus#isNeedsTimingReview <em>Needs Timing Review</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Timing Review</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus#isNeedsTimingReview()
	 * @see #getASModifyBus()
	 * @generated
	 */
	EAttribute getASModifyBus_NeedsTimingReview();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyGateway <em>AS Modify Gateway</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Modify Gateway</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyGateway
	 * @generated
	 */
	EClass getASModifyGateway();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyGateway#isNeedsRoutingUpdate <em>Needs Routing Update</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Routing Update</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyGateway#isNeedsRoutingUpdate()
	 * @see #getASModifyGateway()
	 * @generated
	 */
	EAttribute getASModifyGateway_NeedsRoutingUpdate();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal <em>AS Modify Signal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Modify Signal</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal
	 * @generated
	 */
	EClass getASModifySignal();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isSemanticChange <em>Semantic Change</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Semantic Change</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isSemanticChange()
	 * @see #getASModifySignal()
	 * @generated
	 */
	EAttribute getASModifySignal_SemanticChange();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isNeedsMatrixRegeneration <em>Needs Matrix Regeneration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Matrix Regeneration</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isNeedsMatrixRegeneration()
	 * @see #getASModifySignal()
	 * @generated
	 */
	EAttribute getASModifySignal_NeedsMatrixRegeneration();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isTimingChange <em>Timing Change</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Timing Change</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isTimingChange()
	 * @see #getASModifySignal()
	 * @generated
	 */
	EAttribute getASModifySignal_TimingChange();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isNeedsSecurityReassessment <em>Needs Security Reassessment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Security Reassessment</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isNeedsSecurityReassessment()
	 * @see #getASModifySignal()
	 * @generated
	 */
	EAttribute getASModifySignal_NeedsSecurityReassessment();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isDeadlineViolated <em>Deadline Violated</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Deadline Violated</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isDeadlineViolated()
	 * @see #getASModifySignal()
	 * @generated
	 */
	EAttribute getASModifySignal_DeadlineViolated();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyHarness <em>AS Modify Harness</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Modify Harness</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyHarness
	 * @generated
	 */
	EClass getASModifyHarness();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyHarness#isNeedsRewiring <em>Needs Rewiring</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Rewiring</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyHarness#isNeedsRewiring()
	 * @see #getASModifyHarness()
	 * @generated
	 */
	EAttribute getASModifyHarness_NeedsRewiring();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation <em>AS Modify Allocation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Modify Allocation</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation
	 * @generated
	 */
	EClass getASModifyAllocation();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation#getViolationType <em>Violation Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Violation Type</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation#getViolationType()
	 * @see #getASModifyAllocation()
	 * @generated
	 */
	EAttribute getASModifyAllocation_ViolationType();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySensor <em>AS Modify Sensor</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Modify Sensor</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySensor
	 * @generated
	 */
	EClass getASModifySensor();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySensor#isReplaced <em>Replaced</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Replaced</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySensor#isReplaced()
	 * @see #getASModifySensor()
	 * @generated
	 */
	EAttribute getASModifySensor_Replaced();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySensor#isRecalibrationRequired <em>Recalibration Required</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Recalibration Required</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySensor#isRecalibrationRequired()
	 * @see #getASModifySensor()
	 * @generated
	 */
	EAttribute getASModifySensor_RecalibrationRequired();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator <em>AS Modify Actuator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Modify Actuator</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator
	 * @generated
	 */
	EClass getASModifyActuator();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator#isReplaced <em>Replaced</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Replaced</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator#isReplaced()
	 * @see #getASModifyActuator()
	 * @generated
	 */
	EAttribute getASModifyActuator_Replaced();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator#isRecalibrationRequired <em>Recalibration Required</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Recalibration Required</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator#isRecalibrationRequired()
	 * @see #getASModifyActuator()
	 * @generated
	 */
	EAttribute getASModifyActuator_RecalibrationRequired();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail <em>AS Modify Power Rail</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Modify Power Rail</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail
	 * @generated
	 */
	EClass getASModifyPowerRail();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail#isNeedsFuseReview <em>Needs Fuse Review</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Fuse Review</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail#isNeedsFuseReview()
	 * @see #getASModifyPowerRail()
	 * @generated
	 */
	EAttribute getASModifyPowerRail_NeedsFuseReview();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail#isNeedsWiringReview <em>Needs Wiring Review</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Wiring Review</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail#isNeedsWiringReview()
	 * @see #getASModifyPowerRail()
	 * @generated
	 */
	EAttribute getASModifyPowerRail_NeedsWiringReview();

	/**
	 * Returns the meta object for class '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService <em>AS Modify Service</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AS Modify Service</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService
	 * @generated
	 */
	EClass getASModifyService();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService#isInterfaceChange <em>Interface Change</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Interface Change</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService#isInterfaceChange()
	 * @see #getASModifyService()
	 * @generated
	 */
	EAttribute getASModifyService_InterfaceChange();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService#isNeedsRedeployment <em>Needs Redeployment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Redeployment</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService#isNeedsRedeployment()
	 * @see #getASModifyService()
	 * @generated
	 */
	EAttribute getASModifyService_NeedsRedeployment();

	/**
	 * Returns the meta object for the attribute '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService#isNeedsServiceMatrixRegeneration <em>Needs Service Matrix Regeneration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Needs Service Matrix Regeneration</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService#isNeedsServiceMatrixRegeneration()
	 * @see #getASModifyService()
	 * @generated
	 */
	EAttribute getASModifyService_NeedsServiceMatrixRegeneration();

	/**
	 * Returns the meta object for enum '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType <em>Constraint Violation Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Constraint Violation Type</em>'.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType
	 * @generated
	 */
	EEnum getConstraintViolationType();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ModificationmarksFactory getModificationmarksFactory();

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
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModificationRepositoryImpl <em>AS Modification Repository</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModificationRepositoryImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModificationRepository()
		 * @generated
		 */
		EClass AS_MODIFICATION_REPOSITORY = eINSTANCE.getASModificationRepository();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASSeedModificationsImpl <em>AS Seed Modifications</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASSeedModificationsImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASSeedModifications()
		 * @generated
		 */
		EClass AS_SEED_MODIFICATIONS = eINSTANCE.getASSeedModifications();

		/**
		 * The meta object literal for the '<em><b>Ecu Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_SEED_MODIFICATIONS__ECU_MODIFICATIONS = eINSTANCE.getASSeedModifications_EcuModifications();

		/**
		 * The meta object literal for the '<em><b>Dcu Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_SEED_MODIFICATIONS__DCU_MODIFICATIONS = eINSTANCE.getASSeedModifications_DcuModifications();

		/**
		 * The meta object literal for the '<em><b>Bus Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_SEED_MODIFICATIONS__BUS_MODIFICATIONS = eINSTANCE.getASSeedModifications_BusModifications();

		/**
		 * The meta object literal for the '<em><b>Gateway Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_SEED_MODIFICATIONS__GATEWAY_MODIFICATIONS = eINSTANCE.getASSeedModifications_GatewayModifications();

		/**
		 * The meta object literal for the '<em><b>Signal Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_SEED_MODIFICATIONS__SIGNAL_MODIFICATIONS = eINSTANCE.getASSeedModifications_SignalModifications();

		/**
		 * The meta object literal for the '<em><b>Harness Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_SEED_MODIFICATIONS__HARNESS_MODIFICATIONS = eINSTANCE.getASSeedModifications_HarnessModifications();

		/**
		 * The meta object literal for the '<em><b>Allocation Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_SEED_MODIFICATIONS__ALLOCATION_MODIFICATIONS = eINSTANCE.getASSeedModifications_AllocationModifications();

		/**
		 * The meta object literal for the '<em><b>Sensor Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_SEED_MODIFICATIONS__SENSOR_MODIFICATIONS = eINSTANCE.getASSeedModifications_SensorModifications();

		/**
		 * The meta object literal for the '<em><b>Actuator Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_SEED_MODIFICATIONS__ACTUATOR_MODIFICATIONS = eINSTANCE.getASSeedModifications_ActuatorModifications();

		/**
		 * The meta object literal for the '<em><b>Power Rail Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_SEED_MODIFICATIONS__POWER_RAIL_MODIFICATIONS = eINSTANCE.getASSeedModifications_PowerRailModifications();

		/**
		 * The meta object literal for the '<em><b>Service Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AS_SEED_MODIFICATIONS__SERVICE_MODIFICATIONS = eINSTANCE.getASSeedModifications_ServiceModifications();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl <em>Change Propagation Due To Hardware Change</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getChangePropagationDueToHardwareChange()
		 * @generated
		 */
		EClass CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE = eINSTANCE.getChangePropagationDueToHardwareChange();

		/**
		 * The meta object literal for the '<em><b>Ecu Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ECU_MODIFICATIONS = eINSTANCE.getChangePropagationDueToHardwareChange_EcuModifications();

		/**
		 * The meta object literal for the '<em><b>Dcu Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__DCU_MODIFICATIONS = eINSTANCE.getChangePropagationDueToHardwareChange_DcuModifications();

		/**
		 * The meta object literal for the '<em><b>Bus Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__BUS_MODIFICATIONS = eINSTANCE.getChangePropagationDueToHardwareChange_BusModifications();

		/**
		 * The meta object literal for the '<em><b>Gateway Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__GATEWAY_MODIFICATIONS = eINSTANCE.getChangePropagationDueToHardwareChange_GatewayModifications();

		/**
		 * The meta object literal for the '<em><b>Signal Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SIGNAL_MODIFICATIONS = eINSTANCE.getChangePropagationDueToHardwareChange_SignalModifications();

		/**
		 * The meta object literal for the '<em><b>Harness Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__HARNESS_MODIFICATIONS = eINSTANCE.getChangePropagationDueToHardwareChange_HarnessModifications();

		/**
		 * The meta object literal for the '<em><b>Allocation Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ALLOCATION_MODIFICATIONS = eINSTANCE.getChangePropagationDueToHardwareChange_AllocationModifications();

		/**
		 * The meta object literal for the '<em><b>Sensor Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SENSOR_MODIFICATIONS = eINSTANCE.getChangePropagationDueToHardwareChange_SensorModifications();

		/**
		 * The meta object literal for the '<em><b>Actuator Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ACTUATOR_MODIFICATIONS = eINSTANCE.getChangePropagationDueToHardwareChange_ActuatorModifications();

		/**
		 * The meta object literal for the '<em><b>Power Rail Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__POWER_RAIL_MODIFICATIONS = eINSTANCE.getChangePropagationDueToHardwareChange_PowerRailModifications();

		/**
		 * The meta object literal for the '<em><b>Service Modifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SERVICE_MODIFICATIONS = eINSTANCE.getChangePropagationDueToHardwareChange_ServiceModifications();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyEcuImpl <em>AS Modify Ecu</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyEcuImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyEcu()
		 * @generated
		 */
		EClass AS_MODIFY_ECU = eINSTANCE.getASModifyEcu();

		/**
		 * The meta object literal for the '<em><b>Replaced</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_ECU__REPLACED = eINSTANCE.getASModifyEcu_Replaced();

		/**
		 * The meta object literal for the '<em><b>Needs Reflash</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_ECU__NEEDS_REFLASH = eINSTANCE.getASModifyEcu_NeedsReflash();

		/**
		 * The meta object literal for the '<em><b>Needs Safety Reassessment</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_ECU__NEEDS_SAFETY_REASSESSMENT = eINSTANCE.getASModifyEcu_NeedsSafetyReassessment();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyDcuImpl <em>AS Modify Dcu</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyDcuImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyDcu()
		 * @generated
		 */
		EClass AS_MODIFY_DCU = eINSTANCE.getASModifyDcu();

		/**
		 * The meta object literal for the '<em><b>Needs Reflash</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_DCU__NEEDS_REFLASH = eINSTANCE.getASModifyDcu_NeedsReflash();

		/**
		 * The meta object literal for the '<em><b>Needs Safety Reassessment</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_DCU__NEEDS_SAFETY_REASSESSMENT = eINSTANCE.getASModifyDcu_NeedsSafetyReassessment();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyBusImpl <em>AS Modify Bus</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyBusImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyBus()
		 * @generated
		 */
		EClass AS_MODIFY_BUS = eINSTANCE.getASModifyBus();

		/**
		 * The meta object literal for the '<em><b>Protocol Change</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_BUS__PROTOCOL_CHANGE = eINSTANCE.getASModifyBus_ProtocolChange();

		/**
		 * The meta object literal for the '<em><b>Needs Matrix Regeneration</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_BUS__NEEDS_MATRIX_REGENERATION = eINSTANCE.getASModifyBus_NeedsMatrixRegeneration();

		/**
		 * The meta object literal for the '<em><b>Needs Timing Review</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_BUS__NEEDS_TIMING_REVIEW = eINSTANCE.getASModifyBus_NeedsTimingReview();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyGatewayImpl <em>AS Modify Gateway</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyGatewayImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyGateway()
		 * @generated
		 */
		EClass AS_MODIFY_GATEWAY = eINSTANCE.getASModifyGateway();

		/**
		 * The meta object literal for the '<em><b>Needs Routing Update</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_GATEWAY__NEEDS_ROUTING_UPDATE = eINSTANCE.getASModifyGateway_NeedsRoutingUpdate();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySignalImpl <em>AS Modify Signal</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySignalImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifySignal()
		 * @generated
		 */
		EClass AS_MODIFY_SIGNAL = eINSTANCE.getASModifySignal();

		/**
		 * The meta object literal for the '<em><b>Semantic Change</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_SIGNAL__SEMANTIC_CHANGE = eINSTANCE.getASModifySignal_SemanticChange();

		/**
		 * The meta object literal for the '<em><b>Needs Matrix Regeneration</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_SIGNAL__NEEDS_MATRIX_REGENERATION = eINSTANCE.getASModifySignal_NeedsMatrixRegeneration();

		/**
		 * The meta object literal for the '<em><b>Timing Change</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_SIGNAL__TIMING_CHANGE = eINSTANCE.getASModifySignal_TimingChange();

		/**
		 * The meta object literal for the '<em><b>Needs Security Reassessment</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_SIGNAL__NEEDS_SECURITY_REASSESSMENT = eINSTANCE.getASModifySignal_NeedsSecurityReassessment();

		/**
		 * The meta object literal for the '<em><b>Deadline Violated</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_SIGNAL__DEADLINE_VIOLATED = eINSTANCE.getASModifySignal_DeadlineViolated();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyHarnessImpl <em>AS Modify Harness</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyHarnessImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyHarness()
		 * @generated
		 */
		EClass AS_MODIFY_HARNESS = eINSTANCE.getASModifyHarness();

		/**
		 * The meta object literal for the '<em><b>Needs Rewiring</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_HARNESS__NEEDS_REWIRING = eINSTANCE.getASModifyHarness_NeedsRewiring();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyAllocationImpl <em>AS Modify Allocation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyAllocationImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyAllocation()
		 * @generated
		 */
		EClass AS_MODIFY_ALLOCATION = eINSTANCE.getASModifyAllocation();

		/**
		 * The meta object literal for the '<em><b>Violation Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_ALLOCATION__VIOLATION_TYPE = eINSTANCE.getASModifyAllocation_ViolationType();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySensorImpl <em>AS Modify Sensor</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySensorImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifySensor()
		 * @generated
		 */
		EClass AS_MODIFY_SENSOR = eINSTANCE.getASModifySensor();

		/**
		 * The meta object literal for the '<em><b>Replaced</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_SENSOR__REPLACED = eINSTANCE.getASModifySensor_Replaced();

		/**
		 * The meta object literal for the '<em><b>Recalibration Required</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_SENSOR__RECALIBRATION_REQUIRED = eINSTANCE.getASModifySensor_RecalibrationRequired();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyActuatorImpl <em>AS Modify Actuator</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyActuatorImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyActuator()
		 * @generated
		 */
		EClass AS_MODIFY_ACTUATOR = eINSTANCE.getASModifyActuator();

		/**
		 * The meta object literal for the '<em><b>Replaced</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_ACTUATOR__REPLACED = eINSTANCE.getASModifyActuator_Replaced();

		/**
		 * The meta object literal for the '<em><b>Recalibration Required</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_ACTUATOR__RECALIBRATION_REQUIRED = eINSTANCE.getASModifyActuator_RecalibrationRequired();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyPowerRailImpl <em>AS Modify Power Rail</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyPowerRailImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyPowerRail()
		 * @generated
		 */
		EClass AS_MODIFY_POWER_RAIL = eINSTANCE.getASModifyPowerRail();

		/**
		 * The meta object literal for the '<em><b>Needs Fuse Review</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_POWER_RAIL__NEEDS_FUSE_REVIEW = eINSTANCE.getASModifyPowerRail_NeedsFuseReview();

		/**
		 * The meta object literal for the '<em><b>Needs Wiring Review</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_POWER_RAIL__NEEDS_WIRING_REVIEW = eINSTANCE.getASModifyPowerRail_NeedsWiringReview();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyServiceImpl <em>AS Modify Service</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyServiceImpl
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getASModifyService()
		 * @generated
		 */
		EClass AS_MODIFY_SERVICE = eINSTANCE.getASModifyService();

		/**
		 * The meta object literal for the '<em><b>Interface Change</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_SERVICE__INTERFACE_CHANGE = eINSTANCE.getASModifyService_InterfaceChange();

		/**
		 * The meta object literal for the '<em><b>Needs Redeployment</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_SERVICE__NEEDS_REDEPLOYMENT = eINSTANCE.getASModifyService_NeedsRedeployment();

		/**
		 * The meta object literal for the '<em><b>Needs Service Matrix Regeneration</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AS_MODIFY_SERVICE__NEEDS_SERVICE_MATRIX_REGENERATION = eINSTANCE.getASModifyService_NeedsServiceMatrixRegeneration();

		/**
		 * The meta object literal for the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType <em>Constraint Violation Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType
		 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ModificationmarksPackageImpl#getConstraintViolationType()
		 * @generated
		 */
		EEnum CONSTRAINT_VIOLATION_TYPE = eINSTANCE.getConstraintViolationType();

	}

} //ModificationmarksPackage
