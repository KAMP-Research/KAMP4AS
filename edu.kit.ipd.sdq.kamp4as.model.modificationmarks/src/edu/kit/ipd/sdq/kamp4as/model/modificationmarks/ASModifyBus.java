/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Modify Bus</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus#isProtocolChange <em>Protocol Change</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus#isNeedsMatrixRegeneration <em>Needs Matrix Regeneration</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus#isNeedsTimingReview <em>Needs Timing Review</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyBus()
 * @model
 * @generated
 */
public interface ASModifyBus extends AbstractModification<Bus, EObject> {
	/**
	 * Returns the value of the '<em><b>Protocol Change</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Protocol Change</em>' attribute.
	 * @see #setProtocolChange(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyBus_ProtocolChange()
	 * @model
	 * @generated
	 */
	boolean isProtocolChange();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus#isProtocolChange <em>Protocol Change</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Protocol Change</em>' attribute.
	 * @see #isProtocolChange()
	 * @generated
	 */
	void setProtocolChange(boolean value);

	/**
	 * Returns the value of the '<em><b>Needs Matrix Regeneration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Matrix Regeneration</em>' attribute.
	 * @see #setNeedsMatrixRegeneration(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyBus_NeedsMatrixRegeneration()
	 * @model
	 * @generated
	 */
	boolean isNeedsMatrixRegeneration();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus#isNeedsMatrixRegeneration <em>Needs Matrix Regeneration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Matrix Regeneration</em>' attribute.
	 * @see #isNeedsMatrixRegeneration()
	 * @generated
	 */
	void setNeedsMatrixRegeneration(boolean value);

	/**
	 * Returns the value of the '<em><b>Needs Timing Review</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Timing Review</em>' attribute.
	 * @see #setNeedsTimingReview(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyBus_NeedsTimingReview()
	 * @model
	 * @generated
	 */
	boolean isNeedsTimingReview();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus#isNeedsTimingReview <em>Needs Timing Review</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Timing Review</em>' attribute.
	 * @see #isNeedsTimingReview()
	 * @generated
	 */
	void setNeedsTimingReview(boolean value);

} // ASModifyBus
