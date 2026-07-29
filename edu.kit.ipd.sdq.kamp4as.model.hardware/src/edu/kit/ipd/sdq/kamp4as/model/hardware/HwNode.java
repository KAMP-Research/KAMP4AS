/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;

import org.eclipse.emf.common.util.EList;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Hw Node</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode#getPorts <em>Ports</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode#getAsil <em>Asil</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode#getPowerConsumptionWatts <em>Power Consumption Watts</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getHwNode()
 * @model abstract="true"
 * @generated
 */
public interface HwNode extends Entity {

	/**
	 * Returns the value of the '<em><b>Ports</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.hardware.Port}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ports</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getHwNode_Ports()
	 * @model containment="true"
	 * @generated
	 */
	EList<Port> getPorts();

	/**
	 * Returns the value of the '<em><b>Asil</b></em>' attribute.
	 * The literals are from the enumeration {@link edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Asil</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel
	 * @see #setAsil(AsilLevel)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getHwNode_Asil()
	 * @model
	 * @generated
	 */
	AsilLevel getAsil();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode#getAsil <em>Asil</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Asil</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.AsilLevel
	 * @see #getAsil()
	 * @generated
	 */
	void setAsil(AsilLevel value);

	/**
	 * Returns the value of the '<em><b>Power Consumption Watts</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Power Consumption Watts</em>' attribute.
	 * @see #setPowerConsumptionWatts(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getHwNode_PowerConsumptionWatts()
	 * @model
	 * @generated
	 */
	double getPowerConsumptionWatts();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode#getPowerConsumptionWatts <em>Power Consumption Watts</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Power Consumption Watts</em>' attribute.
	 * @see #getPowerConsumptionWatts()
	 * @generated
	 */
	void setPowerConsumptionWatts(double value);
} // HwNode
