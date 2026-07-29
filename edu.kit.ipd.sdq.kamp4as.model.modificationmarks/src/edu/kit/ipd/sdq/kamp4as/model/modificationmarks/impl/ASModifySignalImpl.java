/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl;

import edu.kit.ipd.sdq.kamp.model.modificationmarks.impl.AbstractModificationImpl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.Signal;

import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ASModifySignal;
import edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AS Modify Signal</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySignalImpl#isSemanticChange <em>Semantic Change</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySignalImpl#isNeedsMatrixRegeneration <em>Needs Matrix Regeneration</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySignalImpl#isTimingChange <em>Timing Change</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySignalImpl#isNeedsSecurityReassessment <em>Needs Security Reassessment</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.modificationmarks.impl.ASModifySignalImpl#isDeadlineViolated <em>Deadline Violated</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ASModifySignalImpl extends AbstractModificationImpl<Signal, EObject> implements ASModifySignal {
	/**
	 * The default value of the '{@link #isSemanticChange() <em>Semantic Change</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isSemanticChange()
	 * @generated
	 * @ordered
	 */
	protected static final boolean SEMANTIC_CHANGE_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isSemanticChange() <em>Semantic Change</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isSemanticChange()
	 * @generated
	 * @ordered
	 */
	protected boolean semanticChange = SEMANTIC_CHANGE_EDEFAULT;

	/**
	 * The default value of the '{@link #isNeedsMatrixRegeneration() <em>Needs Matrix Regeneration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsMatrixRegeneration()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NEEDS_MATRIX_REGENERATION_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNeedsMatrixRegeneration() <em>Needs Matrix Regeneration</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsMatrixRegeneration()
	 * @generated
	 * @ordered
	 */
	protected boolean needsMatrixRegeneration = NEEDS_MATRIX_REGENERATION_EDEFAULT;

	/**
	 * The default value of the '{@link #isTimingChange() <em>Timing Change</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isTimingChange()
	 * @generated
	 * @ordered
	 */
	protected static final boolean TIMING_CHANGE_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isTimingChange() <em>Timing Change</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isTimingChange()
	 * @generated
	 * @ordered
	 */
	protected boolean timingChange = TIMING_CHANGE_EDEFAULT;

	/**
	 * The default value of the '{@link #isNeedsSecurityReassessment() <em>Needs Security Reassessment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsSecurityReassessment()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NEEDS_SECURITY_REASSESSMENT_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNeedsSecurityReassessment() <em>Needs Security Reassessment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNeedsSecurityReassessment()
	 * @generated
	 * @ordered
	 */
	protected boolean needsSecurityReassessment = NEEDS_SECURITY_REASSESSMENT_EDEFAULT;

	/**
	 * The default value of the '{@link #isDeadlineViolated() <em>Deadline Violated</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isDeadlineViolated()
	 * @generated
	 * @ordered
	 */
	protected static final boolean DEADLINE_VIOLATED_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isDeadlineViolated() <em>Deadline Violated</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isDeadlineViolated()
	 * @generated
	 * @ordered
	 */
	protected boolean deadlineViolated = DEADLINE_VIOLATED_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ASModifySignalImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ModificationmarksPackage.Literals.AS_MODIFY_SIGNAL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * This is specialized for the more specific type known in this context.
	 * @generated
	 */
	@Override
	public void setAffectedElement(Signal newAffectedElement) {
		super.setAffectedElement(newAffectedElement);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isSemanticChange() {
		return semanticChange;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSemanticChange(boolean newSemanticChange) {
		boolean oldSemanticChange = semanticChange;
		semanticChange = newSemanticChange;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_SIGNAL__SEMANTIC_CHANGE, oldSemanticChange, semanticChange));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNeedsMatrixRegeneration() {
		return needsMatrixRegeneration;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNeedsMatrixRegeneration(boolean newNeedsMatrixRegeneration) {
		boolean oldNeedsMatrixRegeneration = needsMatrixRegeneration;
		needsMatrixRegeneration = newNeedsMatrixRegeneration;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_SIGNAL__NEEDS_MATRIX_REGENERATION, oldNeedsMatrixRegeneration, needsMatrixRegeneration));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isTimingChange() {
		return timingChange;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTimingChange(boolean newTimingChange) {
		boolean oldTimingChange = timingChange;
		timingChange = newTimingChange;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_SIGNAL__TIMING_CHANGE, oldTimingChange, timingChange));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNeedsSecurityReassessment() {
		return needsSecurityReassessment;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNeedsSecurityReassessment(boolean newNeedsSecurityReassessment) {
		boolean oldNeedsSecurityReassessment = needsSecurityReassessment;
		needsSecurityReassessment = newNeedsSecurityReassessment;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_SIGNAL__NEEDS_SECURITY_REASSESSMENT, oldNeedsSecurityReassessment, needsSecurityReassessment));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isDeadlineViolated() {
		return deadlineViolated;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDeadlineViolated(boolean newDeadlineViolated) {
		boolean oldDeadlineViolated = deadlineViolated;
		deadlineViolated = newDeadlineViolated;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ModificationmarksPackage.AS_MODIFY_SIGNAL__DEADLINE_VIOLATED, oldDeadlineViolated, deadlineViolated));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__SEMANTIC_CHANGE:
				return isSemanticChange();
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__NEEDS_MATRIX_REGENERATION:
				return isNeedsMatrixRegeneration();
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__TIMING_CHANGE:
				return isTimingChange();
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__NEEDS_SECURITY_REASSESSMENT:
				return isNeedsSecurityReassessment();
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__DEADLINE_VIOLATED:
				return isDeadlineViolated();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__SEMANTIC_CHANGE:
				setSemanticChange((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__NEEDS_MATRIX_REGENERATION:
				setNeedsMatrixRegeneration((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__TIMING_CHANGE:
				setTimingChange((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__NEEDS_SECURITY_REASSESSMENT:
				setNeedsSecurityReassessment((Boolean)newValue);
				return;
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__DEADLINE_VIOLATED:
				setDeadlineViolated((Boolean)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__SEMANTIC_CHANGE:
				setSemanticChange(SEMANTIC_CHANGE_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__NEEDS_MATRIX_REGENERATION:
				setNeedsMatrixRegeneration(NEEDS_MATRIX_REGENERATION_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__TIMING_CHANGE:
				setTimingChange(TIMING_CHANGE_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__NEEDS_SECURITY_REASSESSMENT:
				setNeedsSecurityReassessment(NEEDS_SECURITY_REASSESSMENT_EDEFAULT);
				return;
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__DEADLINE_VIOLATED:
				setDeadlineViolated(DEADLINE_VIOLATED_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__SEMANTIC_CHANGE:
				return semanticChange != SEMANTIC_CHANGE_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__NEEDS_MATRIX_REGENERATION:
				return needsMatrixRegeneration != NEEDS_MATRIX_REGENERATION_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__TIMING_CHANGE:
				return timingChange != TIMING_CHANGE_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__NEEDS_SECURITY_REASSESSMENT:
				return needsSecurityReassessment != NEEDS_SECURITY_REASSESSMENT_EDEFAULT;
			case ModificationmarksPackage.AS_MODIFY_SIGNAL__DEADLINE_VIOLATED:
				return deadlineViolated != DEADLINE_VIOLATED_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (semanticChange: ");
		result.append(semanticChange);
		result.append(", needsMatrixRegeneration: ");
		result.append(needsMatrixRegeneration);
		result.append(", timingChange: ");
		result.append(timingChange);
		result.append(", needsSecurityReassessment: ");
		result.append(needsSecurityReassessment);
		result.append(", deadlineViolated: ");
		result.append(deadlineViolated);
		result.append(')');
		return result.toString();
	}

} //ASModifySignalImpl
