/**
 */
package edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl;

import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASRole;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage;

import edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EntityImpl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Activity Artifact</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ActivityArtifactImpl#getResponsibleRole <em>Responsible Role</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.impl.ActivityArtifactImpl#getToolChain <em>Tool Chain</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class ActivityArtifactImpl extends EntityImpl implements ActivityArtifact {
	/**
	 * The default value of the '{@link #getResponsibleRole() <em>Responsible Role</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getResponsibleRole()
	 * @generated
	 * @ordered
	 */
	protected static final ASRole RESPONSIBLE_ROLE_EDEFAULT = ASRole.ECU_ENGINEER;
	/**
	 * The cached value of the '{@link #getResponsibleRole() <em>Responsible Role</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getResponsibleRole()
	 * @generated
	 * @ordered
	 */
	protected ASRole responsibleRole = RESPONSIBLE_ROLE_EDEFAULT;
	/**
	 * The default value of the '{@link #getToolChain() <em>Tool Chain</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getToolChain()
	 * @generated
	 * @ordered
	 */
	protected static final String TOOL_CHAIN_EDEFAULT = null;
	/**
	 * The cached value of the '{@link #getToolChain() <em>Tool Chain</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getToolChain()
	 * @generated
	 * @ordered
	 */
	protected String toolChain = TOOL_CHAIN_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ActivityArtifactImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FieldofactivityannotationsPackage.Literals.ACTIVITY_ARTIFACT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ASRole getResponsibleRole() {
		return responsibleRole;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setResponsibleRole(ASRole newResponsibleRole) {
		ASRole oldResponsibleRole = responsibleRole;
		responsibleRole = newResponsibleRole == null ? RESPONSIBLE_ROLE_EDEFAULT : newResponsibleRole;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FieldofactivityannotationsPackage.ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE, oldResponsibleRole, responsibleRole));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getToolChain() {
		return toolChain;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setToolChain(String newToolChain) {
		String oldToolChain = toolChain;
		toolChain = newToolChain;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FieldofactivityannotationsPackage.ACTIVITY_ARTIFACT__TOOL_CHAIN, oldToolChain, toolChain));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case FieldofactivityannotationsPackage.ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE:
				return getResponsibleRole();
			case FieldofactivityannotationsPackage.ACTIVITY_ARTIFACT__TOOL_CHAIN:
				return getToolChain();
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
			case FieldofactivityannotationsPackage.ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE:
				setResponsibleRole((ASRole)newValue);
				return;
			case FieldofactivityannotationsPackage.ACTIVITY_ARTIFACT__TOOL_CHAIN:
				setToolChain((String)newValue);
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
			case FieldofactivityannotationsPackage.ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE:
				setResponsibleRole(RESPONSIBLE_ROLE_EDEFAULT);
				return;
			case FieldofactivityannotationsPackage.ACTIVITY_ARTIFACT__TOOL_CHAIN:
				setToolChain(TOOL_CHAIN_EDEFAULT);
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
			case FieldofactivityannotationsPackage.ACTIVITY_ARTIFACT__RESPONSIBLE_ROLE:
				return responsibleRole != RESPONSIBLE_ROLE_EDEFAULT;
			case FieldofactivityannotationsPackage.ACTIVITY_ARTIFACT__TOOL_CHAIN:
				return TOOL_CHAIN_EDEFAULT == null ? toolChain != null : !TOOL_CHAIN_EDEFAULT.equals(toolChain);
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
		result.append(" (responsibleRole: ");
		result.append(responsibleRole);
		result.append(", toolChain: ");
		result.append(toolChain);
		result.append(')');
		return result.toString();
	}

} //ActivityArtifactImpl
