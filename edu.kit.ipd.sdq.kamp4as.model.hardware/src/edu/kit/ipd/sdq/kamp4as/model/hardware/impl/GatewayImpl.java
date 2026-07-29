/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.impl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;

import edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath;
import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Gateway</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.GatewayImpl#getConnectedBuses <em>Connected Buses</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.GatewayImpl#getRoutedPaths <em>Routed Paths</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.GatewayImpl#getForwardingLatencyMs <em>Forwarding Latency Ms</em>}</li>
 * </ul>
 *
 * @generated
 */
public class GatewayImpl extends EntityImpl implements Gateway {
	/**
	 * The cached value of the '{@link #getConnectedBuses() <em>Connected Buses</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConnectedBuses()
	 * @generated
	 * @ordered
	 */
	protected EList<Bus> connectedBuses;
	/**
	 * The cached value of the '{@link #getRoutedPaths() <em>Routed Paths</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRoutedPaths()
	 * @generated
	 * @ordered
	 */
	protected EList<SignalPath> routedPaths;

	/**
	 * The default value of the '{@link #getForwardingLatencyMs() <em>Forwarding Latency Ms</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getForwardingLatencyMs()
	 * @generated
	 * @ordered
	 */
	protected static final double FORWARDING_LATENCY_MS_EDEFAULT = 0.0;
	/**
	 * The cached value of the '{@link #getForwardingLatencyMs() <em>Forwarding Latency Ms</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getForwardingLatencyMs()
	 * @generated
	 * @ordered
	 */
	protected double forwardingLatencyMs = FORWARDING_LATENCY_MS_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected GatewayImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return HardwarePackage.Literals.GATEWAY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Bus> getConnectedBuses() {
		if (connectedBuses == null) {
			connectedBuses = new EObjectResolvingEList<Bus>(Bus.class, this, HardwarePackage.GATEWAY__CONNECTED_BUSES);
		}
		return connectedBuses;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<SignalPath> getRoutedPaths() {
		if (routedPaths == null) {
			routedPaths = new EObjectContainmentEList<SignalPath>(SignalPath.class, this, HardwarePackage.GATEWAY__ROUTED_PATHS);
		}
		return routedPaths;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getForwardingLatencyMs() {
		return forwardingLatencyMs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setForwardingLatencyMs(double newForwardingLatencyMs) {
		double oldForwardingLatencyMs = forwardingLatencyMs;
		forwardingLatencyMs = newForwardingLatencyMs;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.GATEWAY__FORWARDING_LATENCY_MS, oldForwardingLatencyMs, forwardingLatencyMs));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case HardwarePackage.GATEWAY__ROUTED_PATHS:
				return ((InternalEList<?>)getRoutedPaths()).basicRemove(otherEnd, msgs);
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
			case HardwarePackage.GATEWAY__CONNECTED_BUSES:
				return getConnectedBuses();
			case HardwarePackage.GATEWAY__ROUTED_PATHS:
				return getRoutedPaths();
			case HardwarePackage.GATEWAY__FORWARDING_LATENCY_MS:
				return getForwardingLatencyMs();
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
			case HardwarePackage.GATEWAY__CONNECTED_BUSES:
				getConnectedBuses().clear();
				getConnectedBuses().addAll((Collection<? extends Bus>)newValue);
				return;
			case HardwarePackage.GATEWAY__ROUTED_PATHS:
				getRoutedPaths().clear();
				getRoutedPaths().addAll((Collection<? extends SignalPath>)newValue);
				return;
			case HardwarePackage.GATEWAY__FORWARDING_LATENCY_MS:
				setForwardingLatencyMs((Double)newValue);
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
			case HardwarePackage.GATEWAY__CONNECTED_BUSES:
				getConnectedBuses().clear();
				return;
			case HardwarePackage.GATEWAY__ROUTED_PATHS:
				getRoutedPaths().clear();
				return;
			case HardwarePackage.GATEWAY__FORWARDING_LATENCY_MS:
				setForwardingLatencyMs(FORWARDING_LATENCY_MS_EDEFAULT);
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
			case HardwarePackage.GATEWAY__CONNECTED_BUSES:
				return connectedBuses != null && !connectedBuses.isEmpty();
			case HardwarePackage.GATEWAY__ROUTED_PATHS:
				return routedPaths != null && !routedPaths.isEmpty();
			case HardwarePackage.GATEWAY__FORWARDING_LATENCY_MS:
				return forwardingLatencyMs != FORWARDING_LATENCY_MS_EDEFAULT;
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
		result.append(" (forwardingLatencyMs: ");
		result.append(forwardingLatencyMs);
		result.append(')');
		return result.toString();
	}

} //GatewayImpl
