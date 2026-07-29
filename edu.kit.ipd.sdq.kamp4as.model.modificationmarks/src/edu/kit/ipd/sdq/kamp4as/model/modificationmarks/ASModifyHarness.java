/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;

import edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessSegment;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Modify Harness</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyHarness#isNeedsRewiring <em>Needs Rewiring</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyHarness()
 * @model
 * @generated
 */
public interface ASModifyHarness extends AbstractModification<HarnessSegment, EObject> {
	/**
	 * Returns the value of the '<em><b>Needs Rewiring</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Rewiring</em>' attribute.
	 * @see #setNeedsRewiring(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyHarness_NeedsRewiring()
	 * @model
	 * @generated
	 */
	boolean isNeedsRewiring();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyHarness#isNeedsRewiring <em>Needs Rewiring</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Rewiring</em>' attribute.
	 * @see #isNeedsRewiring()
	 * @generated
	 */
	void setNeedsRewiring(boolean value);

} // ASModifyHarness
