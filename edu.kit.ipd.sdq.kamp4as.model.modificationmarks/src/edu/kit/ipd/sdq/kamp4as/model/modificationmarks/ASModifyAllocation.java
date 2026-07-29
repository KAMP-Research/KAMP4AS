/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;

import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Modify Allocation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation#getViolationType <em>Violation Type</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyAllocation()
 * @model
 * @generated
 */
public interface ASModifyAllocation extends AbstractModification<AllocationEntry, EObject> {
	/**
	 * Returns the value of the '<em><b>Violation Type</b></em>' attribute.
	 * The literals are from the enumeration {@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Violation Type</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType
	 * @see #setViolationType(ConstraintViolationType)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyAllocation_ViolationType()
	 * @model
	 * @generated
	 */
	ConstraintViolationType getViolationType();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation#getViolationType <em>Violation Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Violation Type</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType
	 * @see #getViolationType()
	 * @generated
	 */
	void setViolationType(ConstraintViolationType value);

} // ASModifyAllocation
