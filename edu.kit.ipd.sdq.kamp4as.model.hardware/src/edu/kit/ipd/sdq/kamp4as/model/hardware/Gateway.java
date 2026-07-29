/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;

import org.eclipse.emf.common.util.EList;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Gateway</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway#getConnectedBuses <em>Connected Buses</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway#getRoutedPaths <em>Routed Paths</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway#getForwardingLatencyMs <em>Forwarding Latency Ms</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getGateway()
 * @model
 * @generated
 */
public interface Gateway extends Entity {

	/**
	 * Returns the value of the '<em><b>Connected Buses</b></em>' reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Connected Buses</em>' reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getGateway_ConnectedBuses()
	 * @model
	 * @generated
	 */
	EList<Bus> getConnectedBuses();

	/**
	 * Returns the value of the '<em><b>Routed Paths</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.hardware.SignalPath}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Routed Paths</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getGateway_RoutedPaths()
	 * @model containment="true"
	 * @generated
	 */
	EList<SignalPath> getRoutedPaths();

	/**
	 * Returns the value of the '<em><b>Forwarding Latency Ms</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Forwarding Latency Ms</em>' attribute.
	 * @see #setForwardingLatencyMs(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getGateway_ForwardingLatencyMs()
	 * @model
	 * @generated
	 */
	double getForwardingLatencyMs();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway#getForwardingLatencyMs <em>Forwarding Latency Ms</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Forwarding Latency Ms</em>' attribute.
	 * @see #getForwardingLatencyMs()
	 * @generated
	 */
	void setForwardingLatencyMs(double value);
} // Gateway
