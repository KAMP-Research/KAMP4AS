/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.impl.AbstractModificationImpl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AS Modify Service</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyServiceImpl#isInterfaceChange <em>Interface Change</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyServiceImpl#isNeedsRedeployment <em>Needs Redeployment</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyServiceImpl#isNeedsServiceMatrixRegeneration <em>Needs Service Matrix Regeneration</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ASModifyServiceImpl extends AbstractModificationImpl<ServiceInterface, EObject> implements ASModifyService {
	/**
	 * The default value of the '{@link #isInterfaceChange() <em>Interface Change</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isInterfaceChange()
	 * @generated
	 * @ordered
	 */
	protected static final boolean INTERFACE_CHANGE_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isInterfaceChange() <em>Interface Change</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isInterfaceChange()
	 * @generated
	 * @ordered
	 */
	protected boolean interfaceChange = INTERFACE_CHANGE_EDEFAULT;

	/**
	 * The default value of the '{@link #isNeedsRedeployment() <em>Needs Redeployment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsRedeployment()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NEEDS_REDEPLOYMENT_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNeedsRedeployment() <em>Needs Redeployment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsRedeployment()
	 * @generated
	 * @ordered
	 */
	protected boolean needsRedeployment = NEEDS_REDEPLOYMENT_EDEFAULT;

	/**
	 * The default value of the '{@link #isNeedsServiceMatrixRegeneration() <em>Needs Service Matrix Regeneration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsServiceMatrixRegeneration()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NEEDS_SERVICE_MATRIX_REGENERATION_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNeedsServiceMatrixRegeneration() <em>Needs Service Matrix Regeneration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsServiceMatrixRegeneration()
	 * @generated
	 * @ordered
	 */
	protected boolean needsServiceMatrixRegeneration = NEEDS_SERVICE_MATRIX_REGENERATION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ASModifyServiceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ModificationmarksPackage.Literals.AS_MODIFY_SERVICE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * This is specialized for the more specific type known in this context.
	 * @generated
	 */
	@Override
	public void setAffectedElement(ServiceInterface newAffectedElement) {
		super.setAffectedElement(newAffectedElement);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isInterfaceChange() {
		return interfaceChange;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setInterfaceChange(boolean newInterfaceChange) {
		boolean oldInterfaceChange = interfaceChange;
		interfaceChange = newInterfaceChange;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_SERVICE__INTERFACE_CHANGE, oldInterfaceChange, interfaceChange));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNeedsRedeployment() {
		return needsRedeployment;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNeedsRedeployment(boolean newNeedsRedeployment) {
		boolean oldNeedsRedeployment = needsRedeployment;
		needsRedeployment = newNeedsRedeployment;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_SERVICE__NEEDS_REDEPLOYMENT, oldNeedsRedeployment, needsRedeployment));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNeedsServiceMatrixRegeneration() {
		return needsServiceMatrixRegeneration;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNeedsServiceMatrixRegeneration(boolean newNeedsServiceMatrixRegeneration) {
		boolean oldNeedsServiceMatrixRegeneration = needsServiceMatrixRegeneration;
		needsServiceMatrixRegeneration = newNeedsServiceMatrixRegeneration;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_SERVICE__NEEDS_SERVICE_MATRIX_REGENERATION, oldNeedsServiceMatrixRegeneration, needsServiceMatrixRegeneration));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_SERVICE__INTERFACE_CHANGE:
				return isInterfaceChange();
			case ModificationmarksPackage.AS_MODIFY_SERVICE__NEEDS_REDEPLOYMENT:
				return isNeedsRedeployment();
			case ModificationmarksPackage.AS_MODIFY_SERVICE__NEEDS_SERVICE_MATRIX_REGENERATION:
				return isNeedsServiceMatrixRegeneration();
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
			case ModificationmarksPackage.AS_MODIFY_SERVICE__INTERFACE_CHANGE:
				setInterfaceChange((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_SERVICE__NEEDS_REDEPLOYMENT:
				setNeedsRedeployment((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_SERVICE__NEEDS_SERVICE_MATRIX_REGENERATION:
				setNeedsServiceMatrixRegeneration((Boolean)newValue);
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
			case ModificationmarksPackage.AS_MODIFY_SERVICE__INTERFACE_CHANGE:
				setInterfaceChange(INTERFACE_CHANGE_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_SERVICE__NEEDS_REDEPLOYMENT:
				setNeedsRedeployment(NEEDS_REDEPLOYMENT_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_SERVICE__NEEDS_SERVICE_MATRIX_REGENERATION:
				setNeedsServiceMatrixRegeneration(NEEDS_SERVICE_MATRIX_REGENERATION_EDEFAULT);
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
			case ModificationmarksPackage.AS_MODIFY_SERVICE__INTERFACE_CHANGE:
				return interfaceChange != INTERFACE_CHANGE_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_SERVICE__NEEDS_REDEPLOYMENT:
				return needsRedeployment != NEEDS_REDEPLOYMENT_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_SERVICE__NEEDS_SERVICE_MATRIX_REGENERATION:
				return needsServiceMatrixRegeneration != NEEDS_SERVICE_MATRIX_REGENERATION_EDEFAULT;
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
		result.append(" (interfaceChange: ");
		result.append(interfaceChange);
		result.append(", needsRedeployment: ");
		result.append(needsRedeployment);
		result.append(", needsServiceMatrixRegeneration: ");
		result.append(needsServiceMatrixRegeneration);
		result.append(')');
		return result.toString();
	}

} //ASModifyServiceImpl
