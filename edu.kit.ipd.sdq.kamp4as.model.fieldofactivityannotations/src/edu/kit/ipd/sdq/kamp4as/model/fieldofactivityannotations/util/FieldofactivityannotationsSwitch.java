/**
 */
package edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.util;

import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.*;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Entity;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Identifier;
import edu.kit.ipd.sdq.kamp4as.model.hardware.NamedElement;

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
 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage
 * @generated
 */
public class FieldofactivityannotationsSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static FieldofactivityannotationsPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public FieldofactivityannotationsSwitch() {
		if (modelPackage == null) {
			modelPackage = FieldofactivityannotationsPackage.eINSTANCE;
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
			case FieldofactivityannotationsPackage.AS_FIELD_OF_ACTIVITY_ANNOTATION_REPOSITORY: {
				ASFieldOfActivityAnnotationRepository asFieldOfActivityAnnotationRepository = (ASFieldOfActivityAnnotationRepository)theEObject;
				T result = caseASFieldOfActivityAnnotationRepository(asFieldOfActivityAnnotationRepository);
				if (result == null) result = caseEntity(asFieldOfActivityAnnotationRepository);
				if (result == null) result = caseNamedElement(asFieldOfActivityAnnotationRepository);
				if (result == null) result = caseIdentifier(asFieldOfActivityAnnotationRepository);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.ELEMENT_ACTIVITY_ANNOTATION: {
				ElementActivityAnnotation elementActivityAnnotation = (ElementActivityAnnotation)theEObject;
				T result = caseElementActivityAnnotation(elementActivityAnnotation);
				if (result == null) result = caseEntity(elementActivityAnnotation);
				if (result == null) result = caseNamedElement(elementActivityAnnotation);
				if (result == null) result = caseIdentifier(elementActivityAnnotation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.ACTIVITY_ARTIFACT: {
				ActivityArtifact activityArtifact = (ActivityArtifact)theEObject;
				T result = caseActivityArtifact(activityArtifact);
				if (result == null) result = caseEntity(activityArtifact);
				if (result == null) result = caseNamedElement(activityArtifact);
				if (result == null) result = caseIdentifier(activityArtifact);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.FLASH_IMAGE: {
				FlashImage flashImage = (FlashImage)theEObject;
				T result = caseFlashImage(flashImage);
				if (result == null) result = caseActivityArtifact(flashImage);
				if (result == null) result = caseEntity(flashImage);
				if (result == null) result = caseNamedElement(flashImage);
				if (result == null) result = caseIdentifier(flashImage);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.BUS_MATRIX: {
				BusMatrix busMatrix = (BusMatrix)theEObject;
				T result = caseBusMatrix(busMatrix);
				if (result == null) result = caseActivityArtifact(busMatrix);
				if (result == null) result = caseEntity(busMatrix);
				if (result == null) result = caseNamedElement(busMatrix);
				if (result == null) result = caseIdentifier(busMatrix);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.GATEWAY_CONFIG: {
				GatewayConfig gatewayConfig = (GatewayConfig)theEObject;
				T result = caseGatewayConfig(gatewayConfig);
				if (result == null) result = caseActivityArtifact(gatewayConfig);
				if (result == null) result = caseEntity(gatewayConfig);
				if (result == null) result = caseNamedElement(gatewayConfig);
				if (result == null) result = caseIdentifier(gatewayConfig);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.HARNESS_DRAWING: {
				HarnessDrawing harnessDrawing = (HarnessDrawing)theEObject;
				T result = caseHarnessDrawing(harnessDrawing);
				if (result == null) result = caseActivityArtifact(harnessDrawing);
				if (result == null) result = caseEntity(harnessDrawing);
				if (result == null) result = caseNamedElement(harnessDrawing);
				if (result == null) result = caseIdentifier(harnessDrawing);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.DIAGNOSTIC_SPEC: {
				DiagnosticSpec diagnosticSpec = (DiagnosticSpec)theEObject;
				T result = caseDiagnosticSpec(diagnosticSpec);
				if (result == null) result = caseActivityArtifact(diagnosticSpec);
				if (result == null) result = caseEntity(diagnosticSpec);
				if (result == null) result = caseNamedElement(diagnosticSpec);
				if (result == null) result = caseIdentifier(diagnosticSpec);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.CALIBRATION: {
				Calibration calibration = (Calibration)theEObject;
				T result = caseCalibration(calibration);
				if (result == null) result = caseActivityArtifact(calibration);
				if (result == null) result = caseEntity(calibration);
				if (result == null) result = caseNamedElement(calibration);
				if (result == null) result = caseIdentifier(calibration);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.RESIDUAL_BUS_SIMULATION: {
				ResidualBusSimulation residualBusSimulation = (ResidualBusSimulation)theEObject;
				T result = caseResidualBusSimulation(residualBusSimulation);
				if (result == null) result = caseActivityArtifact(residualBusSimulation);
				if (result == null) result = caseEntity(residualBusSimulation);
				if (result == null) result = caseNamedElement(residualBusSimulation);
				if (result == null) result = caseIdentifier(residualBusSimulation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.HIL_SETUP: {
				HilSetup hilSetup = (HilSetup)theEObject;
				T result = caseHilSetup(hilSetup);
				if (result == null) result = caseActivityArtifact(hilSetup);
				if (result == null) result = caseEntity(hilSetup);
				if (result == null) result = caseNamedElement(hilSetup);
				if (result == null) result = caseIdentifier(hilSetup);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.TEST_CASE: {
				TestCase testCase = (TestCase)theEObject;
				T result = caseTestCase(testCase);
				if (result == null) result = caseActivityArtifact(testCase);
				if (result == null) result = caseEntity(testCase);
				if (result == null) result = caseNamedElement(testCase);
				if (result == null) result = caseIdentifier(testCase);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.POWER_DISTRIBUTION_SCHEMATIC: {
				PowerDistributionSchematic powerDistributionSchematic = (PowerDistributionSchematic)theEObject;
				T result = casePowerDistributionSchematic(powerDistributionSchematic);
				if (result == null) result = caseActivityArtifact(powerDistributionSchematic);
				if (result == null) result = caseEntity(powerDistributionSchematic);
				if (result == null) result = caseNamedElement(powerDistributionSchematic);
				if (result == null) result = caseIdentifier(powerDistributionSchematic);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.SAFETY_CASE: {
				SafetyCase safetyCase = (SafetyCase)theEObject;
				T result = caseSafetyCase(safetyCase);
				if (result == null) result = caseActivityArtifact(safetyCase);
				if (result == null) result = caseEntity(safetyCase);
				if (result == null) result = caseNamedElement(safetyCase);
				if (result == null) result = caseIdentifier(safetyCase);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.SECURITY_CASE: {
				SecurityCase securityCase = (SecurityCase)theEObject;
				T result = caseSecurityCase(securityCase);
				if (result == null) result = caseActivityArtifact(securityCase);
				if (result == null) result = caseEntity(securityCase);
				if (result == null) result = caseNamedElement(securityCase);
				if (result == null) result = caseIdentifier(securityCase);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.KEY_MATERIAL: {
				KeyMaterial keyMaterial = (KeyMaterial)theEObject;
				T result = caseKeyMaterial(keyMaterial);
				if (result == null) result = caseActivityArtifact(keyMaterial);
				if (result == null) result = caseEntity(keyMaterial);
				if (result == null) result = caseNamedElement(keyMaterial);
				if (result == null) result = caseIdentifier(keyMaterial);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case FieldofactivityannotationsPackage.SERVICE_INTERFACE_DESCRIPTION: {
				ServiceInterfaceDescription serviceInterfaceDescription = (ServiceInterfaceDescription)theEObject;
				T result = caseServiceInterfaceDescription(serviceInterfaceDescription);
				if (result == null) result = caseActivityArtifact(serviceInterfaceDescription);
				if (result == null) result = caseEntity(serviceInterfaceDescription);
				if (result == null) result = caseNamedElement(serviceInterfaceDescription);
				if (result == null) result = caseIdentifier(serviceInterfaceDescription);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AS Field Of Activity Annotation Repository</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AS Field Of Activity Annotation Repository</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseASFieldOfActivityAnnotationRepository(ASFieldOfActivityAnnotationRepository object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Element Activity Annotation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Element Activity Annotation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseElementActivityAnnotation(ElementActivityAnnotation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Activity Artifact</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Activity Artifact</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseActivityArtifact(ActivityArtifact object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Flash Image</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Flash Image</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFlashImage(FlashImage object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bus Matrix</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bus Matrix</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBusMatrix(BusMatrix object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Gateway Config</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Gateway Config</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGatewayConfig(GatewayConfig object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Harness Drawing</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Harness Drawing</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseHarnessDrawing(HarnessDrawing object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Diagnostic Spec</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Diagnostic Spec</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDiagnosticSpec(DiagnosticSpec object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Calibration</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Calibration</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCalibration(Calibration object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Residual Bus Simulation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Residual Bus Simulation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseResidualBusSimulation(ResidualBusSimulation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Hil Setup</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Hil Setup</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseHilSetup(HilSetup object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Test Case</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Test Case</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTestCase(TestCase object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Power Distribution Schematic</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Power Distribution Schematic</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePowerDistributionSchematic(PowerDistributionSchematic object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Safety Case</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Safety Case</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSafetyCase(SafetyCase object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Security Case</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Security Case</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSecurityCase(SecurityCase object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Key Material</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Key Material</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseKeyMaterial(KeyMaterial object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Service Interface Description</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Service Interface Description</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseServiceInterfaceDescription(ServiceInterfaceDescription object) {
		return null;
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

} //FieldofactivityannotationsSwitch
