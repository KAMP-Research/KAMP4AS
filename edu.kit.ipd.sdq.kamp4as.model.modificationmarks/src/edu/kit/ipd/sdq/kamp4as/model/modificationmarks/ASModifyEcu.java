/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;

import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Modify Ecu</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu#isReplaced <em>Replaced</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu#isNeedsReflash <em>Needs Reflash</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu#isNeedsSafetyReassessment <em>Needs Safety Reassessment</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyEcu()
 * @model
 * @generated
 */
public interface ASModifyEcu extends AbstractModification<ECU, EObject> {
	/**
	 * Returns the value of the '<em><b>Replaced</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Replaced</em>' attribute.
	 * @see #setReplaced(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyEcu_Replaced()
	 * @model
	 * @generated
	 */
	boolean isReplaced();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu#isReplaced <em>Replaced</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Replaced</em>' attribute.
	 * @see #isReplaced()
	 * @generated
	 */
	void setReplaced(boolean value);

	/**
	 * Returns the value of the '<em><b>Needs Reflash</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Reflash</em>' attribute.
	 * @see #setNeedsReflash(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyEcu_NeedsReflash()
	 * @model
	 * @generated
	 */
	boolean isNeedsReflash();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu#isNeedsReflash <em>Needs Reflash</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Reflash</em>' attribute.
	 * @see #isNeedsReflash()
	 * @generated
	 */
	void setNeedsReflash(boolean value);

	/**
	 * Returns the value of the '<em><b>Needs Safety Reassessment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Safety Reassessment</em>' attribute.
	 * @see #setNeedsSafetyReassessment(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyEcu_NeedsSafetyReassessment()
	 * @model
	 * @generated
	 */
	boolean isNeedsSafetyReassessment();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu#isNeedsSafetyReassessment <em>Needs Safety Reassessment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Safety Reassessment</em>' attribute.
	 * @see #isNeedsSafetyReassessment()
	 * @generated
	 */
	void setNeedsSafetyReassessment(boolean value);

} // ASModifyEcu
