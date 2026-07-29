/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.impl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceRepository;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Service Repository</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceRepositoryImpl#getServices <em>Services</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceRepositoryImpl#getInstances <em>Instances</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ServiceRepositoryImpl extends EntityImpl implements ServiceRepository {
	/**
	 * The cached value of the '{@link #getServices() <em>Services</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getServices()
	 * @generated
	 * @ordered
	 */
	protected EList<ServiceInterface> services;

	/**
	 * The cached value of the '{@link #getInstances() <em>Instances</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInstances()
	 * @generated
	 * @ordered
	 */
	protected EList<ServiceInstance> instances;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ServiceRepositoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return HardwarePackage.Literals.SERVICE_REPOSITORY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ServiceInterface> getServices() {
		if (services == null) {
			services = new EObjectContainmentEList<ServiceInterface>(ServiceInterface.class, this, HardwarePackage.SERVICE_REPOSITORY__SERVICES);
		}
		return services;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ServiceInstance> getInstances() {
		if (instances == null) {
			instances = new EObjectContainmentEList<ServiceInstance>(ServiceInstance.class, this, HardwarePackage.SERVICE_REPOSITORY__INSTANCES);
		}
		return instances;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case HardwarePackage.SERVICE_REPOSITORY__SERVICES:
				return ((InternalEList<?>)getServices()).basicRemove(otherEnd, msgs);
			case HardwarePackage.SERVICE_REPOSITORY__INSTANCES:
				return ((InternalEList<?>)getInstances()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case HardwarePackage.SERVICE_REPOSITORY__SERVICES:
				return getServices();
			case HardwarePackage.SERVICE_REPOSITORY__INSTANCES:
				return getInstances();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case HardwarePackage.SERVICE_REPOSITORY__SERVICES:
				getServices().clear();
				getServices().addAll((Collection<? extends ServiceInterface>)newValue);
				return;
			case HardwarePackage.SERVICE_REPOSITORY__INSTANCES:
				getInstances().clear();
				getInstances().addAll((Collection<? extends ServiceInstance>)newValue);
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
			case HardwarePackage.SERVICE_REPOSITORY__SERVICES:
				getServices().clear();
				return;
			case HardwarePackage.SERVICE_REPOSITORY__INSTANCES:
				getInstances().clear();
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
			case HardwarePackage.SERVICE_REPOSITORY__SERVICES:
				return services != null && !services.isEmpty();
			case HardwarePackage.SERVICE_REPOSITORY__INSTANCES:
				return instances != null && !instances.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ServiceRepositoryImpl
