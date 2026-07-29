/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>ECU</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ECU#getCpuCapacity <em>Cpu Capacity</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ECU#getMemoryCapacity <em>Memory Capacity</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getECU()
 * @model
 * @generated
 */
public interface ECU extends HwNode {

	/**
	 * Returns the value of the '<em><b>Cpu Capacity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cpu Capacity</em>' attribute.
	 * @see #setCpuCapacity(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getECU_CpuCapacity()
	 * @model
	 * @generated
	 */
	double getCpuCapacity();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ECU#getCpuCapacity <em>Cpu Capacity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cpu Capacity</em>' attribute.
	 * @see #getCpuCapacity()
	 * @generated
	 */
	void setCpuCapacity(double value);

	/**
	 * Returns the value of the '<em><b>Memory Capacity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Memory Capacity</em>' attribute.
	 * @see #setMemoryCapacity(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getECU_MemoryCapacity()
	 * @model
	 * @generated
	 */
	double getMemoryCapacity();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.ECU#getMemoryCapacity <em>Memory Capacity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Memory Capacity</em>' attribute.
	 * @see #getMemoryCapacity()
	 * @generated
	 */
	void setMemoryCapacity(double value);
} // ECU
