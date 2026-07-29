/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;

import edu.kit.ipd.sdq.kamp4as.model.hardware.DCU;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Modify Dcu</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu#isNeedsReflash <em>Needs Reflash</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu#isNeedsSafetyReassessment <em>Needs Safety Reassessment</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyDcu()
 * @model
 * @generated
 */
public interface ASModifyDcu extends AbstractModification<DCU, EObject> {
	/**
	 * Returns the value of the '<em><b>Needs Reflash</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Reflash</em>' attribute.
	 * @see #setNeedsReflash(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyDcu_NeedsReflash()
	 * @model
	 * @generated
	 */
	boolean isNeedsReflash();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu#isNeedsReflash <em>Needs Reflash</em>}' attribute.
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
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyDcu_NeedsSafetyReassessment()
	 * @model
	 * @generated
	 */
	boolean isNeedsSafetyReassessment();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu#isNeedsSafetyReassessment <em>Needs Safety Reassessment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Safety Reassessment</em>' attribute.
	 * @see #isNeedsSafetyReassessment()
	 * @generated
	 */
	void setNeedsSafetyReassessment(boolean value);

} // ASModifyDcu
