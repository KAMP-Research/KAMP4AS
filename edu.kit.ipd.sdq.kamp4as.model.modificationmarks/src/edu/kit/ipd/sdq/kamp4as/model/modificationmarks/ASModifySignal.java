/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Modify Signal</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isSemanticChange <em>Semantic Change</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isNeedsMatrixRegeneration <em>Needs Matrix Regeneration</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isTimingChange <em>Timing Change</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isNeedsSecurityReassessment <em>Needs Security Reassessment</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isDeadlineViolated <em>Deadline Violated</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifySignal()
 * @model
 * @generated
 */
public interface ASModifySignal extends AbstractModification<Signal, EObject> {
	/**
	 * Returns the value of the '<em><b>Semantic Change</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Semantic Change</em>' attribute.
	 * @see #setSemanticChange(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifySignal_SemanticChange()
	 * @model
	 * @generated
	 */
	boolean isSemanticChange();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isSemanticChange <em>Semantic Change</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Semantic Change</em>' attribute.
	 * @see #isSemanticChange()
	 * @generated
	 */
	void setSemanticChange(boolean value);

	/**
	 * Returns the value of the '<em><b>Needs Matrix Regeneration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Matrix Regeneration</em>' attribute.
	 * @see #setNeedsMatrixRegeneration(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifySignal_NeedsMatrixRegeneration()
	 * @model
	 * @generated
	 */
	boolean isNeedsMatrixRegeneration();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isNeedsMatrixRegeneration <em>Needs Matrix Regeneration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Matrix Regeneration</em>' attribute.
	 * @see #isNeedsMatrixRegeneration()
	 * @generated
	 */
	void setNeedsMatrixRegeneration(boolean value);

	/**
	 * Returns the value of the '<em><b>Timing Change</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Timing Change</em>' attribute.
	 * @see #setTimingChange(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifySignal_TimingChange()
	 * @model
	 * @generated
	 */
	boolean isTimingChange();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isTimingChange <em>Timing Change</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Timing Change</em>' attribute.
	 * @see #isTimingChange()
	 * @generated
	 */
	void setTimingChange(boolean value);

	/**
	 * Returns the value of the '<em><b>Needs Security Reassessment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Security Reassessment</em>' attribute.
	 * @see #setNeedsSecurityReassessment(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifySignal_NeedsSecurityReassessment()
	 * @model
	 * @generated
	 */
	boolean isNeedsSecurityReassessment();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isNeedsSecurityReassessment <em>Needs Security Reassessment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Security Reassessment</em>' attribute.
	 * @see #isNeedsSecurityReassessment()
	 * @generated
	 */
	void setNeedsSecurityReassessment(boolean value);

	/**
	 * Returns the value of the '<em><b>Deadline Violated</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Deadline Violated</em>' attribute.
	 * @see #setDeadlineViolated(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifySignal_DeadlineViolated()
	 * @model
	 * @generated
	 */
	boolean isDeadlineViolated();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal#isDeadlineViolated <em>Deadline Violated</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Deadline Violated</em>' attribute.
	 * @see #isDeadlineViolated()
	 * @generated
	 */
	void setDeadlineViolated(boolean value);

} // ASModifySignal
