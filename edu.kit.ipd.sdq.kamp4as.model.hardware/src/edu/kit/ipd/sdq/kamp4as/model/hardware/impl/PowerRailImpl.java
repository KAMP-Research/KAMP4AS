/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.impl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;
import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail;

import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Power Rail</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRailImpl#getVoltage <em>Voltage</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRailImpl#getMaxPowerWatts <em>Max Power Watts</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRailImpl#getFuseRatingAmps <em>Fuse Rating Amps</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRailImpl#getSuppliedNodes <em>Supplied Nodes</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PowerRailImpl extends EntityImpl implements PowerRail {
	/**
	 * The default value of the '{@link #getVoltage() <em>Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVoltage()
	 * @generated
	 * @ordered
	 */
	protected static final double VOLTAGE_EDEFAULT = 12.0;
	/**
	 * The cached value of the '{@link #getVoltage() <em>Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVoltage()
	 * @generated
	 * @ordered
	 */
	protected double voltage = VOLTAGE_EDEFAULT;
	/**
	 * The default value of the '{@link #getMaxPowerWatts() <em>Max Power Watts</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxPowerWatts()
	 * @generated
	 * @ordered
	 */
	protected static final double MAX_POWER_WATTS_EDEFAULT = 0.0;
	/**
	 * The cached value of the '{@link #getMaxPowerWatts() <em>Max Power Watts</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxPowerWatts()
	 * @generated
	 * @ordered
	 */
	protected double maxPowerWatts = MAX_POWER_WATTS_EDEFAULT;
	/**
	 * The default value of the '{@link #getFuseRatingAmps() <em>Fuse Rating Amps</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFuseRatingAmps()
	 * @generated
	 * @ordered
	 */
	protected static final double FUSE_RATING_AMPS_EDEFAULT = 0.0;
	/**
	 * The cached value of the '{@link #getFuseRatingAmps() <em>Fuse Rating Amps</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFuseRatingAmps()
	 * @generated
	 * @ordered
	 */
	protected double fuseRatingAmps = FUSE_RATING_AMPS_EDEFAULT;
	/**
	 * The cached value of the '{@link #getSuppliedNodes() <em>Supplied Nodes</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSuppliedNodes()
	 * @generated
	 * @ordered
	 */
	protected EList<HwNode> suppliedNodes;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PowerRailImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return HardwarePackage.Literals.POWER_RAIL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getVoltage() {
		return voltage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVoltage(double newVoltage) {
		double oldVoltage = voltage;
		voltage = newVoltage;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.POWER_RAIL__VOLTAGE, oldVoltage, voltage));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMaxPowerWatts() {
		return maxPowerWatts;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxPowerWatts(double newMaxPowerWatts) {
		double oldMaxPowerWatts = maxPowerWatts;
		maxPowerWatts = newMaxPowerWatts;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.POWER_RAIL__MAX_POWER_WATTS, oldMaxPowerWatts, maxPowerWatts));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getFuseRatingAmps() {
		return fuseRatingAmps;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFuseRatingAmps(double newFuseRatingAmps) {
		double oldFuseRatingAmps = fuseRatingAmps;
		fuseRatingAmps = newFuseRatingAmps;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.POWER_RAIL__FUSE_RATING_AMPS, oldFuseRatingAmps, fuseRatingAmps));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<HwNode> getSuppliedNodes() {
		if (suppliedNodes == null) {
			suppliedNodes = new EObjectResolvingEList<HwNode>(HwNode.class, this, HardwarePackage.POWER_RAIL__SUPPLIED_NODES);
		}
		return suppliedNodes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case HardwarePackage.POWER_RAIL__VOLTAGE:
				return getVoltage();
			case HardwarePackage.POWER_RAIL__MAX_POWER_WATTS:
				return getMaxPowerWatts();
			case HardwarePackage.POWER_RAIL__FUSE_RATING_AMPS:
				return getFuseRatingAmps();
			case HardwarePackage.POWER_RAIL__SUPPLIED_NODES:
				return getSuppliedNodes();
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
			case HardwarePackage.POWER_RAIL__VOLTAGE:
				setVoltage((Double)newValue);
				return;
			case HardwarePackage.POWER_RAIL__MAX_POWER_WATTS:
				setMaxPowerWatts((Double)newValue);
				return;
			case HardwarePackage.POWER_RAIL__FUSE_RATING_AMPS:
				setFuseRatingAmps((Double)newValue);
				return;
			case HardwarePackage.POWER_RAIL__SUPPLIED_NODES:
				getSuppliedNodes().clear();
				getSuppliedNodes().addAll((Collection<? extends HwNode>)newValue);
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
			case HardwarePackage.POWER_RAIL__VOLTAGE:
				setVoltage(VOLTAGE_EDEFAULT);
				return;
			case HardwarePackage.POWER_RAIL__MAX_POWER_WATTS:
				setMaxPowerWatts(MAX_POWER_WATTS_EDEFAULT);
				return;
			case HardwarePackage.POWER_RAIL__FUSE_RATING_AMPS:
				setFuseRatingAmps(FUSE_RATING_AMPS_EDEFAULT);
				return;
			case HardwarePackage.POWER_RAIL__SUPPLIED_NODES:
				getSuppliedNodes().clear();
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
			case HardwarePackage.POWER_RAIL__VOLTAGE:
				return voltage != VOLTAGE_EDEFAULT;
			case HardwarePackage.POWER_RAIL__MAX_POWER_WATTS:
				return maxPowerWatts != MAX_POWER_WATTS_EDEFAULT;
			case HardwarePackage.POWER_RAIL__FUSE_RATING_AMPS:
				return fuseRatingAmps != FUSE_RATING_AMPS_EDEFAULT;
			case HardwarePackage.POWER_RAIL__SUPPLIED_NODES:
				return suppliedNodes != null && !suppliedNodes.isEmpty();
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
		result.append(" (voltage: ");
		result.append(voltage);
		result.append(", maxPowerWatts: ");
		result.append(maxPowerWatts);
		result.append(", fuseRatingAmps: ");
		result.append(fuseRatingAmps);
		result.append(')');
		return result.toString();
	}

} //PowerRailImpl
