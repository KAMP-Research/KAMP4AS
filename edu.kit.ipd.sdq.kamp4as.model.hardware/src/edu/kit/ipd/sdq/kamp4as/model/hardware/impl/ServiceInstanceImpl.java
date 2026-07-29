/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.impl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceBinding;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInstance;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Service Instance</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInstanceImpl#getService <em>Service</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInstanceImpl#getProvider <em>Provider</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInstanceImpl#getConsumers <em>Consumers</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInstanceImpl#getBoundTo <em>Bound To</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.ServiceInstanceImpl#getBinding <em>Binding</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ServiceInstanceImpl extends EntityImpl implements ServiceInstance {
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
	 * The cached value of the '{@link #getProvider() <em>Provider</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProvider()
	 * @generated
	 * @ordered
	 */
	protected HwNode provider;

	/**
	 * The cached value of the '{@link #getConsumers() <em>Consumers</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConsumers()
	 * @generated
	 * @ordered
	 */
	protected EList<HwNode> consumers;

	/**
	 * The cached value of the '{@link #getBoundTo() <em>Bound To</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBoundTo()
	 * @generated
	 * @ordered
	 */
	protected Bus boundTo;

	/**
	 * The default value of the '{@link #getBinding() <em>Binding</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBinding()
	 * @generated
	 * @ordered
	 */
	protected static final ServiceBinding BINDING_EDEFAULT = ServiceBinding.SOME_IP;

	/**
	 * The cached value of the '{@link #getBinding() <em>Binding</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBinding()
	 * @generated
	 * @ordered
	 */
	protected ServiceBinding binding = BINDING_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ServiceInstanceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return HardwarePackage.Literals.SERVICE_INSTANCE;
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
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, HardwarePackage.SERVICE_INSTANCE__SERVICE, oldService, service));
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
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SERVICE_INSTANCE__SERVICE, oldService, service));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HwNode getProvider() {
		if (provider != null && provider.eIsProxy()) {
			InternalEObject oldProvider = (InternalEObject)provider;
			provider = (HwNode)eResolveProxy(oldProvider);
			if (provider != oldProvider) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, HardwarePackage.SERVICE_INSTANCE__PROVIDER, oldProvider, provider));
			}
		}
		return provider;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public HwNode basicGetProvider() {
		return provider;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setProvider(HwNode newProvider) {
		HwNode oldProvider = provider;
		provider = newProvider;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SERVICE_INSTANCE__PROVIDER, oldProvider, provider));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<HwNode> getConsumers() {
		if (consumers == null) {
			consumers = new EObjectResolvingEList<HwNode>(HwNode.class, this, HardwarePackage.SERVICE_INSTANCE__CONSUMERS);
		}
		return consumers;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Bus getBoundTo() {
		if (boundTo != null && boundTo.eIsProxy()) {
			InternalEObject oldBoundTo = (InternalEObject)boundTo;
			boundTo = (Bus)eResolveProxy(oldBoundTo);
			if (boundTo != oldBoundTo) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, HardwarePackage.SERVICE_INSTANCE__BOUND_TO, oldBoundTo, boundTo));
			}
		}
		return boundTo;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Bus basicGetBoundTo() {
		return boundTo;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBoundTo(Bus newBoundTo) {
		Bus oldBoundTo = boundTo;
		boundTo = newBoundTo;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SERVICE_INSTANCE__BOUND_TO, oldBoundTo, boundTo));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ServiceBinding getBinding() {
		return binding;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBinding(ServiceBinding newBinding) {
		ServiceBinding oldBinding = binding;
		binding = newBinding == null ? BINDING_EDEFAULT : newBinding;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SERVICE_INSTANCE__BINDING, oldBinding, binding));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case HardwarePackage.SERVICE_INSTANCE__SERVICE:
				if (resolve) return getService();
				return basicGetService();
			case HardwarePackage.SERVICE_INSTANCE__PROVIDER:
				if (resolve) return getProvider();
				return basicGetProvider();
			case HardwarePackage.SERVICE_INSTANCE__CONSUMERS:
				return getConsumers();
			case HardwarePackage.SERVICE_INSTANCE__BOUND_TO:
				if (resolve) return getBoundTo();
				return basicGetBoundTo();
			case HardwarePackage.SERVICE_INSTANCE__BINDING:
				return getBinding();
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
			case HardwarePackage.SERVICE_INSTANCE__SERVICE:
				setService((ServiceInterface)newValue);
				return;
			case HardwarePackage.SERVICE_INSTANCE__PROVIDER:
				setProvider((HwNode)newValue);
				return;
			case HardwarePackage.SERVICE_INSTANCE__CONSUMERS:
				getConsumers().clear();
				getConsumers().addAll((Collection<? extends HwNode>)newValue);
				return;
			case HardwarePackage.SERVICE_INSTANCE__BOUND_TO:
				setBoundTo((Bus)newValue);
				return;
			case HardwarePackage.SERVICE_INSTANCE__BINDING:
				setBinding((ServiceBinding)newValue);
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
			case HardwarePackage.SERVICE_INSTANCE__SERVICE:
				setService((ServiceInterface)null);
				return;
			case HardwarePackage.SERVICE_INSTANCE__PROVIDER:
				setProvider((HwNode)null);
				return;
			case HardwarePackage.SERVICE_INSTANCE__CONSUMERS:
				getConsumers().clear();
				return;
			case HardwarePackage.SERVICE_INSTANCE__BOUND_TO:
				setBoundTo((Bus)null);
				return;
			case HardwarePackage.SERVICE_INSTANCE__BINDING:
				setBinding(BINDING_EDEFAULT);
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
			case HardwarePackage.SERVICE_INSTANCE__SERVICE:
				return service != null;
			case HardwarePackage.SERVICE_INSTANCE__PROVIDER:
				return provider != null;
			case HardwarePackage.SERVICE_INSTANCE__CONSUMERS:
				return consumers != null && !consumers.isEmpty();
			case HardwarePackage.SERVICE_INSTANCE__BOUND_TO:
				return boundTo != null;
			case HardwarePackage.SERVICE_INSTANCE__BINDING:
				return binding != BINDING_EDEFAULT;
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
		result.append(" (binding: ");
		result.append(binding);
		result.append(')');
		return result.toString();
	}

} //ServiceInstanceImpl
