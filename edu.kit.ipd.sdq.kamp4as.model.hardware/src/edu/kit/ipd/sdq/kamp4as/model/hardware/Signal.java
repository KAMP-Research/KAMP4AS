/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;

import org.eclipse.emf.common.util.EList;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Signal</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getPayloadBytes <em>Payload Bytes</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getCycleTimeMs <em>Cycle Time Ms</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getAsil <em>Asil</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getCal <em>Cal</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#isAuthentic <em>Authentic</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#isConfidential <em>Confidential</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getMaxLatencyMs <em>Max Latency Ms</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getCarriedBy <em>Carried By</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getSenderPort <em>Sender Port</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getReceiverPorts <em>Receiver Ports</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getPath <em>Path</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignal()
 * @model
 * @generated
 */
public interface Signal extends Entity {

	/**
	 * Returns the value of the '<em><b>Payload Bytes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Payload Bytes</em>' attribute.
	 * @see #setPayloadBytes(int)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignal_PayloadBytes()
	 * @model
	 * @generated
	 */
	int getPayloadBytes();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getPayloadBytes <em>Payload Bytes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Payload Bytes</em>' attribute.
	 * @see #getPayloadBytes()
	 * @generated
	 */
	void setPayloadBytes(int value);

	/**
	 * Returns the value of the '<em><b>Cycle Time Ms</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cycle Time Ms</em>' attribute.
	 * @see #setCycleTimeMs(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignal_CycleTimeMs()
	 * @model
	 * @generated
	 */
	double getCycleTimeMs();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getCycleTimeMs <em>Cycle Time Ms</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cycle Time Ms</em>' attribute.
	 * @see #getCycleTimeMs()
	 * @generated
	 */
	void setCycleTimeMs(double value);

	/**
	 * Returns the value of the '<em><b>Asil</b></em>' attribute.
	 * The literals are from the enumeration {@link edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Asil</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel
	 * @see #setAsil(AsilLevel)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignal_Asil()
	 * @model
	 * @generated
	 */
	AsilLevel getAsil();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getAsil <em>Asil</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Asil</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel
	 * @see #getAsil()
	 * @generated
	 */
	void setAsil(AsilLevel value);

	/**
	 * Returns the value of the '<em><b>Cal</b></em>' attribute.
	 * The literals are from the enumeration {@link edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cal</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel
	 * @see #setCal(CalLevel)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignal_Cal()
	 * @model
	 * @generated
	 */
	CalLevel getCal();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getCal <em>Cal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cal</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.CalLevel
	 * @see #getCal()
	 * @generated
	 */
	void setCal(CalLevel value);

	/**
	 * Returns the value of the '<em><b>Authentic</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Authentic</em>' attribute.
	 * @see #setAuthentic(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignal_Authentic()
	 * @model
	 * @generated
	 */
	boolean isAuthentic();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#isAuthentic <em>Authentic</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Authentic</em>' attribute.
	 * @see #isAuthentic()
	 * @generated
	 */
	void setAuthentic(boolean value);

	/**
	 * Returns the value of the '<em><b>Confidential</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Confidential</em>' attribute.
	 * @see #setConfidential(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignal_Confidential()
	 * @model
	 * @generated
	 */
	boolean isConfidential();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#isConfidential <em>Confidential</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Confidential</em>' attribute.
	 * @see #isConfidential()
	 * @generated
	 */
	void setConfidential(boolean value);

	/**
	 * Returns the value of the '<em><b>Max Latency Ms</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Latency Ms</em>' attribute.
	 * @see #setMaxLatencyMs(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignal_MaxLatencyMs()
	 * @model
	 * @generated
	 */
	double getMaxLatencyMs();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getMaxLatencyMs <em>Max Latency Ms</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Latency Ms</em>' attribute.
	 * @see #getMaxLatencyMs()
	 * @generated
	 */
	void setMaxLatencyMs(double value);

	/**
	 * Returns the value of the '<em><b>Carried By</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Carried By</em>' reference.
	 * @see #setCarriedBy(Bus)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignal_CarriedBy()
	 * @model
	 * @generated
	 */
	Bus getCarriedBy();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getCarriedBy <em>Carried By</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Carried By</em>' reference.
	 * @see #getCarriedBy()
	 * @generated
	 */
	void setCarriedBy(Bus value);

	/**
	 * Returns the value of the '<em><b>Sender Port</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sender Port</em>' reference.
	 * @see #setSenderPort(Port)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignal_SenderPort()
	 * @model
	 * @generated
	 */
	Port getSenderPort();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getSenderPort <em>Sender Port</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Sender Port</em>' reference.
	 * @see #getSenderPort()
	 * @generated
	 */
	void setSenderPort(Port value);

	/**
	 * Returns the value of the '<em><b>Receiver Ports</b></em>' reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.hardware.Port}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Receiver Ports</em>' reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignal_ReceiverPorts()
	 * @model
	 * @generated
	 */
	EList<Port> getReceiverPorts();

	/**
	 * Returns the value of the '<em><b>Path</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Path</em>' reference.
	 * @see #setPath(SignalPath)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSignal_Path()
	 * @model
	 * @generated
	 */
	SignalPath getPath();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Signal#getPath <em>Path</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Path</em>' reference.
	 * @see #getPath()
	 * @generated
	 */
	void setPath(SignalPath value);
} // Signal
