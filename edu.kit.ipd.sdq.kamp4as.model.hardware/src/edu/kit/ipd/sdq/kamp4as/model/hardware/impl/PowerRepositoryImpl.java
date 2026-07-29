/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.impl;

import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwarePackage;
import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRail;
import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRepository;

import java.util.Collection;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Power Repository</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.hardware.impl.PowerRepositoryImpl#getRails <em>Rails</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PowerRepositoryImpl extends EntityImpl implements PowerRepository {
	/**
	 * The cached value of the '{@link #getRails() <em>Rails</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRails()
	 * @generated
	 * @ordered
	 */
	protected EList<PowerRail> rails;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PowerRepositoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return HardwarePackage.Literals.POWER_REPOSITORY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<PowerRail> getRails() {
		if (rails == null) {
			rails = new EObjectContainmentEList<PowerRail>(PowerRail.class, this, HardwarePackage.POWER_REPOSITORY__RAILS);
		}
		return rails;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case HardwarePackage.POWER_REPOSITORY__RAILS:
				return ((InternalEList<?>)getRails()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case HardwarePackage.POWER_REPOSITORY__RAILS:
				return getRails();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case HardwarePackage.POWER_REPOSITORY__RAILS:
				getRails().clear();
				getRails().addAll((Collection<? extends PowerRail>)newValue);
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
			case HardwarePackage.POWER_REPOSITORY__RAILS:
				getRails().clear();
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
			case HardwarePackage.POWER_REPOSITORY__RAILS:
				return rails != null && !rails.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //PowerRepositoryImpl
