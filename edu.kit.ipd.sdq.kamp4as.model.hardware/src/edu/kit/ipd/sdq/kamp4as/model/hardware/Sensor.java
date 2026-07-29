/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Sensor</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor#getSensorType <em>Sensor Type</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor#getDataRateBitsPerSecond <em>Data Rate Bits Per Second</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSensor()
 * @model
 * @generated
 */
public interface Sensor extends HwNode {

	/**
	 * Returns the value of the '<em><b>Sensor Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sensor Type</em>' attribute.
	 * @see #setSensorType(String)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSensor_SensorType()
	 * @model
	 * @generated
	 */
	String getSensorType();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor#getSensorType <em>Sensor Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Sensor Type</em>' attribute.
	 * @see #getSensorType()
	 * @generated
	 */
	void setSensorType(String value);

	/**
	 * Returns the value of the '<em><b>Data Rate Bits Per Second</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Data Rate Bits Per Second</em>' attribute.
	 * @see #setDataRateBitsPerSecond(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getSensor_DataRateBitsPerSecond()
	 * @model
	 * @generated
	 */
	double getDataRateBitsPerSecond();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.Sensor#getDataRateBitsPerSecond <em>Data Rate Bits Per Second</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Data Rate Bits Per Second</em>' attribute.
	 * @see #getDataRateBitsPerSecond()
	 * @generated
	 */
	void setDataRateBitsPerSecond(double value);
} // Sensor
