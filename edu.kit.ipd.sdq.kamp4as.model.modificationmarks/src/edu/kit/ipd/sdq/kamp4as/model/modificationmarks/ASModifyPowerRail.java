/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;

import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Modify Power Rail</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail#isNeedsFuseReview <em>Needs Fuse Review</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail#isNeedsWiringReview <em>Needs Wiring Review</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyPowerRail()
 * @model
 * @generated
 */
public interface ASModifyPowerRail extends AbstractModification<PowerRail, EObject> {
	/**
	 * Returns the value of the '<em><b>Needs Fuse Review</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Fuse Review</em>' attribute.
	 * @see #setNeedsFuseReview(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyPowerRail_NeedsFuseReview()
	 * @model
	 * @generated
	 */
	boolean isNeedsFuseReview();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail#isNeedsFuseReview <em>Needs Fuse Review</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Fuse Review</em>' attribute.
	 * @see #isNeedsFuseReview()
	 * @generated
	 */
	void setNeedsFuseReview(boolean value);

	/**
	 * Returns the value of the '<em><b>Needs Wiring Review</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Wiring Review</em>' attribute.
	 * @see #setNeedsWiringReview(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyPowerRail_NeedsWiringReview()
	 * @model
	 * @generated
	 */
	boolean isNeedsWiringReview();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail#isNeedsWiringReview <em>Needs Wiring Review</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Wiring Review</em>' attribute.
	 * @see #isNeedsWiringReview()
	 * @generated
	 */
	void setNeedsWiringReview(boolean value);

} // ASModifyPowerRail
