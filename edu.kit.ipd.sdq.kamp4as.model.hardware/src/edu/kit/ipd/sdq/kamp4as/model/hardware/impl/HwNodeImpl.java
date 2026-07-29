/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.impl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Hw Node</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HwNodeImpl#getPorts <em>Ports</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HwNodeImpl#getAsil <em>Asil</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.HwNodeImpl#getPowerConsumptionWatts <em>Power Consumption Watts</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class HwNodeImpl extends EntityImpl implements HwNode {
	/**
	 * The cached value of the '{@link #getPorts() <em>Ports</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPorts()
	 * @generated
	 * @ordered
	 */
	protected EList<Port> ports;
	/**
	 * The default value of the '{@link #getAsil() <em>Asil</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAsil()
	 * @generated
	 * @ordered
	 */
	protected static final AsilLevel ASIL_EDEFAULT = AsilLevel.QM;
	/**
	 * The cached value of the '{@link #getAsil() <em>Asil</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAsil()
	 * @generated
	 * @ordered
	 */
	protected AsilLevel asil = ASIL_EDEFAULT;
	/**
	 * The default value of the '{@link #getPowerConsumptionWatts() <em>Power Consumption Watts</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPowerConsumptionWatts()
	 * @generated
	 * @ordered
	 */
	protected static final double POWER_CONSUMPTION_WATTS_EDEFAULT = 0.0;
	/**
	 * The cached value of the '{@link #getPowerConsumptionWatts() <em>Power Consumption Watts</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPowerConsumptionWatts()
	 * @generated
	 * @ordered
	 */
	protected double powerConsumptionWatts = POWER_CONSUMPTION_WATTS_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected HwNodeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return HardwarePackage.Literals.HW_NODE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Port> getPorts() {
		if (ports == null) {
			ports = new EObjectContainmentEList<Port>(Port.class, this, HardwarePackage.HW_NODE__PORTS);
		}
		return ports;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AsilLevel getAsil() {
		return asil;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAsil(AsilLevel newAsil) {
		AsilLevel oldAsil = asil;
		asil = newAsil == null ? ASIL_EDEFAULT : newAsil;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.HW_NODE__ASIL, oldAsil, asil));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getPowerConsumptionWatts() {
		return powerConsumptionWatts;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPowerConsumptionWatts(double newPowerConsumptionWatts) {
		double oldPowerConsumptionWatts = powerConsumptionWatts;
		powerConsumptionWatts = newPowerConsumptionWatts;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.HW_NODE__POWER_CONSUMPTION_WATTS, oldPowerConsumptionWatts, powerConsumptionWatts));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case HardwarePackage.HW_NODE__PORTS:
				return ((InternalEList<?>)getPorts()).basicRemove(otherEnd, msgs);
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
			case HardwarePackage.HW_NODE__PORTS:
				return getPorts();
			case HardwarePackage.HW_NODE__ASIL:
				return getAsil();
			case HardwarePackage.HW_NODE__POWER_CONSUMPTION_WATTS:
				return getPowerConsumptionWatts();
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
			case HardwarePackage.HW_NODE__PORTS:
				getPorts().clear();
				getPorts().addAll((Collection<? extends Port>)newValue);
				return;
			case HardwarePackage.HW_NODE__ASIL:
				setAsil((AsilLevel)newValue);
				return;
			case HardwarePackage.HW_NODE__POWER_CONSUMPTION_WATTS:
				setPowerConsumptionWatts((Double)newValue);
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
			case HardwarePackage.HW_NODE__PORTS:
				getPorts().clear();
				return;
			case HardwarePackage.HW_NODE__ASIL:
				setAsil(ASIL_EDEFAULT);
				return;
			case HardwarePackage.HW_NODE__POWER_CONSUMPTION_WATTS:
				setPowerConsumptionWatts(POWER_CONSUMPTION_WATTS_EDEFAULT);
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
			case HardwarePackage.HW_NODE__PORTS:
				return ports != null && !ports.isEmpty();
			case HardwarePackage.HW_NODE__ASIL:
				return asil != ASIL_EDEFAULT;
			case HardwarePackage.HW_NODE__POWER_CONSUMPTION_WATTS:
				return powerConsumptionWatts != POWER_CONSUMPTION_WATTS_EDEFAULT;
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
		result.append(" (asil: ");
		result.append(asil);
		result.append(", powerConsumptionWatts: ");
		result.append(powerConsumptionWatts);
		result.append(')');
		return result.toString();
	}

} //HwNodeImpl
