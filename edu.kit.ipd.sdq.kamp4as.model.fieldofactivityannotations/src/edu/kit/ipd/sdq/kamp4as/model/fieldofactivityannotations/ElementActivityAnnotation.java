/**
 */
package edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Entity;
import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Element Activity Annotation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation#getAnnotatedElement <em>Annotated Element</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation#getArtifacts <em>Artifacts</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage#getElementActivityAnnotation()
 * @model
 * @generated
 */
public interface ElementActivityAnnotation extends Entity {

	/**
	 * Returns the value of the '<em><b>Annotated Element</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Annotated Element</em>' reference.
	 * @see #setAnnotatedElement(Entity)
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage#getElementActivityAnnotation_AnnotatedElement()
	 * @model required="true"
	 * @generated
	 */
	Entity getAnnotatedElement();

	/**
	 * Sets the value of the '{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation#getAnnotatedElement <em>Annotated Element</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Annotated Element</em>' reference.
	 * @see #getAnnotatedElement()
	 * @generated
	 */
	void setAnnotatedElement(Entity value);

	/**
	 * Returns the value of the '<em><b>Artifacts</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ActivityArtifact}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Artifacts</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage#getElementActivityAnnotation_Artifacts()
	 * @model containment="true"
	 * @generated
	 */
	EList<ActivityArtifact> getArtifacts();
} // ElementActivityAnnotation
