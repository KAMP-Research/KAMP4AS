/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Actuator;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Modify Actuator</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator#isReplaced <em>Replaced</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator#isRecalibrationRequired <em>Recalibration Required</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyActuator()
 * @model
 * @generated
 */
public interface ASModifyActuator extends AbstractModification<Actuator, EObject> {
	/**
	 * Returns the value of the '<em><b>Replaced</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Replaced</em>' attribute.
	 * @see #setReplaced(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyActuator_Replaced()
	 * @model
	 * @generated
	 */
	boolean isReplaced();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator#isReplaced <em>Replaced</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Replaced</em>' attribute.
	 * @see #isReplaced()
	 * @generated
	 */
	void setReplaced(boolean value);

	/**
	 * Returns the value of the '<em><b>Recalibration Required</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Recalibration Required</em>' attribute.
	 * @see #setRecalibrationRequired(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyActuator_RecalibrationRequired()
	 * @model
	 * @generated
	 */
	boolean isRecalibrationRequired();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator#isRecalibrationRequired <em>Recalibration Required</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Recalibration Required</em>' attribute.
	 * @see #isRecalibrationRequired()
	 * @generated
	 */
	void setRecalibrationRequired(boolean value);

} // ASModifyActuator
