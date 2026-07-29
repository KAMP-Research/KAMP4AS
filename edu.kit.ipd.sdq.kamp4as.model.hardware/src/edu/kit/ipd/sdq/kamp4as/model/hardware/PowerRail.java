/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;

import org.eclipse.emf.common.util.EList;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Power Rail</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getVoltage <em>Voltage</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getMaxPowerWatts <em>Max Power Watts</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getFuseRatingAmps <em>Fuse Rating Amps</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getSuppliedNodes <em>Supplied Nodes</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getPowerRail()
 * @model
 * @generated
 */
public interface PowerRail extends Entity {

	/**
	 * Returns the value of the '<em><b>Voltage</b></em>' attribute.
	 * The default value is <code>"12.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Voltage</em>' attribute.
	 * @see #setVoltage(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getPowerRail_Voltage()
	 * @model default="12.0"
	 * @generated
	 */
	double getVoltage();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getVoltage <em>Voltage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Voltage</em>' attribute.
	 * @see #getVoltage()
	 * @generated
	 */
	void setVoltage(double value);

	/**
	 * Returns the value of the '<em><b>Max Power Watts</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Power Watts</em>' attribute.
	 * @see #setMaxPowerWatts(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getPowerRail_MaxPowerWatts()
	 * @model
	 * @generated
	 */
	double getMaxPowerWatts();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getMaxPowerWatts <em>Max Power Watts</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Power Watts</em>' attribute.
	 * @see #getMaxPowerWatts()
	 * @generated
	 */
	void setMaxPowerWatts(double value);

	/**
	 * Returns the value of the '<em><b>Fuse Rating Amps</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Fuse Rating Amps</em>' attribute.
	 * @see #setFuseRatingAmps(double)
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getPowerRail_FuseRatingAmps()
	 * @model
	 * @generated
	 */
	double getFuseRatingAmps();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail#getFuseRatingAmps <em>Fuse Rating Amps</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Fuse Rating Amps</em>' attribute.
	 * @see #getFuseRatingAmps()
	 * @generated
	 */
	void setFuseRatingAmps(double value);

	/**
	 * Returns the value of the '<em><b>Supplied Nodes</b></em>' reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.hardware.HwNode}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Supplied Nodes</em>' reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getPowerRail_SuppliedNodes()
	 * @model
	 * @generated
	 */
	EList<HwNode> getSuppliedNodes();
} // PowerRail
