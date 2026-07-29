/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.impl.ChangePropagationStepImpl;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyActuator;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyAllocation;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyBus;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyDcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyEcu;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyGateway;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyHarness;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyPowerRail;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySensor;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ChangePropagationDueToHardwareChange;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Change Propagation Due To Hardware Change</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl#getEcuModifications <em>Ecu Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl#getDcuModifications <em>Dcu Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl#getBusModifications <em>Bus Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl#getGatewayModifications <em>Gateway Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl#getSignalModifications <em>Signal Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl#getHarnessModifications <em>Harness Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl#getAllocationModifications <em>Allocation Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl#getSensorModifications <em>Sensor Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl#getActuatorModifications <em>Actuator Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl#getPowerRailModifications <em>Power Rail Modifications</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ChangePropagationDueToHardwareChangeImpl#getServiceModifications <em>Service Modifications</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ChangePropagationDueToHardwareChangeImpl extends ChangePropagationStepImpl implements ChangePropagationDueToHardwareChange {
	/**
	 * The cached value of the '{@link #getEcuModifications() <em>Ecu Modifications</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEcuModifications()
	 * @generated
	 * @ordered
	 */
	protected EList<ASModifyEcu> ecuModifications;

	/**
	 * The cached value of the '{@link #getDcuModifications() <em>Dcu Modifications</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDcuModifications()
	 * @generated
	 * @ordered
	 */
	protected EList<ASModifyDcu> dcuModifications;

	/**
	 * The cached value of the '{@link #getBusModifications() <em>Bus Modifications</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBusModifications()
	 * @generated
	 * @ordered
	 */
	protected EList<ASModifyBus> busModifications;

	/**
	 * The cached value of the '{@link #getGatewayModifications() <em>Gateway Modifications</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGatewayModifications()
	 * @generated
	 * @ordered
	 */
	protected EList<ASModifyGateway> gatewayModifications;

	/**
	 * The cached value of the '{@link #getSignalModifications() <em>Signal Modifications</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSignalModifications()
	 * @generated
	 * @ordered
	 */
	protected EList<ASModifySignal> signalModifications;

	/**
	 * The cached value of the '{@link #getHarnessModifications() <em>Harness Modifications</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHarnessModifications()
	 * @generated
	 * @ordered
	 */
	protected EList<ASModifyHarness> harnessModifications;

	/**
	 * The cached value of the '{@link #getAllocationModifications() <em>Allocation Modifications</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAllocationModifications()
	 * @generated
	 * @ordered
	 */
	protected EList<ASModifyAllocation> allocationModifications;

	/**
	 * The cached value of the '{@link #getSensorModifications() <em>Sensor Modifications</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSensorModifications()
	 * @generated
	 * @ordered
	 */
	protected EList<ASModifySensor> sensorModifications;

	/**
	 * The cached value of the '{@link #getActuatorModifications() <em>Actuator Modifications</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getActuatorModifications()
	 * @generated
	 * @ordered
	 */
	protected EList<ASModifyActuator> actuatorModifications;

	/**
	 * The cached value of the '{@link #getPowerRailModifications() <em>Power Rail Modifications</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPowerRailModifications()
	 * @generated
	 * @ordered
	 */
	protected EList<ASModifyPowerRail> powerRailModifications;

	/**
	 * The cached value of the '{@link #getServiceModifications() <em>Service Modifications</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getServiceModifications()
	 * @generated
	 * @ordered
	 */
	protected EList<ASModifyService> serviceModifications;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ChangePropagationDueToHardwareChangeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ModificationmarksPackage.Literals.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ASModifyEcu> getEcuModifications() {
		if (ecuModifications == null) {
			ecuModifications = new EObjectContainmentEList<ASModifyEcu>(ASModifyEcu.class, this, ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ECU_MODIFICATIONS);
		}
		return ecuModifications;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ASModifyDcu> getDcuModifications() {
		if (dcuModifications == null) {
			dcuModifications = new EObjectContainmentEList<ASModifyDcu>(ASModifyDcu.class, this, ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__DCU_MODIFICATIONS);
		}
		return dcuModifications;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ASModifyBus> getBusModifications() {
		if (busModifications == null) {
			busModifications = new EObjectContainmentEList<ASModifyBus>(ASModifyBus.class, this, ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__BUS_MODIFICATIONS);
		}
		return busModifications;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ASModifyGateway> getGatewayModifications() {
		if (gatewayModifications == null) {
			gatewayModifications = new EObjectContainmentEList<ASModifyGateway>(ASModifyGateway.class, this, ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__GATEWAY_MODIFICATIONS);
		}
		return gatewayModifications;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ASModifySignal> getSignalModifications() {
		if (signalModifications == null) {
			signalModifications = new EObjectContainmentEList<ASModifySignal>(ASModifySignal.class, this, ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SIGNAL_MODIFICATIONS);
		}
		return signalModifications;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ASModifyHarness> getHarnessModifications() {
		if (harnessModifications == null) {
			harnessModifications = new EObjectContainmentEList<ASModifyHarness>(ASModifyHarness.class, this, ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__HARNESS_MODIFICATIONS);
		}
		return harnessModifications;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ASModifyAllocation> getAllocationModifications() {
		if (allocationModifications == null) {
			allocationModifications = new EObjectContainmentEList<ASModifyAllocation>(ASModifyAllocation.class, this, ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ALLOCATION_MODIFICATIONS);
		}
		return allocationModifications;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ASModifySensor> getSensorModifications() {
		if (sensorModifications == null) {
			sensorModifications = new EObjectContainmentEList<ASModifySensor>(ASModifySensor.class, this, ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SENSOR_MODIFICATIONS);
		}
		return sensorModifications;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ASModifyActuator> getActuatorModifications() {
		if (actuatorModifications == null) {
			actuatorModifications = new EObjectContainmentEList<ASModifyActuator>(ASModifyActuator.class, this, ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ACTUATOR_MODIFICATIONS);
		}
		return actuatorModifications;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ASModifyPowerRail> getPowerRailModifications() {
		if (powerRailModifications == null) {
			powerRailModifications = new EObjectContainmentEList<ASModifyPowerRail>(ASModifyPowerRail.class, this, ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__POWER_RAIL_MODIFICATIONS);
		}
		return powerRailModifications;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ASModifyService> getServiceModifications() {
		if (serviceModifications == null) {
			serviceModifications = new EObjectContainmentEList<ASModifyService>(ASModifyService.class, this, ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SERVICE_MODIFICATIONS);
		}
		return serviceModifications;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ECU_MODIFICATIONS:
				return ((InternalEList<?>)getEcuModifications()).basicRemove(otherEnd, msgs);
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__DCU_MODIFICATIONS:
				return ((InternalEList<?>)getDcuModifications()).basicRemove(otherEnd, msgs);
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__BUS_MODIFICATIONS:
				return ((InternalEList<?>)getBusModifications()).basicRemove(otherEnd, msgs);
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__GATEWAY_MODIFICATIONS:
				return ((InternalEList<?>)getGatewayModifications()).basicRemove(otherEnd, msgs);
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SIGNAL_MODIFICATIONS:
				return ((InternalEList<?>)getSignalModifications()).basicRemove(otherEnd, msgs);
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__HARNESS_MODIFICATIONS:
				return ((InternalEList<?>)getHarnessModifications()).basicRemove(otherEnd, msgs);
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ALLOCATION_MODIFICATIONS:
				return ((InternalEList<?>)getAllocationModifications()).basicRemove(otherEnd, msgs);
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SENSOR_MODIFICATIONS:
				return ((InternalEList<?>)getSensorModifications()).basicRemove(otherEnd, msgs);
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ACTUATOR_MODIFICATIONS:
				return ((InternalEList<?>)getActuatorModifications()).basicRemove(otherEnd, msgs);
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__POWER_RAIL_MODIFICATIONS:
				return ((InternalEList<?>)getPowerRailModifications()).basicRemove(otherEnd, msgs);
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SERVICE_MODIFICATIONS:
				return ((InternalEList<?>)getServiceModifications()).basicRemove(otherEnd, msgs);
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
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ECU_MODIFICATIONS:
				return getEcuModifications();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__DCU_MODIFICATIONS:
				return getDcuModifications();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__BUS_MODIFICATIONS:
				return getBusModifications();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__GATEWAY_MODIFICATIONS:
				return getGatewayModifications();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SIGNAL_MODIFICATIONS:
				return getSignalModifications();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__HARNESS_MODIFICATIONS:
				return getHarnessModifications();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ALLOCATION_MODIFICATIONS:
				return getAllocationModifications();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SENSOR_MODIFICATIONS:
				return getSensorModifications();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ACTUATOR_MODIFICATIONS:
				return getActuatorModifications();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__POWER_RAIL_MODIFICATIONS:
				return getPowerRailModifications();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SERVICE_MODIFICATIONS:
				return getServiceModifications();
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
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ECU_MODIFICATIONS:
				getEcuModifications().clear();
				getEcuModifications().addAll((Collection<? extends ASModifyEcu>)newValue);
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__DCU_MODIFICATIONS:
				getDcuModifications().clear();
				getDcuModifications().addAll((Collection<? extends ASModifyDcu>)newValue);
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__BUS_MODIFICATIONS:
				getBusModifications().clear();
				getBusModifications().addAll((Collection<? extends ASModifyBus>)newValue);
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__GATEWAY_MODIFICATIONS:
				getGatewayModifications().clear();
				getGatewayModifications().addAll((Collection<? extends ASModifyGateway>)newValue);
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SIGNAL_MODIFICATIONS:
				getSignalModifications().clear();
				getSignalModifications().addAll((Collection<? extends ASModifySignal>)newValue);
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__HARNESS_MODIFICATIONS:
				getHarnessModifications().clear();
				getHarnessModifications().addAll((Collection<? extends ASModifyHarness>)newValue);
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ALLOCATION_MODIFICATIONS:
				getAllocationModifications().clear();
				getAllocationModifications().addAll((Collection<? extends ASModifyAllocation>)newValue);
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SENSOR_MODIFICATIONS:
				getSensorModifications().clear();
				getSensorModifications().addAll((Collection<? extends ASModifySensor>)newValue);
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ACTUATOR_MODIFICATIONS:
				getActuatorModifications().clear();
				getActuatorModifications().addAll((Collection<? extends ASModifyActuator>)newValue);
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__POWER_RAIL_MODIFICATIONS:
				getPowerRailModifications().clear();
				getPowerRailModifications().addAll((Collection<? extends ASModifyPowerRail>)newValue);
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SERVICE_MODIFICATIONS:
				getServiceModifications().clear();
				getServiceModifications().addAll((Collection<? extends ASModifyService>)newValue);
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
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ECU_MODIFICATIONS:
				getEcuModifications().clear();
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__DCU_MODIFICATIONS:
				getDcuModifications().clear();
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__BUS_MODIFICATIONS:
				getBusModifications().clear();
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__GATEWAY_MODIFICATIONS:
				getGatewayModifications().clear();
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SIGNAL_MODIFICATIONS:
				getSignalModifications().clear();
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__HARNESS_MODIFICATIONS:
				getHarnessModifications().clear();
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ALLOCATION_MODIFICATIONS:
				getAllocationModifications().clear();
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SENSOR_MODIFICATIONS:
				getSensorModifications().clear();
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ACTUATOR_MODIFICATIONS:
				getActuatorModifications().clear();
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__POWER_RAIL_MODIFICATIONS:
				getPowerRailModifications().clear();
				return;
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SERVICE_MODIFICATIONS:
				getServiceModifications().clear();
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
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ECU_MODIFICATIONS:
				return ecuModifications != null && !ecuModifications.isEmpty();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__DCU_MODIFICATIONS:
				return dcuModifications != null && !dcuModifications.isEmpty();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__BUS_MODIFICATIONS:
				return busModifications != null && !busModifications.isEmpty();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__GATEWAY_MODIFICATIONS:
				return gatewayModifications != null && !gatewayModifications.isEmpty();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SIGNAL_MODIFICATIONS:
				return signalModifications != null && !signalModifications.isEmpty();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__HARNESS_MODIFICATIONS:
				return harnessModifications != null && !harnessModifications.isEmpty();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ALLOCATION_MODIFICATIONS:
				return allocationModifications != null && !allocationModifications.isEmpty();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SENSOR_MODIFICATIONS:
				return sensorModifications != null && !sensorModifications.isEmpty();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__ACTUATOR_MODIFICATIONS:
				return actuatorModifications != null && !actuatorModifications.isEmpty();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__POWER_RAIL_MODIFICATIONS:
				return powerRailModifications != null && !powerRailModifications.isEmpty();
			case ModificationmarksPackage.CHANGE_PROPAGATION_DUE_TO_HARDWARE_CHANGE__SERVICE_MODIFICATIONS:
				return serviceModifications != null && !serviceModifications.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ChangePropagationDueToHardwareChangeImpl
