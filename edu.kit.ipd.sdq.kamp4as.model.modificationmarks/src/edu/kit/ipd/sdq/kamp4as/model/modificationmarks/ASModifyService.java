/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.AbstractModification;

import edu.kit.ipd.sdq.kamp4as.model.hardware.ServiceInterface;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Modify Service</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService#isInterfaceChange <em>Interface Change</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService#isNeedsRedeployment <em>Needs Redeployment</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService#isNeedsServiceMatrixRegeneration <em>Needs Service Matrix Regeneration</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyService()
 * @model
 * @generated
 */
public interface ASModifyService extends AbstractModification<ServiceInterface, EObject> {
	/**
	 * Returns the value of the '<em><b>Interface Change</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Interface Change</em>' attribute.
	 * @see #setInterfaceChange(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyService_InterfaceChange()
	 * @model
	 * @generated
	 */
	boolean isInterfaceChange();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService#isInterfaceChange <em>Interface Change</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Interface Change</em>' attribute.
	 * @see #isInterfaceChange()
	 * @generated
	 */
	void setInterfaceChange(boolean value);

	/**
	 * Returns the value of the '<em><b>Needs Redeployment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Redeployment</em>' attribute.
	 * @see #setNeedsRedeployment(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyService_NeedsRedeployment()
	 * @model
	 * @generated
	 */
	boolean isNeedsRedeployment();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService#isNeedsRedeployment <em>Needs Redeployment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Redeployment</em>' attribute.
	 * @see #isNeedsRedeployment()
	 * @generated
	 */
	void setNeedsRedeployment(boolean value);

	/**
	 * Returns the value of the '<em><b>Needs Service Matrix Regeneration</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Needs Service Matrix Regeneration</em>' attribute.
	 * @see #setNeedsServiceMatrixRegeneration(boolean)
	 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getASModifyService_NeedsServiceMatrixRegeneration()
	 * @model
	 * @generated
	 */
	boolean isNeedsServiceMatrixRegeneration();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifyService#isNeedsServiceMatrixRegeneration <em>Needs Service Matrix Regeneration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Needs Service Matrix Regeneration</em>' attribute.
	 * @see #isNeedsServiceMatrixRegeneration()
	 * @generated
	 */
	void setNeedsServiceMatrixRegeneration(boolean value);

} // ASModifyService
