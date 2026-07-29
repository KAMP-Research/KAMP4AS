/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.impl.AbstractModificationImpl;

import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ConstraintViolationType;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AS Modify Allocation</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyAllocationImpl#getViolationType <em>Violation Type</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ASModifyAllocationImpl extends AbstractModificationImpl<AllocationEntry, EObject> implements ASModifyAllocation {
	/**
	 * The default value of the '{@link #getViolationType() <em>Violation Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getViolationType()
	 * @generated
	 * @ordered
	 */
	protected static final ConstraintViolationType VIOLATION_TYPE_EDEFAULT = ConstraintViolationType.NONE;

	/**
	 * The cached value of the '{@link #getViolationType() <em>Violation Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getViolationType()
	 * @generated
	 * @ordered
	 */
	protected ConstraintViolationType violationType = VIOLATION_TYPE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ASModifyAllocationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ModificationmarksPackage.Literals.AS_MODIFY_ALLOCATION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * This is specialized for the more specific type known in this context.
	 * @generated
	 */
	@Override
	public void setAffectedElement(AllocationEntry newAffectedElement) {
		super.setAffectedElement(newAffectedElement);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ConstraintViolationType getViolationType() {
		return violationType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setViolationType(ConstraintViolationType newViolationType) {
		ConstraintViolationType oldViolationType = violationType;
		violationType = newViolationType == null ? VIOLATION_TYPE_EDEFAULT : newViolationType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_ALLOCATION__VIOLATION_TYPE, oldViolationType, violationType));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_ALLOCATION__VIOLATION_TYPE:
				return getViolationType();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_ALLOCATION__VIOLATION_TYPE:
				setViolationType((ConstraintViolationType)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_ALLOCATION__VIOLATION_TYPE:
				setViolationType(VIOLATION_TYPE_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_ALLOCATION__VIOLATION_TYPE:
				return violationType != VIOLATION_TYPE_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (violationType: ");
		result.append(violationType);
		result.append(')');
		return result.toString();
	}

} //ASModifyAllocationImpl
