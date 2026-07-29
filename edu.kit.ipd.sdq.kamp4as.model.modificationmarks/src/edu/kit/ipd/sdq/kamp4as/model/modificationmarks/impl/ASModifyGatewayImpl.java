/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.impl.AbstractModificationImpl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyGateway;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AS Modify Gateway</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifyGatewayImpl#isNeedsRoutingUpdate <em>Needs Routing Update</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ASModifyGatewayImpl extends AbstractModificationImpl<Gateway, EObject> implements ASModifyGateway {
	/**
	 * The default value of the '{@link #isNeedsRoutingUpdate() <em>Needs Routing Update</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsRoutingUpdate()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NEEDS_ROUTING_UPDATE_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNeedsRoutingUpdate() <em>Needs Routing Update</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsRoutingUpdate()
	 * @generated
	 * @ordered
	 */
	protected boolean needsRoutingUpdate = NEEDS_ROUTING_UPDATE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ASModifyGatewayImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ModificationmarksPackage.Literals.AS_MODIFY_GATEWAY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * This is specialized for the more specific type known in this context.
	 * @generated
	 */
	@Override
	public void setAffectedElement(Gateway newAffectedElement) {
		super.setAffectedElement(newAffectedElement);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNeedsRoutingUpdate() {
		return needsRoutingUpdate;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNeedsRoutingUpdate(boolean newNeedsRoutingUpdate) {
		boolean oldNeedsRoutingUpdate = needsRoutingUpdate;
		needsRoutingUpdate = newNeedsRoutingUpdate;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_GATEWAY__NEEDS_ROUTING_UPDATE, oldNeedsRoutingUpdate, needsRoutingUpdate));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_GATEWAY__NEEDS_ROUTING_UPDATE:
				return isNeedsRoutingUpdate();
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
			case ModificationmarksPackage.AS_MODIFY_GATEWAY__NEEDS_ROUTING_UPDATE:
				setNeedsRoutingUpdate((Boolean)newValue);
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
			case ModificationmarksPackage.AS_MODIFY_GATEWAY__NEEDS_ROUTING_UPDATE:
				setNeedsRoutingUpdate(NEEDS_ROUTING_UPDATE_EDEFAULT);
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
			case ModificationmarksPackage.AS_MODIFY_GATEWAY__NEEDS_ROUTING_UPDATE:
				return needsRoutingUpdate != NEEDS_ROUTING_UPDATE_EDEFAULT;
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
		result.append(" (needsRoutingUpdate: ");
		result.append(needsRoutingUpdate);
		result.append(')');
		return result.toString();
	}

} //ASModifyGatewayImpl
