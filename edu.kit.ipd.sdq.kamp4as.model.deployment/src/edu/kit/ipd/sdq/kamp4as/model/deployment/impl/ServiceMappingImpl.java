/**
 */
package edu.kit.ipd.sdq.kamp4as.model.deployment.impl;

import edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping;

import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;

import edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EntityImpl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Service Mapping</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ServiceMappingImpl#getService <em>Service</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ServiceMappingImpl#getSoftwareCommunication <em>Software Communication</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ServiceMappingImpl extends EntityImpl implements ServiceMapping {
	/**
	 * The cached value of the '{@link #getService() <em>Service</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getService()
	 * @generated
	 * @ordered
	 */
	protected ServiceInterface service;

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
	protected ServiceMappingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return DeploymentPackage.Literals.SERVICE_MAPPING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ServiceInterface getService() {
		if (service != null && service.eIsProxy()) {
			InternalEObject oldService = (InternalEObject)service;
			service = (ServiceInterface)eResolveProxy(oldService);
			if (service != oldService) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, DeploymentPackage.SERVICE_MAPPING__SERVICE, oldService, service));
			}
		}
		return service;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ServiceInterface basicGetService() {
		return service;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setService(ServiceInterface newService) {
		ServiceInterface oldService = service;
		service = newService;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.SERVICE_MAPPING__SERVICE, oldService, service));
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
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, DeploymentPackage.SERVICE_MAPPING__SOFTWARE_COMMUNICATION, oldSoftwareCommunication, softwareCommunication));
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
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.SERVICE_MAPPING__SOFTWARE_COMMUNICATION, oldSoftwareCommunication, softwareCommunication));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case DeploymentPackage.SERVICE_MAPPING__SERVICE:
				if (resolve) return getService();
				return basicGetService();
			case DeploymentPackage.SERVICE_MAPPING__SOFTWARE_COMMUNICATION:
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
			case DeploymentPackage.SERVICE_MAPPING__SERVICE:
				setService((ServiceInterface)newValue);
				return;
			case DeploymentPackage.SERVICE_MAPPING__SOFTWARE_COMMUNICATION:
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
			case DeploymentPackage.SERVICE_MAPPING__SERVICE:
				setService((ServiceInterface)null);
				return;
			case DeploymentPackage.SERVICE_MAPPING__SOFTWARE_COMMUNICATION:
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
			case DeploymentPackage.SERVICE_MAPPING__SERVICE:
				return service != null;
			case DeploymentPackage.SERVICE_MAPPING__SOFTWARE_COMMUNICATION:
				return softwareCommunication != null;
		}
		return super.eIsSet(featureID);
	}

} //ServiceMappingImpl
