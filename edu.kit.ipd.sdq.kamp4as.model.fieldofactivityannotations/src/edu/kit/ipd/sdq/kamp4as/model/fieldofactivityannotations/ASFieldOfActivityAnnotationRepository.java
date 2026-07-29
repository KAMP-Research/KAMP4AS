/**
 */
package edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Entity;
import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>AS Field Of Activity Annotation Repository</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ASFieldOfActivityAnnotationRepository#getAnnotations <em>Annotations</em>}</li>
 * </ul>
 *
 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage#getASFieldOfActivityAnnotationRepository()
 * @model
 * @generated
 */
public interface ASFieldOfActivityAnnotationRepository extends Entity {

	/**
	 * Returns the value of the '<em><b>Annotations</b></em>' containment reference list.
	 * The list contents are of type {@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Annotations</em>' containment reference list.
	 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage#getASFieldOfActivityAnnotationRepository_Annotations()
	 * @model containment="true"
	 * @generated
	 */
	EList<ElementActivityAnnotation> getAnnotations();
} // ASFieldOfActivityAnnotationRepository
