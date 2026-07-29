/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.impl.AbstractModificationImpl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Actuator;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AS Modify Actuator</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyActuatorImpl#isReplaced <em>Replaced</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyActuatorImpl#isRecalibrationRequired <em>Recalibration Required</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ASModifyActuatorImpl extends AbstractModificationImpl<Actuator, EObject> implements ASModifyActuator {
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
	 * The default value of the '{@link #isRecalibrationRequired() <em>Recalibration Required</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isRecalibrationRequired()
	 * @generated
	 * @ordered
	 */
	protected static final boolean RECALIBRATION_REQUIRED_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isRecalibrationRequired() <em>Recalibration Required</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isRecalibrationRequired()
	 * @generated
	 * @ordered
	 */
	protected boolean recalibrationRequired = RECALIBRATION_REQUIRED_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ASModifyActuatorImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ModificationmarksPackage.Literals.AS_MODIFY_ACTUATOR;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * This is specialized for the more specific type known in this context.
	 * @generated
	 */
	@Override
	public void setAffectedElement(Actuator newAffectedElement) {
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
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_ACTUATOR__REPLACED, oldReplaced, replaced));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isRecalibrationRequired() {
		return recalibrationRequired;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRecalibrationRequired(boolean newRecalibrationRequired) {
		boolean oldRecalibrationRequired = recalibrationRequired;
		recalibrationRequired = newRecalibrationRequired;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_ACTUATOR__RECALIBRATION_REQUIRED, oldRecalibrationRequired, recalibrationRequired));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_ACTUATOR__REPLACED:
				return isReplaced();
			case ModificationmarksPackage.AS_MODIFY_ACTUATOR__RECALIBRATION_REQUIRED:
				return isRecalibrationRequired();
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
			case ModificationmarksPackage.AS_MODIFY_ACTUATOR__REPLACED:
				setReplaced((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_ACTUATOR__RECALIBRATION_REQUIRED:
				setRecalibrationRequired((Boolean)newValue);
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
			case ModificationmarksPackage.AS_MODIFY_ACTUATOR__REPLACED:
				setReplaced(REPLACED_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_ACTUATOR__RECALIBRATION_REQUIRED:
				setRecalibrationRequired(RECALIBRATION_REQUIRED_EDEFAULT);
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
			case ModificationmarksPackage.AS_MODIFY_ACTUATOR__REPLACED:
				return replaced != REPLACED_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_ACTUATOR__RECALIBRATION_REQUIRED:
				return recalibrationRequired != RECALIBRATION_REQUIRED_EDEFAULT;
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
		result.append(", recalibrationRequired: ");
		result.append(recalibrationRequired);
		result.append(')');
		return result.toString();
	}

} //ASModifyActuatorImpl
