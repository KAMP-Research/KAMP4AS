/**
 */
package edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Entity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Activity Artifact</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact#getResponsibleRole <em>Responsible Role</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact#getToolChain <em>Tool Chain</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage#getActivityArtifact()
 * @model abstract="true"
 * @generated
 */
public interface ActivityArtifact extends Entity {

	/**
	 * Returns the value of the '<em><b>Responsible Role</b></em>' attribute.
	 * The literals are from the enumeration {@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASRole}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Responsible Role</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASRole
	 * @see #setResponsibleRole(ASRole)
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage#getActivityArtifact_ResponsibleRole()
	 * @model
	 * @generated
	 */
	ASRole getResponsibleRole();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact#getResponsibleRole <em>Responsible Role</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Responsible Role</em>' attribute.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASRole
	 * @see #getResponsibleRole()
	 * @generated
	 */
	void setResponsibleRole(ASRole value);

	/**
	 * Returns the value of the '<em><b>Tool Chain</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Tool Chain</em>' attribute.
	 * @see #setToolChain(String)
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage#getActivityArtifact_ToolChain()
	 * @model
	 * @generated
	 */
	String getToolChain();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact#getToolChain <em>Tool Chain</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Tool Chain</em>' attribute.
	 * @see #getToolChain()
	 * @generated
	 */
	void setToolChain(String value);
} // ActivityArtifact
