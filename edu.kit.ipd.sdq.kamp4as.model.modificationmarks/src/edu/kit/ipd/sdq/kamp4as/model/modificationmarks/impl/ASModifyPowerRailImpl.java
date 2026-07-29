/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.impl.AbstractModificationImpl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AS Modify Power Rail</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyPowerRailImpl#isNeedsFuseReview <em>Needs Fuse Review</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyPowerRailImpl#isNeedsWiringReview <em>Needs Wiring Review</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ASModifyPowerRailImpl extends AbstractModificationImpl<PowerRail, EObject> implements ASModifyPowerRail {
	/**
	 * The default value of the '{@link #isNeedsFuseReview() <em>Needs Fuse Review</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsFuseReview()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NEEDS_FUSE_REVIEW_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNeedsFuseReview() <em>Needs Fuse Review</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsFuseReview()
	 * @generated
	 * @ordered
	 */
	protected boolean needsFuseReview = NEEDS_FUSE_REVIEW_EDEFAULT;

	/**
	 * The default value of the '{@link #isNeedsWiringReview() <em>Needs Wiring Review</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsWiringReview()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NEEDS_WIRING_REVIEW_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNeedsWiringReview() <em>Needs Wiring Review</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsWiringReview()
	 * @generated
	 * @ordered
	 */
	protected boolean needsWiringReview = NEEDS_WIRING_REVIEW_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ASModifyPowerRailImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ModificationmarksPackage.Literals.AS_MODIFY_POWER_RAIL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * This is specialized for the more specific type known in this context.
	 * @generated
	 */
	@Override
	public void setAffectedElement(PowerRail newAffectedElement) {
		super.setAffectedElement(newAffectedElement);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNeedsFuseReview() {
		return needsFuseReview;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNeedsFuseReview(boolean newNeedsFuseReview) {
		boolean oldNeedsFuseReview = needsFuseReview;
		needsFuseReview = newNeedsFuseReview;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_POWER_RAIL__NEEDS_FUSE_REVIEW, oldNeedsFuseReview, needsFuseReview));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNeedsWiringReview() {
		return needsWiringReview;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNeedsWiringReview(boolean newNeedsWiringReview) {
		boolean oldNeedsWiringReview = needsWiringReview;
		needsWiringReview = newNeedsWiringReview;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_POWER_RAIL__NEEDS_WIRING_REVIEW, oldNeedsWiringReview, needsWiringReview));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_POWER_RAIL__NEEDS_FUSE_REVIEW:
				return isNeedsFuseReview();
			case ModificationmarksPackage.AS_MODIFY_POWER_RAIL__NEEDS_WIRING_REVIEW:
				return isNeedsWiringReview();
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
			case ModificationmarksPackage.AS_MODIFY_POWER_RAIL__NEEDS_FUSE_REVIEW:
				setNeedsFuseReview((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_POWER_RAIL__NEEDS_WIRING_REVIEW:
				setNeedsWiringReview((Boolean)newValue);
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
			case ModificationmarksPackage.AS_MODIFY_POWER_RAIL__NEEDS_FUSE_REVIEW:
				setNeedsFuseReview(NEEDS_FUSE_REVIEW_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_POWER_RAIL__NEEDS_WIRING_REVIEW:
				setNeedsWiringReview(NEEDS_WIRING_REVIEW_EDEFAULT);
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
			case ModificationmarksPackage.AS_MODIFY_POWER_RAIL__NEEDS_FUSE_REVIEW:
				return needsFuseReview != NEEDS_FUSE_REVIEW_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_POWER_RAIL__NEEDS_WIRING_REVIEW:
				return needsWiringReview != NEEDS_WIRING_REVIEW_EDEFAULT;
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
		result.append(" (needsFuseReview: ");
		result.append(needsFuseReview);
		result.append(", needsWiringReview: ");
		result.append(needsWiringReview);
		result.append(')');
		return result.toString();
	}

} //ASModifyPowerRailImpl
