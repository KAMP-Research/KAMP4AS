/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.impl.AbstractModificationImpl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.DCU;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AS Modify Dcu</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyDcuImpl#isNeedsReflash <em>Needs Reflash</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyDcuImpl#isNeedsSafetyReassessment <em>Needs Safety Reassessment</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ASModifyDcuImpl extends AbstractModificationImpl<DCU, EObject> implements ASModifyDcu {
	/**
	 * The default value of the '{@link #isNeedsReflash() <em>Needs Reflash</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsReflash()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NEEDS_REFLASH_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNeedsReflash() <em>Needs Reflash</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsReflash()
	 * @generated
	 * @ordered
	 */
	protected boolean needsReflash = NEEDS_REFLASH_EDEFAULT;

	/**
	 * The default value of the '{@link #isNeedsSafetyReassessment() <em>Needs Safety Reassessment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsSafetyReassessment()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NEEDS_SAFETY_REASSESSMENT_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNeedsSafetyReassessment() <em>Needs Safety Reassessment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsSafetyReassessment()
	 * @generated
	 * @ordered
	 */
	protected boolean needsSafetyReassessment = NEEDS_SAFETY_REASSESSMENT_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ASModifyDcuImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ModificationmarksPackage.Literals.AS_MODIFY_DCU;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * This is specialized for the more specific type known in this context.
	 * @generated
	 */
	@Override
	public void setAffectedElement(DCU newAffectedElement) {
		super.setAffectedElement(newAffectedElement);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNeedsReflash() {
		return needsReflash;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNeedsReflash(boolean newNeedsReflash) {
		boolean oldNeedsReflash = needsReflash;
		needsReflash = newNeedsReflash;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_DCU__NEEDS_REFLASH, oldNeedsReflash, needsReflash));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNeedsSafetyReassessment() {
		return needsSafetyReassessment;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNeedsSafetyReassessment(boolean newNeedsSafetyReassessment) {
		boolean oldNeedsSafetyReassessment = needsSafetyReassessment;
		needsSafetyReassessment = newNeedsSafetyReassessment;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_DCU__NEEDS_SAFETY_REASSESSMENT, oldNeedsSafetyReassessment, needsSafetyReassessment));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_DCU__NEEDS_REFLASH:
				return isNeedsReflash();
			case ModificationmarksPackage.AS_MODIFY_DCU__NEEDS_SAFETY_REASSESSMENT:
				return isNeedsSafetyReassessment();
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
			case ModificationmarksPackage.AS_MODIFY_DCU__NEEDS_REFLASH:
				setNeedsReflash((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_DCU__NEEDS_SAFETY_REASSESSMENT:
				setNeedsSafetyReassessment((Boolean)newValue);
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
			case ModificationmarksPackage.AS_MODIFY_DCU__NEEDS_REFLASH:
				setNeedsReflash(NEEDS_REFLASH_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_DCU__NEEDS_SAFETY_REASSESSMENT:
				setNeedsSafetyReassessment(NEEDS_SAFETY_REASSESSMENT_EDEFAULT);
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
			case ModificationmarksPackage.AS_MODIFY_DCU__NEEDS_REFLASH:
				return needsReflash != NEEDS_REFLASH_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_DCU__NEEDS_SAFETY_REASSESSMENT:
				return needsSafetyReassessment != NEEDS_SAFETY_REASSESSMENT_EDEFAULT;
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
		result.append(" (needsReflash: ");
		result.append(needsReflash);
		result.append(", needsSafetyReassessment: ");
		result.append(needsSafetyReassessment);
		result.append(')');
		return result.toString();
	}

} //ASModifyDcuImpl
