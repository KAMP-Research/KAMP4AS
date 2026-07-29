/**
 */
package edu.kit.ipd.sdq.kamp4as.model.deployment.impl;

import edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage;
import edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;

import edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EntityImpl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Signal Mapping</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.SignalMappingImpl#getSignal <em>Signal</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.SignalMappingImpl#getSoftwareCommunication <em>Software Communication</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SignalMappingImpl extends EntityImpl implements SignalMapping {
	/**
	 * The cached value of the '{@link #getSignal() <em>Signal</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSignal()
	 * @generated
	 * @ordered
	 */
	protected Signal signal;

	/**
	 * The cached value of the '{@link #getSoftwareCommunication() <em>Software Communication</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSoftwareCommunication()
	 * @generated
	 * @ordered
	 */
	protected EObject softwareCommunication;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SignalMappingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return DeploymentPackage.Literals.SIGNAL_MAPPING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Signal getSignal() {
		if (signal != null && signal.eIsProxy()) {
			InternalEObject oldSignal = (InternalEObject)signal;
			signal = (Signal)eResolveProxy(oldSignal);
			if (signal != oldSignal) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, DeploymentPackage.SIGNAL_MAPPING__SIGNAL, oldSignal, signal));
			}
		}
		return signal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Signal basicGetSignal() {
		return signal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSignal(Signal newSignal) {
		Signal oldSignal = signal;
		signal = newSignal;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.SIGNAL_MAPPING__SIGNAL, oldSignal, signal));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject getSoftwareCommunication() {
		if (softwareCommunication != null && softwareCommunication.eIsProxy()) {
			InternalEObject oldSoftwareCommunication = (InternalEObject)softwareCommunication;
			softwareCommunication = eResolveProxy(oldSoftwareCommunication);
			if (softwareCommunication != oldSoftwareCommunication) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, DeploymentPackage.SIGNAL_MAPPING__SOFTWARE_COMMUNICATION, oldSoftwareCommunication, softwareCommunication));
			}
		}
		return softwareCommunication;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EObject basicGetSoftwareCommunication() {
		return softwareCommunication;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSoftwareCommunication(EObject newSoftwareCommunication) {
		EObject oldSoftwareCommunication = softwareCommunication;
		softwareCommunication = newSoftwareCommunication;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.SIGNAL_MAPPING__SOFTWARE_COMMUNICATION, oldSoftwareCommunication, softwareCommunication));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case DeploymentPackage.SIGNAL_MAPPING__SIGNAL:
				if (resolve) return getSignal();
				return basicGetSignal();
			case DeploymentPackage.SIGNAL_MAPPING__SOFTWARE_COMMUNICATION:
				if (resolve) return getSoftwareCommunication();
				return basicGetSoftwareCommunication();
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
			case DeploymentPackage.SIGNAL_MAPPING__SIGNAL:
				setSignal((Signal)newValue);
				return;
			case DeploymentPackage.SIGNAL_MAPPING__SOFTWARE_COMMUNICATION:
				setSoftwareCommunication((EObject)newValue);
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
			case DeploymentPackage.SIGNAL_MAPPING__SIGNAL:
				setSignal((Signal)null);
				return;
			case DeploymentPackage.SIGNAL_MAPPING__SOFTWARE_COMMUNICATION:
				setSoftwareCommunication((EObject)null);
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
			case DeploymentPackage.SIGNAL_MAPPING__SIGNAL:
				return signal != null;
			case DeploymentPackage.SIGNAL_MAPPING__SOFTWARE_COMMUNICATION:
				return softwareCommunication != null;
		}
		return super.eIsSet(featureID);
	}

} //SignalMappingImpl
