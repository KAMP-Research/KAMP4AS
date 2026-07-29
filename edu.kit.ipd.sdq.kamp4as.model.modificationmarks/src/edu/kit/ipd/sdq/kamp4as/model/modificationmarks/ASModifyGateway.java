/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Gateway;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Modify Gateway</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyGateway#isNeedsRoutingUpdate <em>Needs Routing Update</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyGateway()
 * @model
 * @generated
 */
public interface ASModifyGateway extends AbstractModification<Gateway, EObject> {
	/**
	 * Returns the value of the '<em><b>Needs Routing Update</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Routing Update</em>' attribute.
	 * @see #setNeedsRoutingUpdate(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyGateway_NeedsRoutingUpdate()
	 * @model
	 * @generated
	 */
	boolean isNeedsRoutingUpdate();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyGateway#isNeedsRoutingUpdate <em>Needs Routing Update</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Routing Update</em>' attribute.
	 * @see #isNeedsRoutingUpdate()
	 * @generated
	 */
	void setNeedsRoutingUpdate(boolean value);

} // ASModifyGateway
