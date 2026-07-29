/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;

import org.eclipse.emf.common.util.EList;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Bus</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getBaudrate <em>Baudrate</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getCurrentBusLoad <em>Current Bus Load</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getMaxBusLoad <em>Max Bus Load</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getAttachedNodes <em>Attached Nodes</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getSecurityZone <em>Security Zone</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getBus()
 * @model abstract="true"
 * @generated
 */
public interface Bus extends Entity {

	/**
	 * Returns the value of the '<em><b>Baudrate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Baudrate</em>' attribute.
	 * @see #setBaudrate(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getBus_Baudrate()
	 * @model
	 * @generated
	 */
	double getBaudrate();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getBaudrate <em>Baudrate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Baudrate</em>' attribute.
	 * @see #getBaudrate()
	 * @generated
	 */
	void setBaudrate(double value);

	/**
	 * Returns the value of the '<em><b>Current Bus Load</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Current Bus Load</em>' attribute.
	 * @see #setCurrentBusLoad(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getBus_CurrentBusLoad()
	 * @model
	 * @generated
	 */
	double getCurrentBusLoad();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getCurrentBusLoad <em>Current Bus Load</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Current Bus Load</em>' attribute.
	 * @see #getCurrentBusLoad()
	 * @generated
	 */
	void setCurrentBusLoad(double value);

	/**
	 * Returns the value of the '<em><b>Max Bus Load</b></em>' attribute.
	 * The default value is <code>"0.8"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Bus Load</em>' attribute.
	 * @see #setMaxBusLoad(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getBus_MaxBusLoad()
	 * @model default="0.8"
	 * @generated
	 */
	double getMaxBusLoad();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getMaxBusLoad <em>Max Bus Load</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Bus Load</em>' attribute.
	 * @see #getMaxBusLoad()
	 * @generated
	 */
	void setMaxBusLoad(double value);

	/**
	 * Returns the value of the '<em><b>Attached Nodes</b></em>' reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Attached Nodes</em>' reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getBus_AttachedNodes()
	 * @model
	 * @generated
	 */
	EList<HwNode> getAttachedNodes();

	/**
	 * Returns the value of the '<em><b>Security Zone</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Security Zone</em>' attribute.
	 * @see #setSecurityZone(String)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getBus_SecurityZone()
	 * @model
	 * @generated
	 */
	String getSecurityZone();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Bus#getSecurityZone <em>Security Zone</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Security Zone</em>' attribute.
	 * @see #getSecurityZone()
	 * @generated
	 */
	void setSecurityZone(String value);
} // Bus
