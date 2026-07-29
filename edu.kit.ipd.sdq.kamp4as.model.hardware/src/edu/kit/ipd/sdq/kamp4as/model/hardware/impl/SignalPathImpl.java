/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.impl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;
import edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath;

import java.util.Collection;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Signal Path</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalPathImpl#getHops <em>Hops</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalPathImpl#getGateways <em>Gateways</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SignalPathImpl extends EntityImpl implements SignalPath {
	/**
	 * The cached value of the '{@link #getHops() <em>Hops</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHops()
	 * @generated
	 * @ordered
	 */
	protected EList<Bus> hops;
	/**
	 * The cached value of the '{@link #getGateways() <em>Gateways</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGateways()
	 * @generated
	 * @ordered
	 */
	protected EList<Gateway> gateways;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SignalPathImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return HardwarePackage.Literals.SIGNAL_PATH;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Bus> getHops() {
		if (hops == null) {
			hops = new EObjectResolvingEList<Bus>(Bus.class, this, HardwarePackage.SIGNAL_PATH__HOPS);
		}
		return hops;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Gateway> getGateways() {
		if (gateways == null) {
			gateways = new EObjectResolvingEList<Gateway>(Gateway.class, this, HardwarePackage.SIGNAL_PATH__GATEWAYS);
		}
		return gateways;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case HardwarePackage.SIGNAL_PATH__HOPS:
				return getHops();
			case HardwarePackage.SIGNAL_PATH__GATEWAYS:
				return getGateways();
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
			case HardwarePackage.SIGNAL_PATH__HOPS:
				getHops().clear();
				getHops().addAll((Collection<? extends Bus>)newValue);
				return;
			case HardwarePackage.SIGNAL_PATH__GATEWAYS:
				getGateways().clear();
				getGateways().addAll((Collection<? extends Gateway>)newValue);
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
			case HardwarePackage.SIGNAL_PATH__HOPS:
				getHops().clear();
				return;
			case HardwarePackage.SIGNAL_PATH__GATEWAYS:
				getGateways().clear();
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
			case HardwarePackage.SIGNAL_PATH__HOPS:
				return hops != null && !hops.isEmpty();
			case HardwarePackage.SIGNAL_PATH__GATEWAYS:
				return gateways != null && !gateways.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //SignalPathImpl
