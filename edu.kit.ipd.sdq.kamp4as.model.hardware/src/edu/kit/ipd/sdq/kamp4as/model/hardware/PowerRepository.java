/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware;

import org.eclipse.emf.common.util.EList;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Power Repository</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRepository#getRails <em>Rails</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getPowerRepository()
 * @model
 * @generated
 */
public interface PowerRepository extends Entity {

	/**
	 * Returns the value of the '<em><b>Rails</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Rails</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage#getPowerRepository_Rails()
	 * @model containment="true"
	 * @generated
	 */
	EList<PowerRail> getRails();
} // PowerRepository
