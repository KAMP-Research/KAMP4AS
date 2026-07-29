/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.impl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.BusRepository;
import edu.kit.ipd.sdq.kamp4as.model.hardware.EEArchitecture;
import edu.kit.ipd.sdq.kamp4as.model.hardware.GatewayRepository;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;

import edu.kit.ipd.sdq.kamp4as.model.hardware.HarnessRepository;
import edu.kit.ipd.sdq.kamp4as.model.hardware.NodeRepository;
import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRepository;
import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceRepository;
import edu.kit.ipd.sdq.kamp4as.model.hardware.SignalRepository;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>EE Architecture</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EEArchitectureImpl#getNodeRepository <em>Node Repository</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EEArchitectureImpl#getBusRepository <em>Bus Repository</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EEArchitectureImpl#getGatewayRepository <em>Gateway Repository</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EEArchitectureImpl#getSignalRepository <em>Signal Repository</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EEArchitectureImpl#getHarnessRepository <em>Harness Repository</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EEArchitectureImpl#getPowerRepository <em>Power Repository</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EEArchitectureImpl#getServiceRepository <em>Service Repository</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EEArchitectureImpl extends EntityImpl implements EEArchitecture {
	/**
	 * The cached value of the '{@link #getNodeRepository() <em>Node Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNodeRepository()
	 * @generated
	 * @ordered
	 */
	protected NodeRepository nodeRepository;
	/**
	 * The cached value of the '{@link #getBusRepository() <em>Bus Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBusRepository()
	 * @generated
	 * @ordered
	 */
	protected BusRepository busRepository;
	/**
	 * The cached value of the '{@link #getGatewayRepository() <em>Gateway Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGatewayRepository()
	 * @generated
	 * @ordered
	 */
	protected GatewayRepository gatewayRepository;
	/**
	 * The cached value of the '{@link #getSignalRepository() <em>Signal Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSignalRepository()
	 * @generated
	 * @ordered
	 */
	protected SignalRepository signalRepository;
	/**
	 * The cached value of the '{@link #getHarnessRepository() <em>Harness Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHarnessRepository()
	 * @generated
	 * @ordered
	 */
	protected HarnessRepository harnessRepository;
	/**
	 * The cached value of the '{@link #getPowerRepository() <em>Power Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPowerRepository()
	 * @generated
	 * @ordered
	 */
	protected PowerRepository powerRepository;

	/**
	 * The cached value of the '{@link #getServiceRepository() <em>Service Repository</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getServiceRepository()
	 * @generated
	 * @ordered
	 */
	protected ServiceRepository serviceRepository;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EEArchitectureImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return HardwarePackage.Literals.EE_ARCHITECTURE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NodeRepository getNodeRepository() {
		return nodeRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetNodeRepository(NodeRepository newNodeRepository, NotificationChain msgs) {
		NodeRepository oldNodeRepository = nodeRepository;
		nodeRepository = newNodeRepository;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__NODE_REPOSITORY, oldNodeRepository, newNodeRepository);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNodeRepository(NodeRepository newNodeRepository) {
		if (newNodeRepository != nodeRepository) {
			NotificationChain msgs = null;
			if (nodeRepository != null)
				msgs = ((InternalEObject)nodeRepository).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__NODE_REPOSITORY, null, msgs);
			if (newNodeRepository != null)
				msgs = ((InternalEObject)newNodeRepository).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__NODE_REPOSITORY, null, msgs);
			msgs = basicSetNodeRepository(newNodeRepository, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__NODE_REPOSITORY, newNodeRepository, newNodeRepository));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BusRepository getBusRepository() {
		return busRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetBusRepository(BusRepository newBusRepository, NotificationChain msgs) {
		BusRepository oldBusRepository = busRepository;
		busRepository = newBusRepository;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__BUS_REPOSITORY, oldBusRepository, newBusRepository);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBusRepository(BusRepository newBusRepository) {
		if (newBusRepository != busRepository) {
			NotificationChain msgs = null;
			if (busRepository != null)
				msgs = ((InternalEObject)busRepository).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__BUS_REPOSITORY, null, msgs);
			if (newBusRepository != null)
				msgs = ((InternalEObject)newBusRepository).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__BUS_REPOSITORY, null, msgs);
			msgs = basicSetBusRepository(newBusRepository, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__BUS_REPOSITORY, newBusRepository, newBusRepository));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public GatewayRepository getGatewayRepository() {
		return gatewayRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetGatewayRepository(GatewayRepository newGatewayRepository, NotificationChain msgs) {
		GatewayRepository oldGatewayRepository = gatewayRepository;
		gatewayRepository = newGatewayRepository;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__GATEWAY_REPOSITORY, oldGatewayRepository, newGatewayRepository);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setGatewayRepository(GatewayRepository newGatewayRepository) {
		if (newGatewayRepository != gatewayRepository) {
			NotificationChain msgs = null;
			if (gatewayRepository != null)
				msgs = ((InternalEObject)gatewayRepository).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__GATEWAY_REPOSITORY, null, msgs);
			if (newGatewayRepository != null)
				msgs = ((InternalEObject)newGatewayRepository).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__GATEWAY_REPOSITORY, null, msgs);
			msgs = basicSetGatewayRepository(newGatewayRepository, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__GATEWAY_REPOSITORY, newGatewayRepository, newGatewayRepository));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SignalRepository getSignalRepository() {
		return signalRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetSignalRepository(SignalRepository newSignalRepository, NotificationChain msgs) {
		SignalRepository oldSignalRepository = signalRepository;
		signalRepository = newSignalRepository;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__SIGNAL_REPOSITORY, oldSignalRepository, newSignalRepository);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSignalRepository(SignalRepository newSignalRepository) {
		if (newSignalRepository != signalRepository) {
			NotificationChain msgs = null;
			if (signalRepository != null)
				msgs = ((InternalEObject)signalRepository).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__SIGNAL_REPOSITORY, null, msgs);
			if (newSignalRepository != null)
				msgs = ((InternalEObject)newSignalRepository).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__SIGNAL_REPOSITORY, null, msgs);
			msgs = basicSetSignalRepository(newSignalRepository, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__SIGNAL_REPOSITORY, newSignalRepository, newSignalRepository));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HarnessRepository getHarnessRepository() {
		return harnessRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetHarnessRepository(HarnessRepository newHarnessRepository, NotificationChain msgs) {
		HarnessRepository oldHarnessRepository = harnessRepository;
		harnessRepository = newHarnessRepository;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__HARNESS_REPOSITORY, oldHarnessRepository, newHarnessRepository);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHarnessRepository(HarnessRepository newHarnessRepository) {
		if (newHarnessRepository != harnessRepository) {
			NotificationChain msgs = null;
			if (harnessRepository != null)
				msgs = ((InternalEObject)harnessRepository).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__HARNESS_REPOSITORY, null, msgs);
			if (newHarnessRepository != null)
				msgs = ((InternalEObject)newHarnessRepository).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__HARNESS_REPOSITORY, null, msgs);
			msgs = basicSetHarnessRepository(newHarnessRepository, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__HARNESS_REPOSITORY, newHarnessRepository, newHarnessRepository));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PowerRepository getPowerRepository() {
		return powerRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetPowerRepository(PowerRepository newPowerRepository, NotificationChain msgs) {
		PowerRepository oldPowerRepository = powerRepository;
		powerRepository = newPowerRepository;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__POWER_REPOSITORY, oldPowerRepository, newPowerRepository);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPowerRepository(PowerRepository newPowerRepository) {
		if (newPowerRepository != powerRepository) {
			NotificationChain msgs = null;
			if (powerRepository != null)
				msgs = ((InternalEObject)powerRepository).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__POWER_REPOSITORY, null, msgs);
			if (newPowerRepository != null)
				msgs = ((InternalEObject)newPowerRepository).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__POWER_REPOSITORY, null, msgs);
			msgs = basicSetPowerRepository(newPowerRepository, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__POWER_REPOSITORY, newPowerRepository, newPowerRepository));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ServiceRepository getServiceRepository() {
		return serviceRepository;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetServiceRepository(ServiceRepository newServiceRepository, NotificationChain msgs) {
		ServiceRepository oldServiceRepository = serviceRepository;
		serviceRepository = newServiceRepository;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__SERVICE_REPOSITORY, oldServiceRepository, newServiceRepository);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setServiceRepository(ServiceRepository newServiceRepository) {
		if (newServiceRepository != serviceRepository) {
			NotificationChain msgs = null;
			if (serviceRepository != null)
				msgs = ((InternalEObject)serviceRepository).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__SERVICE_REPOSITORY, null, msgs);
			if (newServiceRepository != null)
				msgs = ((InternalEObject)newServiceRepository).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - HardwarePackage.EE_ARCHITECTURE__SERVICE_REPOSITORY, null, msgs);
			msgs = basicSetServiceRepository(newServiceRepository, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.EE_ARCHITECTURE__SERVICE_REPOSITORY, newServiceRepository, newServiceRepository));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case HardwarePackage.EE_ARCHITECTURE__NODE_REPOSITORY:
				return basicSetNodeRepository(null, msgs);
			case HardwarePackage.EE_ARCHITECTURE__BUS_REPOSITORY:
				return basicSetBusRepository(null, msgs);
			case HardwarePackage.EE_ARCHITECTURE__GATEWAY_REPOSITORY:
				return basicSetGatewayRepository(null, msgs);
			case HardwarePackage.EE_ARCHITECTURE__SIGNAL_REPOSITORY:
				return basicSetSignalRepository(null, msgs);
			case HardwarePackage.EE_ARCHITECTURE__HARNESS_REPOSITORY:
				return basicSetHarnessRepository(null, msgs);
			case HardwarePackage.EE_ARCHITECTURE__POWER_REPOSITORY:
				return basicSetPowerRepository(null, msgs);
			case HardwarePackage.EE_ARCHITECTURE__SERVICE_REPOSITORY:
				return basicSetServiceRepository(null, msgs);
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
			case HardwarePackage.EE_ARCHITECTURE__NODE_REPOSITORY:
				return getNodeRepository();
			case HardwarePackage.EE_ARCHITECTURE__BUS_REPOSITORY:
				return getBusRepository();
			case HardwarePackage.EE_ARCHITECTURE__GATEWAY_REPOSITORY:
				return getGatewayRepository();
			case HardwarePackage.EE_ARCHITECTURE__SIGNAL_REPOSITORY:
				return getSignalRepository();
			case HardwarePackage.EE_ARCHITECTURE__HARNESS_REPOSITORY:
				return getHarnessRepository();
			case HardwarePackage.EE_ARCHITECTURE__POWER_REPOSITORY:
				return getPowerRepository();
			case HardwarePackage.EE_ARCHITECTURE__SERVICE_REPOSITORY:
				return getServiceRepository();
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
			case HardwarePackage.EE_ARCHITECTURE__NODE_REPOSITORY:
				setNodeRepository((NodeRepository)newValue);
				return;
			case HardwarePackage.EE_ARCHITECTURE__BUS_REPOSITORY:
				setBusRepository((BusRepository)newValue);
				return;
			case HardwarePackage.EE_ARCHITECTURE__GATEWAY_REPOSITORY:
				setGatewayRepository((GatewayRepository)newValue);
				return;
			case HardwarePackage.EE_ARCHITECTURE__SIGNAL_REPOSITORY:
				setSignalRepository((SignalRepository)newValue);
				return;
			case HardwarePackage.EE_ARCHITECTURE__HARNESS_REPOSITORY:
				setHarnessRepository((HarnessRepository)newValue);
				return;
			case HardwarePackage.EE_ARCHITECTURE__POWER_REPOSITORY:
				setPowerRepository((PowerRepository)newValue);
				return;
			case HardwarePackage.EE_ARCHITECTURE__SERVICE_REPOSITORY:
				setServiceRepository((ServiceRepository)newValue);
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
			case HardwarePackage.EE_ARCHITECTURE__NODE_REPOSITORY:
				setNodeRepository((NodeRepository)null);
				return;
			case HardwarePackage.EE_ARCHITECTURE__BUS_REPOSITORY:
				setBusRepository((BusRepository)null);
				return;
			case HardwarePackage.EE_ARCHITECTURE__GATEWAY_REPOSITORY:
				setGatewayRepository((GatewayRepository)null);
				return;
			case HardwarePackage.EE_ARCHITECTURE__SIGNAL_REPOSITORY:
				setSignalRepository((SignalRepository)null);
				return;
			case HardwarePackage.EE_ARCHITECTURE__HARNESS_REPOSITORY:
				setHarnessRepository((HarnessRepository)null);
				return;
			case HardwarePackage.EE_ARCHITECTURE__POWER_REPOSITORY:
				setPowerRepository((PowerRepository)null);
				return;
			case HardwarePackage.EE_ARCHITECTURE__SERVICE_REPOSITORY:
				setServiceRepository((ServiceRepository)null);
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
			case HardwarePackage.EE_ARCHITECTURE__NODE_REPOSITORY:
				return nodeRepository != null;
			case HardwarePackage.EE_ARCHITECTURE__BUS_REPOSITORY:
				return busRepository != null;
			case HardwarePackage.EE_ARCHITECTURE__GATEWAY_REPOSITORY:
				return gatewayRepository != null;
			case HardwarePackage.EE_ARCHITECTURE__SIGNAL_REPOSITORY:
				return signalRepository != null;
			case HardwarePackage.EE_ARCHITECTURE__HARNESS_REPOSITORY:
				return harnessRepository != null;
			case HardwarePackage.EE_ARCHITECTURE__POWER_REPOSITORY:
				return powerRepository != null;
			case HardwarePackage.EE_ARCHITECTURE__SERVICE_REPOSITORY:
				return serviceRepository != null;
		}
		return super.eIsSet(featureID);
	}

} //EEArchitectureImpl
