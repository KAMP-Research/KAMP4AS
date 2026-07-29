/**
 */
package edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl;

import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.*;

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
public class FieldofactivityannotationsFactoryImpl extends EFactoryImpl implements FieldofactivityannotationsFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static FieldofactivityannotationsFactory init() {
		try {
			FieldofactivityannotationsFactory theFieldofactivityannotationsFactory = (FieldofactivityannotationsFactory)EPackage.Registry.INSTANCE.getEFactory(FieldofactivityannotationsPackage.eNS_URI);
			if (theFieldofactivityannotationsFactory != null) {
				return theFieldofactivityannotationsFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new FieldofactivityannotationsFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public FieldofactivityannotationsFactoryImpl() {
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
			case FieldofactivityannotationsPackage.AS_FIELD_OF_ACTIVITY_ANNOTATION_REPOSITORY: return createASFieldOfActivityAnnotationRepository();
			case FieldofactivityannotationsPackage.ELEMENT_ACTIVITY_ANNOTATION: return createElementActivityAnnotation();
			case FieldofactivityannotationsPackage.FLASH_IMAGE: return createFlashImage();
			case FieldofactivityannotationsPackage.BUS_MATRIX: return createBusMatrix();
			case FieldofactivityannotationsPackage.GATEWAY_CONFIG: return createGatewayConfig();
			case FieldofactivityannotationsPackage.HARNESS_DRAWING: return createHarnessDrawing();
			case FieldofactivityannotationsPackage.DIAGNOSTIC_SPEC: return createDiagnosticSpec();
			case FieldofactivityannotationsPackage.CALIBRATION: return createCalibration();
			case FieldofactivityannotationsPackage.RESIDUAL_BUS_SIMULATION: return createResidualBusSimulation();
			case FieldofactivityannotationsPackage.HIL_SETUP: return createHilSetup();
			case FieldofactivityannotationsPackage.TEST_CASE: return createTestCase();
			case FieldofactivityannotationsPackage.POWER_DISTRIBUTION_SCHEMATIC: return createPowerDistributionSchematic();
			case FieldofactivityannotationsPackage.SAFETY_CASE: return createSafetyCase();
			case FieldofactivityannotationsPackage.SECURITY_CASE: return createSecurityCase();
			case FieldofactivityannotationsPackage.KEY_MATERIAL: return createKeyMaterial();
			case FieldofactivityannotationsPackage.SERVICE_INTERFACE_DESCRIPTION: return createServiceInterfaceDescription();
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
			case FieldofactivityannotationsPackage.AS_ROLE:
				return createASRoleFromString(eDataType, initialValue);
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
			case FieldofactivityannotationsPackage.AS_ROLE:
				return convertASRoleToString(eDataType, instanceValue);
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
	public ASFieldOfActivityAnnotationRepository createASFieldOfActivityAnnotationRepository() {
		ASFieldOfActivityAnnotationRepositoryImpl asFieldOfActivityAnnotationRepository = new ASFieldOfActivityAnnotationRepositoryImpl();
		return asFieldOfActivityAnnotationRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ElementActivityAnnotation createElementActivityAnnotation() {
		ElementActivityAnnotationImpl elementActivityAnnotation = new ElementActivityAnnotationImpl();
		return elementActivityAnnotation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FlashImage createFlashImage() {
		FlashImageImpl flashImage = new FlashImageImpl();
		return flashImage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BusMatrix createBusMatrix() {
		BusMatrixImpl busMatrix = new BusMatrixImpl();
		return busMatrix;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public GatewayConfig createGatewayConfig() {
		GatewayConfigImpl gatewayConfig = new GatewayConfigImpl();
		return gatewayConfig;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HarnessDrawing createHarnessDrawing() {
		HarnessDrawingImpl harnessDrawing = new HarnessDrawingImpl();
		return harnessDrawing;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DiagnosticSpec createDiagnosticSpec() {
		DiagnosticSpecImpl diagnosticSpec = new DiagnosticSpecImpl();
		return diagnosticSpec;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Calibration createCalibration() {
		CalibrationImpl calibration = new CalibrationImpl();
		return calibration;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResidualBusSimulation createResidualBusSimulation() {
		ResidualBusSimulationImpl residualBusSimulation = new ResidualBusSimulationImpl();
		return residualBusSimulation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HilSetup createHilSetup() {
		HilSetupImpl hilSetup = new HilSetupImpl();
		return hilSetup;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TestCase createTestCase() {
		TestCaseImpl testCase = new TestCaseImpl();
		return testCase;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PowerDistributionSchematic createPowerDistributionSchematic() {
		PowerDistributionSchematicImpl powerDistributionSchematic = new PowerDistributionSchematicImpl();
		return powerDistributionSchematic;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SafetyCase createSafetyCase() {
		SafetyCaseImpl safetyCase = new SafetyCaseImpl();
		return safetyCase;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SecurityCase createSecurityCase() {
		SecurityCaseImpl securityCase = new SecurityCaseImpl();
		return securityCase;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public KeyMaterial createKeyMaterial() {
		KeyMaterialImpl keyMaterial = new KeyMaterialImpl();
		return keyMaterial;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ServiceInterfaceDescription createServiceInterfaceDescription() {
		ServiceInterfaceDescriptionImpl serviceInterfaceDescription = new ServiceInterfaceDescriptionImpl();
		return serviceInterfaceDescription;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ASRole createASRoleFromString(EDataType eDataType, String initialValue) {
		ASRole result = ASRole.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertASRoleToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FieldofactivityannotationsPackage getFieldofactivityannotationsPackage() {
		return (FieldofactivityannotationsPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static FieldofactivityannotationsPackage getPackage() {
		return FieldofactivityannotationsPackage.eINSTANCE;
	}

} //FieldofactivityannotationsFactoryImpl
