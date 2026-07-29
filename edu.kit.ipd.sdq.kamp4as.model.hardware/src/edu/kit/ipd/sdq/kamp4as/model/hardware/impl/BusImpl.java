/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.impl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;

import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Bus</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusImpl#getBaudrate <em>Baudrate</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusImpl#getCurrentBusLoad <em>Current Bus Load</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusImpl#getMaxBusLoad <em>Max Bus Load</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusImpl#getAttachedNodes <em>Attached Nodes</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.BusImpl#getSecurityZone <em>Security Zone</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class BusImpl extends EntityImpl implements Bus {
	/**
	 * The default value of the '{@link #getBaudrate() <em>Baudrate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBaudrate()
	 * @generated
	 * @ordered
	 */
	protected static final double BAUDRATE_EDEFAULT = 0.0;
	/**
	 * The cached value of the '{@link #getBaudrate() <em>Baudrate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBaudrate()
	 * @generated
	 * @ordered
	 */
	protected double baudrate = BAUDRATE_EDEFAULT;
	/**
	 * The default value of the '{@link #getCurrentBusLoad() <em>Current Bus Load</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCurrentBusLoad()
	 * @generated
	 * @ordered
	 */
	protected static final double CURRENT_BUS_LOAD_EDEFAULT = 0.0;
	/**
	 * The cached value of the '{@link #getCurrentBusLoad() <em>Current Bus Load</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCurrentBusLoad()
	 * @generated
	 * @ordered
	 */
	protected double currentBusLoad = CURRENT_BUS_LOAD_EDEFAULT;
	/**
	 * The default value of the '{@link #getMaxBusLoad() <em>Max Bus Load</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxBusLoad()
	 * @generated
	 * @ordered
	 */
	protected static final double MAX_BUS_LOAD_EDEFAULT = 0.8;
	/**
	 * The cached value of the '{@link #getMaxBusLoad() <em>Max Bus Load</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxBusLoad()
	 * @generated
	 * @ordered
	 */
	protected double maxBusLoad = MAX_BUS_LOAD_EDEFAULT;
	/**
	 * The cached value of the '{@link #getAttachedNodes() <em>Attached Nodes</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAttachedNodes()
	 * @generated
	 * @ordered
	 */
	protected EList<HwNode> attachedNodes;

	/**
	 * The default value of the '{@link #getSecurityZone() <em>Security Zone</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSecurityZone()
	 * @generated
	 * @ordered
	 */
	protected static final String SECURITY_ZONE_EDEFAULT = null;
	/**
	 * The cached value of the '{@link #getSecurityZone() <em>Security Zone</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSecurityZone()
	 * @generated
	 * @ordered
	 */
	protected String securityZone = SECURITY_ZONE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected BusImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return HardwarePackage.Literals.BUS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getBaudrate() {
		return baudrate;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBaudrate(double newBaudrate) {
		double oldBaudrate = baudrate;
		baudrate = newBaudrate;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.BUS__BAUDRATE, oldBaudrate, baudrate));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getCurrentBusLoad() {
		return currentBusLoad;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCurrentBusLoad(double newCurrentBusLoad) {
		double oldCurrentBusLoad = currentBusLoad;
		currentBusLoad = newCurrentBusLoad;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.BUS__CURRENT_BUS_LOAD, oldCurrentBusLoad, currentBusLoad));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMaxBusLoad() {
		return maxBusLoad;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxBusLoad(double newMaxBusLoad) {
		double oldMaxBusLoad = maxBusLoad;
		maxBusLoad = newMaxBusLoad;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.BUS__MAX_BUS_LOAD, oldMaxBusLoad, maxBusLoad));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<HwNode> getAttachedNodes() {
		if (attachedNodes == null) {
			attachedNodes = new EObjectResolvingEList<HwNode>(HwNode.class, this, HardwarePackage.BUS__ATTACHED_NODES);
		}
		return attachedNodes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getSecurityZone() {
		return securityZone;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSecurityZone(String newSecurityZone) {
		String oldSecurityZone = securityZone;
		securityZone = newSecurityZone;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.BUS__SECURITY_ZONE, oldSecurityZone, securityZone));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case HardwarePackage.BUS__BAUDRATE:
				return getBaudrate();
			case HardwarePackage.BUS__CURRENT_BUS_LOAD:
				return getCurrentBusLoad();
			case HardwarePackage.BUS__MAX_BUS_LOAD:
				return getMaxBusLoad();
			case HardwarePackage.BUS__ATTACHED_NODES:
				return getAttachedNodes();
			case HardwarePackage.BUS__SECURITY_ZONE:
				return getSecurityZone();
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
			case HardwarePackage.BUS__BAUDRATE:
				setBaudrate((Double)newValue);
				return;
			case HardwarePackage.BUS__CURRENT_BUS_LOAD:
				setCurrentBusLoad((Double)newValue);
				return;
			case HardwarePackage.BUS__MAX_BUS_LOAD:
				setMaxBusLoad((Double)newValue);
				return;
			case HardwarePackage.BUS__ATTACHED_NODES:
				getAttachedNodes().clear();
				getAttachedNodes().addAll((Collection<? extends HwNode>)newValue);
				return;
			case HardwarePackage.BUS__SECURITY_ZONE:
				setSecurityZone((String)newValue);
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
			case HardwarePackage.BUS__BAUDRATE:
				setBaudrate(BAUDRATE_EDEFAULT);
				return;
			case HardwarePackage.BUS__CURRENT_BUS_LOAD:
				setCurrentBusLoad(CURRENT_BUS_LOAD_EDEFAULT);
				return;
			case HardwarePackage.BUS__MAX_BUS_LOAD:
				setMaxBusLoad(MAX_BUS_LOAD_EDEFAULT);
				return;
			case HardwarePackage.BUS__ATTACHED_NODES:
				getAttachedNodes().clear();
				return;
			case HardwarePackage.BUS__SECURITY_ZONE:
				setSecurityZone(SECURITY_ZONE_EDEFAULT);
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
			case HardwarePackage.BUS__BAUDRATE:
				return baudrate != BAUDRATE_EDEFAULT;
			case HardwarePackage.BUS__CURRENT_BUS_LOAD:
				return currentBusLoad != CURRENT_BUS_LOAD_EDEFAULT;
			case HardwarePackage.BUS__MAX_BUS_LOAD:
				return maxBusLoad != MAX_BUS_LOAD_EDEFAULT;
			case HardwarePackage.BUS__ATTACHED_NODES:
				return attachedNodes != null && !attachedNodes.isEmpty();
			case HardwarePackage.BUS__SECURITY_ZONE:
				return SECURITY_ZONE_EDEFAULT == null ? securityZone != null : !SECURITY_ZONE_EDEFAULT.equals(securityZone);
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
		result.append(" (baudrate: ");
		result.append(baudrate);
		result.append(", currentBusLoad: ");
		result.append(currentBusLoad);
		result.append(", maxBusLoad: ");
		result.append(maxBusLoad);
		result.append(", securityZone: ");
		result.append(securityZone);
		result.append(')');
		return result.toString();
	}

} //BusImpl
