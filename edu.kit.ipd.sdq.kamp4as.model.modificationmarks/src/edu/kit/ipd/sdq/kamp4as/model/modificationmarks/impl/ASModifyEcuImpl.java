/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.impl.AbstractModificationImpl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.ECU;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AS Modify Ecu</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyEcuImpl#isReplaced <em>Replaced</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyEcuImpl#isNeedsReflash <em>Needs Reflash</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyEcuImpl#isNeedsSafetyReassessment <em>Needs Safety Reassessment</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ASModifyEcuImpl extends AbstractModificationImpl<ECU, EObject> implements ASModifyEcu {
	/**
	 * The default value of the '{@link #isReplaced() <em>Replaced</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isReplaced()
	 * @generated
	 * @ordered
	 */
	protected static final boolean REPLACED_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isReplaced() <em>Replaced</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isReplaced()
	 * @generated
	 * @ordered
	 */
	protected boolean replaced = REPLACED_EDEFAULT;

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
	protected ASModifyEcuImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ModificationmarksPackage.Literals.AS_MODIFY_ECU;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * This is specialized for the more specific type known in this context.
	 * @generated
	 */
	@Override
	public void setAffectedElement(ECU newAffectedElement) {
		super.setAffectedElement(newAffectedElement);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isReplaced() {
		return replaced;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setReplaced(boolean newReplaced) {
		boolean oldReplaced = replaced;
		replaced = newReplaced;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_ECU__REPLACED, oldReplaced, replaced));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_ECU__NEEDS_REFLASH, oldNeedsReflash, needsReflash));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_ECU__NEEDS_SAFETY_REASSESSMENT, oldNeedsSafetyReassessment, needsSafetyReassessment));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_ECU__REPLACED:
				return isReplaced();
			case ModificationmarksPackage.AS_MODIFY_ECU__NEEDS_REFLASH:
				return isNeedsReflash();
			case ModificationmarksPackage.AS_MODIFY_ECU__NEEDS_SAFETY_REASSESSMENT:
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
			case ModificationmarksPackage.AS_MODIFY_ECU__REPLACED:
				setReplaced((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_ECU__NEEDS_REFLASH:
				setNeedsReflash((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_ECU__NEEDS_SAFETY_REASSESSMENT:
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
			case ModificationmarksPackage.AS_MODIFY_ECU__REPLACED:
				setReplaced(REPLACED_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_ECU__NEEDS_REFLASH:
				setNeedsReflash(NEEDS_REFLASH_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_ECU__NEEDS_SAFETY_REASSESSMENT:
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
			case ModificationmarksPackage.AS_MODIFY_ECU__REPLACED:
				return replaced != REPLACED_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_ECU__NEEDS_REFLASH:
				return needsReflash != NEEDS_REFLASH_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_ECU__NEEDS_SAFETY_REASSESSMENT:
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
		result.append(" (replaced: ");
		result.append(replaced);
		result.append(", needsReflash: ");
		result.append(needsReflash);
		result.append(", needsSafetyReassessment: ");
		result.append(needsSafetyReassessment);
		result.append(')');
		return result.toString();
	}

} //ASModifyEcuImpl
