/**
 */
package edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl;

import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASFieldOfActivityAnnotationRepository;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASRole;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.BusMatrix;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.Calibration;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.DiagnosticSpec;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsFactory;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FlashImage;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.GatewayConfig;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.HarnessDrawing;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.HilSetup;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.KeyMaterial;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.PowerDistributionSchematic;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ResidualBusSimulation;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.SafetyCase;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.SecurityCase;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ServiceInterfaceDescription;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.TestCase;

import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class FieldofactivityannotationsPackageImpl extends EPackageImpl implements FieldofactivityannotationsPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass asFieldOfActivityAnnotationRepositoryEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass elementActivityAnnotationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass activityArtifactEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass flashImageEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass busMatrixEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass gatewayConfigEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass harnessDrawingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass diagnosticSpecEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass calibrationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass residualBusSimulationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass hilSetupEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass testCaseEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass powerDistributionSchematicEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass safetyCaseEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass securityCaseEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass keyMaterialEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass serviceInterfaceDescriptionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum asRoleEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private FieldofactivityannotationsPackageImpl() {
		super(eNS_URI, FieldofactivityannotationsFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link FieldofactivityannotationsPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static FieldofactivityannotationsPackage init() {
		if (isInited) return (FieldofactivityannotationsPackage)EPackage.Registry.INSTANCE.getEPackage(FieldofactivityannotationsPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredFieldofactivityannotationsPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		FieldofactivityannotationsPackageImpl theFieldofactivityannotationsPackage = registeredFieldofactivityannotationsPackage instanceof FieldofactivityannotationsPackageImpl ? (FieldofactivityannotationsPackageImpl)registeredFieldofactivityannotationsPackage : new FieldofactivityannotationsPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		HardwarePackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theFieldofactivityannotationsPackage.createPackageContents();

		// Initialize created meta-data
		theFieldofactivityannotationsPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theFieldofactivityannotationsPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(FieldofactivityannotationsPackage.eNS_URI, theFieldofactivityannotationsPackage);
		return theFieldofactivityannotationsPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getASFieldOfActivityAnnotationRepository() {
		return asFieldOfActivityAnnotationRepositoryEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getASFieldOfActivityAnnotationRepository_Annotations() {
		return (EReference)asFieldOfActivityAnnotationRepositoryEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getElementActivityAnnotation() {
		return elementActivityAnnotationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getElementActivityAnnotation_AnnotatedElement() {
		return (EReference)elementActivityAnnotationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getElementActivityAnnotation_Artifacts() {
		return (EReference)elementActivityAnnotationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getActivityArtifact() {
		return activityArtifactEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getActivityArtifact_ResponsibleRole() {
		return (EAttribute)activityArtifactEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getActivityArtifact_ToolChain() {
		return (EAttribute)activityArtifactEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getFlashImage() {
		return flashImageEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getBusMatrix() {
		return busMatrixEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getGatewayConfig() {
		return gatewayConfigEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getHarnessDrawing() {
		return harnessDrawingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getDiagnosticSpec() {
		return diagnosticSpecEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCalibration() {
		return calibrationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getResidualBusSimulation() {
		return residualBusSimulationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getHilSetup() {
		return hilSetupEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTestCase() {
		return testCaseEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getPowerDistributionSchematic() {
		return powerDistributionSchematicEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSafetyCase() {
		return safetyCaseEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSecurityCase() {
		return securityCaseEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getKeyMaterial() {
		return keyMaterialEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getServiceInterfaceDescription() {
		return serviceInterfaceDescriptionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getASRole() {
		return asRoleEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FieldofactivityannotationsFactory getFieldofactivityannotationsFactory() {
		return (FieldofactivityannotationsFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		asFieldOfActivityAnnotationRepositoryEClass = createEClass(AS_FIELD_OF_ACTIVITY_ANNOTATION_REPOSITORY);
		createEReference(asFieldOfActivityAnnotationRepositoryEClass, AS_FIELD_OF_ACTIVITY_ANNOTATION_REPOSITORY__ANNOTATIONS);

		elementActivityAnnotationEClass = createEClass(ELEMENT_ACTIVITY_ANNOTATION);
		createEReference(elementActivityAnnotationEClass, ELEMENT_ACTIVITY_ANNOTATION__ANNOTATED_ELEMENT);
		createEReference(elementActivityAnnotationEClass, ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS);

		activityArtifactEClass = createEClass(ACTIVITY_ARTIFACT);
		createEAttribute(activityArtifactEClass, ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE);
		createEAttribute(activityArtifactEClass, ACTIVITY_ARTIFACT__TOOL_CHAIN);

		flashImageEClass = createEClass(FLASH_IMAGE);

		busMatrixEClass = createEClass(BUS_MATRIX);

		gatewayConfigEClass = createEClass(GATEWAY_CONFIG);

		harnessDrawingEClass = createEClass(HARNESS_DRAWING);

		diagnosticSpecEClass = createEClass(DIAGNOSTIC_SPEC);

		calibrationEClass = createEClass(CALIBRATION);

		residualBusSimulationEClass = createEClass(RESIDUAL_BUS_SIMULATION);

		hilSetupEClass = createEClass(HIL_SETUP);

		testCaseEClass = createEClass(TEST_CASE);

		powerDistributionSchematicEClass = createEClass(POWER_DISTRIBUTION_SCHEMATIC);

		safetyCaseEClass = createEClass(SAFETY_CASE);

		securityCaseEClass = createEClass(SECURITY_CASE);

		keyMaterialEClass = createEClass(KEY_MATERIAL);

		serviceInterfaceDescriptionEClass = createEClass(SERVICE_INTERFACE_DESCRIPTION);

		// Create enums
		asRoleEEnum = createEEnum(AS_ROLE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		HardwarePackage theHardwarePackage = (HardwarePackage)EPackage.Registry.INSTANCE.getEPackage(HardwarePackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		asFieldOfActivityAnnotationRepositoryEClass.getESuperTypes().add(theHardwarePackage.getEntity());
		elementActivityAnnotationEClass.getESuperTypes().add(theHardwarePackage.getEntity());
		activityArtifactEClass.getESuperTypes().add(theHardwarePackage.getEntity());
		flashImageEClass.getESuperTypes().add(this.getActivityArtifact());
		busMatrixEClass.getESuperTypes().add(this.getActivityArtifact());
		gatewayConfigEClass.getESuperTypes().add(this.getActivityArtifact());
		harnessDrawingEClass.getESuperTypes().add(this.getActivityArtifact());
		diagnosticSpecEClass.getESuperTypes().add(this.getActivityArtifact());
		calibrationEClass.getESuperTypes().add(this.getActivityArtifact());
		residualBusSimulationEClass.getESuperTypes().add(this.getActivityArtifact());
		hilSetupEClass.getESuperTypes().add(this.getActivityArtifact());
		testCaseEClass.getESuperTypes().add(this.getActivityArtifact());
		powerDistributionSchematicEClass.getESuperTypes().add(this.getActivityArtifact());
		safetyCaseEClass.getESuperTypes().add(this.getActivityArtifact());
		securityCaseEClass.getESuperTypes().add(this.getActivityArtifact());
		keyMaterialEClass.getESuperTypes().add(this.getActivityArtifact());
		serviceInterfaceDescriptionEClass.getESuperTypes().add(this.getActivityArtifact());

		// Initialize classes, features, and operations; add parameters
		initEClass(asFieldOfActivityAnnotationRepositoryEClass, ASFieldOfActivityAnnotationRepository.class, "ASFieldOfActivityAnnotationRepository", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getASFieldOfActivityAnnotationRepository_Annotations(), this.getElementActivityAnnotation(), null, "annotations", null, 0, -1, ASFieldOfActivityAnnotationRepository.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(elementActivityAnnotationEClass, ElementActivityAnnotation.class, "ElementActivityAnnotation", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getElementActivityAnnotation_AnnotatedElement(), theHardwarePackage.getEntity(), null, "annotatedElement", null, 1, 1, ElementActivityAnnotation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getElementActivityAnnotation_Artifacts(), this.getActivityArtifact(), null, "artifacts", null, 0, -1, ElementActivityAnnotation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(activityArtifactEClass, ActivityArtifact.class, "ActivityArtifact", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getActivityArtifact_ResponsibleRole(), this.getASRole(), "responsibleRole", null, 0, 1, ActivityArtifact.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getActivityArtifact_ToolChain(), ecorePackage.getEString(), "toolChain", null, 0, 1, ActivityArtifact.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(flashImageEClass, FlashImage.class, "FlashImage", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(busMatrixEClass, BusMatrix.class, "BusMatrix", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(gatewayConfigEClass, GatewayConfig.class, "GatewayConfig", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(harnessDrawingEClass, HarnessDrawing.class, "HarnessDrawing", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(diagnosticSpecEClass, DiagnosticSpec.class, "DiagnosticSpec", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(calibrationEClass, Calibration.class, "Calibration", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(residualBusSimulationEClass, ResidualBusSimulation.class, "ResidualBusSimulation", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(hilSetupEClass, HilSetup.class, "HilSetup", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(testCaseEClass, TestCase.class, "TestCase", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(powerDistributionSchematicEClass, PowerDistributionSchematic.class, "PowerDistributionSchematic", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(safetyCaseEClass, SafetyCase.class, "SafetyCase", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(securityCaseEClass, SecurityCase.class, "SecurityCase", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(keyMaterialEClass, KeyMaterial.class, "KeyMaterial", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(serviceInterfaceDescriptionEClass, ServiceInterfaceDescription.class, "ServiceInterfaceDescription", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		// Initialize enums and add enum literals
		initEEnum(asRoleEEnum, ASRole.class, "ASRole");
		addEEnumLiteral(asRoleEEnum, ASRole.ECU_ENGINEER);
		addEEnumLiteral(asRoleEEnum, ASRole.BUS_ENGINEER);
		addEEnumLiteral(asRoleEEnum, ASRole.HARNESS_ENGINEER);
		addEEnumLiteral(asRoleEEnum, ASRole.DIAGNOSTIC_ENGINEER);
		addEEnumLiteral(asRoleEEnum, ASRole.CALIBRATION_ENGINEER);
		addEEnumLiteral(asRoleEEnum, ASRole.TEST_ENGINEER);
		addEEnumLiteral(asRoleEEnum, ASRole.SW_DEVELOPER);
		addEEnumLiteral(asRoleEEnum, ASRole.SAFETY_ENGINEER);
		addEEnumLiteral(asRoleEEnum, ASRole.POWER_ENGINEER);
		addEEnumLiteral(asRoleEEnum, ASRole.SECURITY_ENGINEER);
		addEEnumLiteral(asRoleEEnum, ASRole.SERVICE_ARCHITECT);

		// Create resource
		createResource(eNS_URI);
	}

} //FieldofactivityannotationsPackageImpl
