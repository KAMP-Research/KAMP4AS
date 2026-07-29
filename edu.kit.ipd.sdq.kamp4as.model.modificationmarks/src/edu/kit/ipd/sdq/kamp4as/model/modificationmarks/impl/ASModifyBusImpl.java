/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.impl.AbstractModificationImpl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AS Modify Bus</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyBusImpl#isProtocolChange <em>Protocol Change</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyBusImpl#isNeedsMatrixRegeneration <em>Needs Matrix Regeneration</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyBusImpl#isNeedsTimingReview <em>Needs Timing Review</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ASModifyBusImpl extends AbstractModificationImpl<Bus, EObject> implements ASModifyBus {
	/**
	 * The default value of the '{@link #isProtocolChange() <em>Protocol Change</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isProtocolChange()
	 * @generated
	 * @ordered
	 */
	protected static final boolean PROTOCOL_CHANGE_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isProtocolChange() <em>Protocol Change</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isProtocolChange()
	 * @generated
	 * @ordered
	 */
	protected boolean protocolChange = PROTOCOL_CHANGE_EDEFAULT;

	/**
	 * The default value of the '{@link #isNeedsMatrixRegeneration() <em>Needs Matrix Regeneration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsMatrixRegeneration()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NEEDS_MATRIX_REGENERATION_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNeedsMatrixRegeneration() <em>Needs Matrix Regeneration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsMatrixRegeneration()
	 * @generated
	 * @ordered
	 */
	protected boolean needsMatrixRegeneration = NEEDS_MATRIX_REGENERATION_EDEFAULT;

	/**
	 * The default value of the '{@link #isNeedsTimingReview() <em>Needs Timing Review</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsTimingReview()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NEEDS_TIMING_REVIEW_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNeedsTimingReview() <em>Needs Timing Review</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsTimingReview()
	 * @generated
	 * @ordered
	 */
	protected boolean needsTimingReview = NEEDS_TIMING_REVIEW_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ASModifyBusImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ModificationmarksPackage.Literals.AS_MODIFY_BUS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * This is specialized for the more specific type known in this context.
	 * @generated
	 */
	@Override
	public void setAffectedElement(Bus newAffectedElement) {
		super.setAffectedElement(newAffectedElement);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isProtocolChange() {
		return protocolChange;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setProtocolChange(boolean newProtocolChange) {
		boolean oldProtocolChange = protocolChange;
		protocolChange = newProtocolChange;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_BUS__PROTOCOL_CHANGE, oldProtocolChange, protocolChange));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNeedsMatrixRegeneration() {
		return needsMatrixRegeneration;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNeedsMatrixRegeneration(boolean newNeedsMatrixRegeneration) {
		boolean oldNeedsMatrixRegeneration = needsMatrixRegeneration;
		needsMatrixRegeneration = newNeedsMatrixRegeneration;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_BUS__NEEDS_MATRIX_REGENERATION, oldNeedsMatrixRegeneration, needsMatrixRegeneration));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNeedsTimingReview() {
		return needsTimingReview;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNeedsTimingReview(boolean newNeedsTimingReview) {
		boolean oldNeedsTimingReview = needsTimingReview;
		needsTimingReview = newNeedsTimingReview;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_BUS__NEEDS_TIMING_REVIEW, oldNeedsTimingReview, needsTimingReview));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_BUS__PROTOCOL_CHANGE:
				return isProtocolChange();
			case ModificationmarksPackage.AS_MODIFY_BUS__NEEDS_MATRIX_REGENERATION:
				return isNeedsMatrixRegeneration();
			case ModificationmarksPackage.AS_MODIFY_BUS__NEEDS_TIMING_REVIEW:
				return isNeedsTimingReview();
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
			case ModificationmarksPackage.AS_MODIFY_BUS__PROTOCOL_CHANGE:
				setProtocolChange((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_BUS__NEEDS_MATRIX_REGENERATION:
				setNeedsMatrixRegeneration((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_BUS__NEEDS_TIMING_REVIEW:
				setNeedsTimingReview((Boolean)newValue);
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
			case ModificationmarksPackage.AS_MODIFY_BUS__PROTOCOL_CHANGE:
				setProtocolChange(PROTOCOL_CHANGE_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_BUS__NEEDS_MATRIX_REGENERATION:
				setNeedsMatrixRegeneration(NEEDS_MATRIX_REGENERATION_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_BUS__NEEDS_TIMING_REVIEW:
				setNeedsTimingReview(NEEDS_TIMING_REVIEW_EDEFAULT);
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
			case ModificationmarksPackage.AS_MODIFY_BUS__PROTOCOL_CHANGE:
				return protocolChange != PROTOCOL_CHANGE_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_BUS__NEEDS_MATRIX_REGENERATION:
				return needsMatrixRegeneration != NEEDS_MATRIX_REGENERATION_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_BUS__NEEDS_TIMING_REVIEW:
				return needsTimingReview != NEEDS_TIMING_REVIEW_EDEFAULT;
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
		result.append(" (protocolChange: ");
		result.append(protocolChange);
		result.append(", needsMatrixRegeneration: ");
		result.append(needsMatrixRegeneration);
		result.append(", needsTimingReview: ");
		result.append(needsTimingReview);
		result.append(')');
		return result.toString();
	}

} //ASModifyBusImpl
