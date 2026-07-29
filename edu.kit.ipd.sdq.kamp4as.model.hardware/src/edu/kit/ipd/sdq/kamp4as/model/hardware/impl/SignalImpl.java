/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.impl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Bus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Port;
import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;

import edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath;
import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Signal</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl#getPayloadBytes <em>Payload Bytes</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl#getCycleTimeMs <em>Cycle Time Ms</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl#getAsil <em>Asil</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl#getCal <em>Cal</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl#isAuthentic <em>Authentic</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl#isConfidential <em>Confidential</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl#getMaxLatencyMs <em>Max Latency Ms</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl#getCarriedBy <em>Carried By</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl#getSenderPort <em>Sender Port</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl#getReceiverPorts <em>Receiver Ports</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.SignalImpl#getPath <em>Path</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SignalImpl extends EntityImpl implements Signal {
	/**
	 * The default value of the '{@link #getPayloadBytes() <em>Payload Bytes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPayloadBytes()
	 * @generated
	 * @ordered
	 */
	protected static final int PAYLOAD_BYTES_EDEFAULT = 0;
	/**
	 * The cached value of the '{@link #getPayloadBytes() <em>Payload Bytes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPayloadBytes()
	 * @generated
	 * @ordered
	 */
	protected int payloadBytes = PAYLOAD_BYTES_EDEFAULT;
	/**
	 * The default value of the '{@link #getCycleTimeMs() <em>Cycle Time Ms</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCycleTimeMs()
	 * @generated
	 * @ordered
	 */
	protected static final double CYCLE_TIME_MS_EDEFAULT = 0.0;
	/**
	 * The cached value of the '{@link #getCycleTimeMs() <em>Cycle Time Ms</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCycleTimeMs()
	 * @generated
	 * @ordered
	 */
	protected double cycleTimeMs = CYCLE_TIME_MS_EDEFAULT;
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
	 * The default value of the '{@link #getCal() <em>Cal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCal()
	 * @generated
	 * @ordered
	 */
	protected static final CalLevel CAL_EDEFAULT = CalLevel.QM;
	/**
	 * The cached value of the '{@link #getCal() <em>Cal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCal()
	 * @generated
	 * @ordered
	 */
	protected CalLevel cal = CAL_EDEFAULT;
	/**
	 * The default value of the '{@link #isAuthentic() <em>Authentic</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isAuthentic()
	 * @generated
	 * @ordered
	 */
	protected static final boolean AUTHENTIC_EDEFAULT = false;
	/**
	 * The cached value of the '{@link #isAuthentic() <em>Authentic</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isAuthentic()
	 * @generated
	 * @ordered
	 */
	protected boolean authentic = AUTHENTIC_EDEFAULT;
	/**
	 * The default value of the '{@link #isConfidential() <em>Confidential</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isConfidential()
	 * @generated
	 * @ordered
	 */
	protected static final boolean CONFIDENTIAL_EDEFAULT = false;
	/**
	 * The cached value of the '{@link #isConfidential() <em>Confidential</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isConfidential()
	 * @generated
	 * @ordered
	 */
	protected boolean confidential = CONFIDENTIAL_EDEFAULT;
	/**
	 * The default value of the '{@link #getMaxLatencyMs() <em>Max Latency Ms</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxLatencyMs()
	 * @generated
	 * @ordered
	 */
	protected static final double MAX_LATENCY_MS_EDEFAULT = 0.0;
	/**
	 * The cached value of the '{@link #getMaxLatencyMs() <em>Max Latency Ms</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxLatencyMs()
	 * @generated
	 * @ordered
	 */
	protected double maxLatencyMs = MAX_LATENCY_MS_EDEFAULT;
	/**
	 * The cached value of the '{@link #getCarriedBy() <em>Carried By</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCarriedBy()
	 * @generated
	 * @ordered
	 */
	protected Bus carriedBy;
	/**
	 * The cached value of the '{@link #getSenderPort() <em>Sender Port</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSenderPort()
	 * @generated
	 * @ordered
	 */
	protected Port senderPort;
	/**
	 * The cached value of the '{@link #getReceiverPorts() <em>Receiver Ports</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getReceiverPorts()
	 * @generated
	 * @ordered
	 */
	protected EList<Port> receiverPorts;
	/**
	 * The cached value of the '{@link #getPath() <em>Path</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPath()
	 * @generated
	 * @ordered
	 */
	protected SignalPath path;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SignalImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return HardwarePackage.Literals.SIGNAL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getPayloadBytes() {
		return payloadBytes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPayloadBytes(int newPayloadBytes) {
		int oldPayloadBytes = payloadBytes;
		payloadBytes = newPayloadBytes;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SIGNAL__PAYLOAD_BYTES, oldPayloadBytes, payloadBytes));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getCycleTimeMs() {
		return cycleTimeMs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCycleTimeMs(double newCycleTimeMs) {
		double oldCycleTimeMs = cycleTimeMs;
		cycleTimeMs = newCycleTimeMs;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SIGNAL__CYCLE_TIME_MS, oldCycleTimeMs, cycleTimeMs));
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
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SIGNAL__ASIL, oldAsil, asil));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CalLevel getCal() {
		return cal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCal(CalLevel newCal) {
		CalLevel oldCal = cal;
		cal = newCal == null ? CAL_EDEFAULT : newCal;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SIGNAL__CAL, oldCal, cal));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isAuthentic() {
		return authentic;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAuthentic(boolean newAuthentic) {
		boolean oldAuthentic = authentic;
		authentic = newAuthentic;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SIGNAL__AUTHENTIC, oldAuthentic, authentic));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isConfidential() {
		return confidential;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setConfidential(boolean newConfidential) {
		boolean oldConfidential = confidential;
		confidential = newConfidential;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SIGNAL__CONFIDENTIAL, oldConfidential, confidential));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMaxLatencyMs() {
		return maxLatencyMs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxLatencyMs(double newMaxLatencyMs) {
		double oldMaxLatencyMs = maxLatencyMs;
		maxLatencyMs = newMaxLatencyMs;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SIGNAL__MAX_LATENCY_MS, oldMaxLatencyMs, maxLatencyMs));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Bus getCarriedBy() {
		if (carriedBy != null && carriedBy.eIsProxy()) {
			InternalEObject oldCarriedBy = (InternalEObject)carriedBy;
			carriedBy = (Bus)eResolveProxy(oldCarriedBy);
			if (carriedBy != oldCarriedBy) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, HardwarePackage.SIGNAL__CARRIED_BY, oldCarriedBy, carriedBy));
			}
		}
		return carriedBy;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Bus basicGetCarriedBy() {
		return carriedBy;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCarriedBy(Bus newCarriedBy) {
		Bus oldCarriedBy = carriedBy;
		carriedBy = newCarriedBy;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SIGNAL__CARRIED_BY, oldCarriedBy, carriedBy));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Port getSenderPort() {
		if (senderPort != null && senderPort.eIsProxy()) {
			InternalEObject oldSenderPort = (InternalEObject)senderPort;
			senderPort = (Port)eResolveProxy(oldSenderPort);
			if (senderPort != oldSenderPort) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, HardwarePackage.SIGNAL__SENDER_PORT, oldSenderPort, senderPort));
			}
		}
		return senderPort;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Port basicGetSenderPort() {
		return senderPort;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSenderPort(Port newSenderPort) {
		Port oldSenderPort = senderPort;
		senderPort = newSenderPort;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SIGNAL__SENDER_PORT, oldSenderPort, senderPort));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Port> getReceiverPorts() {
		if (receiverPorts == null) {
			receiverPorts = new EObjectResolvingEList<Port>(Port.class, this, HardwarePackage.SIGNAL__RECEIVER_PORTS);
		}
		return receiverPorts;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SignalPath getPath() {
		if (path != null && path.eIsProxy()) {
			InternalEObject oldPath = (InternalEObject)path;
			path = (SignalPath)eResolveProxy(oldPath);
			if (path != oldPath) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, HardwarePackage.SIGNAL__PATH, oldPath, path));
			}
		}
		return path;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SignalPath basicGetPath() {
		return path;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPath(SignalPath newPath) {
		SignalPath oldPath = path;
		path = newPath;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, HardwarePackage.SIGNAL__PATH, oldPath, path));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case HardwarePackage.SIGNAL__PAYLOAD_BYTES:
				return getPayloadBytes();
			case HardwarePackage.SIGNAL__CYCLE_TIME_MS:
				return getCycleTimeMs();
			case HardwarePackage.SIGNAL__ASIL:
				return getAsil();
			case HardwarePackage.SIGNAL__CAL:
				return getCal();
			case HardwarePackage.SIGNAL__AUTHENTIC:
				return isAuthentic();
			case HardwarePackage.SIGNAL__CONFIDENTIAL:
				return isConfidential();
			case HardwarePackage.SIGNAL__MAX_LATENCY_MS:
				return getMaxLatencyMs();
			case HardwarePackage.SIGNAL__CARRIED_BY:
				if (resolve) return getCarriedBy();
				return basicGetCarriedBy();
			case HardwarePackage.SIGNAL__SENDER_PORT:
				if (resolve) return getSenderPort();
				return basicGetSenderPort();
			case HardwarePackage.SIGNAL__RECEIVER_PORTS:
				return getReceiverPorts();
			case HardwarePackage.SIGNAL__PATH:
				if (resolve) return getPath();
				return basicGetPath();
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
			case HardwarePackage.SIGNAL__PAYLOAD_BYTES:
				setPayloadBytes((Integer)newValue);
				return;
			case HardwarePackage.SIGNAL__CYCLE_TIME_MS:
				setCycleTimeMs((Double)newValue);
				return;
			case HardwarePackage.SIGNAL__ASIL:
				setAsil((AsilLevel)newValue);
				return;
			case HardwarePackage.SIGNAL__CAL:
				setCal((CalLevel)newValue);
				return;
			case HardwarePackage.SIGNAL__AUTHENTIC:
				setAuthentic((Boolean)newValue);
				return;
			case HardwarePackage.SIGNAL__CONFIDENTIAL:
				setConfidential((Boolean)newValue);
				return;
			case HardwarePackage.SIGNAL__MAX_LATENCY_MS:
				setMaxLatencyMs((Double)newValue);
				return;
			case HardwarePackage.SIGNAL__CARRIED_BY:
				setCarriedBy((Bus)newValue);
				return;
			case HardwarePackage.SIGNAL__SENDER_PORT:
				setSenderPort((Port)newValue);
				return;
			case HardwarePackage.SIGNAL__RECEIVER_PORTS:
				getReceiverPorts().clear();
				getReceiverPorts().addAll((Collection<? extends Port>)newValue);
				return;
			case HardwarePackage.SIGNAL__PATH:
				setPath((SignalPath)newValue);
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
			case HardwarePackage.SIGNAL__PAYLOAD_BYTES:
				setPayloadBytes(PAYLOAD_BYTES_EDEFAULT);
				return;
			case HardwarePackage.SIGNAL__CYCLE_TIME_MS:
				setCycleTimeMs(CYCLE_TIME_MS_EDEFAULT);
				return;
			case HardwarePackage.SIGNAL__ASIL:
				setAsil(ASIL_EDEFAULT);
				return;
			case HardwarePackage.SIGNAL__CAL:
				setCal(CAL_EDEFAULT);
				return;
			case HardwarePackage.SIGNAL__AUTHENTIC:
				setAuthentic(AUTHENTIC_EDEFAULT);
				return;
			case HardwarePackage.SIGNAL__CONFIDENTIAL:
				setConfidential(CONFIDENTIAL_EDEFAULT);
				return;
			case HardwarePackage.SIGNAL__MAX_LATENCY_MS:
				setMaxLatencyMs(MAX_LATENCY_MS_EDEFAULT);
				return;
			case HardwarePackage.SIGNAL__CARRIED_BY:
				setCarriedBy((Bus)null);
				return;
			case HardwarePackage.SIGNAL__SENDER_PORT:
				setSenderPort((Port)null);
				return;
			case HardwarePackage.SIGNAL__RECEIVER_PORTS:
				getReceiverPorts().clear();
				return;
			case HardwarePackage.SIGNAL__PATH:
				setPath((SignalPath)null);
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
			case HardwarePackage.SIGNAL__PAYLOAD_BYTES:
				return payloadBytes != PAYLOAD_BYTES_EDEFAULT;
			case HardwarePackage.SIGNAL__CYCLE_TIME_MS:
				return cycleTimeMs != CYCLE_TIME_MS_EDEFAULT;
			case HardwarePackage.SIGNAL__ASIL:
				return asil != ASIL_EDEFAULT;
			case HardwarePackage.SIGNAL__CAL:
				return cal != CAL_EDEFAULT;
			case HardwarePackage.SIGNAL__AUTHENTIC:
				return authentic != AUTHENTIC_EDEFAULT;
			case HardwarePackage.SIGNAL__CONFIDENTIAL:
				return confidential != CONFIDENTIAL_EDEFAULT;
			case HardwarePackage.SIGNAL__MAX_LATENCY_MS:
				return maxLatencyMs != MAX_LATENCY_MS_EDEFAULT;
			case HardwarePackage.SIGNAL__CARRIED_BY:
				return carriedBy != null;
			case HardwarePackage.SIGNAL__SENDER_PORT:
				return senderPort != null;
			case HardwarePackage.SIGNAL__RECEIVER_PORTS:
				return receiverPorts != null && !receiverPorts.isEmpty();
			case HardwarePackage.SIGNAL__PATH:
				return path != null;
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
		result.append(" (payloadBytes: ");
		result.append(payloadBytes);
		result.append(", cycleTimeMs: ");
		result.append(cycleTimeMs);
		result.append(", asil: ");
		result.append(asil);
		result.append(", cal: ");
		result.append(cal);
		result.append(", authentic: ");
		result.append(authentic);
		result.append(", confidential: ");
		result.append(confidential);
		result.append(", maxLatencyMs: ");
		result.append(maxLatencyMs);
		result.append(')');
		return result.toString();
	}

} //SignalImpl
