/**
 */
package edu.kit.ipd.sdq.kamp4as.model.deployment.impl;

import edu.kit.ipd.sdq.kamp4as.model.deployment.ASDeployment;
import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentPackage;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping;
import edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping;

import edu.kit.ipd.sdq.kamp4as.model.hardware.impl.EntityImpl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>AS Deployment</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ASDeploymentImpl#getAllocations <em>Allocations</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ASDeploymentImpl#getSignalMappings <em>Signal Mappings</em>}</li>
 *   <li>{@link edu.kit.ipd.sdq.kamp4as.model.deployment.impl.ASDeploymentImpl#getServiceMappings <em>Service Mappings</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ASDeploymentImpl extends EntityImpl implements ASDeployment {
	/**
	 * The cached value of the '{@link #getAllocations() <em>Allocations</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAllocations()
	 * @generated
	 * @ordered
	 */
	protected EList<AllocationEntry> allocations;

	/**
	 * The cached value of the '{@link #getSignalMappings() <em>Signal Mappings</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSignalMappings()
	 * @generated
	 * @ordered
	 */
	protected EList<SignalMapping> signalMappings;

	/**
	 * The cached value of the '{@link #getServiceMappings() <em>Service Mappings</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getServiceMappings()
	 * @generated
	 * @ordered
	 */
	protected EList<ServiceMapping> serviceMappings;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ASDeploymentImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return DeploymentPackage.Literals.AS_DEPLOYMENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<AllocationEntry> getAllocations() {
		if (allocations == null) {
			allocations = new EObjectContainmentEList<AllocationEntry>(AllocationEntry.class, this, DeploymentPackage.AS_DEPLOYMENT__ALLOCATIONS);
		}
		return allocations;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<SignalMapping> getSignalMappings() {
		if (signalMappings == null) {
			signalMappings = new EObjectContainmentEList<SignalMapping>(SignalMapping.class, this, DeploymentPackage.AS_DEPLOYMENT__SIGNAL_MAPPINGS);
		}
		return signalMappings;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ServiceMapping> getServiceMappings() {
		if (serviceMappings == null) {
			serviceMappings = new EObjectContainmentEList<ServiceMapping>(ServiceMapping.class, this, DeploymentPackage.AS_DEPLOYMENT__SERVICE_MAPPINGS);
		}
		return serviceMappings;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case DeploymentPackage.AS_DEPLOYMENT__ALLOCATIONS:
				return ((InternalEList<?>)getAllocations()).basicRemove(otherEnd, msgs);
			case DeploymentPackage.AS_DEPLOYMENT__SIGNAL_MAPPINGS:
				return ((InternalEList<?>)getSignalMappings()).basicRemove(otherEnd, msgs);
			case DeploymentPackage.AS_DEPLOYMENT__SERVICE_MAPPINGS:
				return ((InternalEList<?>)getServiceMappings()).basicRemove(otherEnd, msgs);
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
			case DeploymentPackage.AS_DEPLOYMENT__ALLOCATIONS:
				return getAllocations();
			case DeploymentPackage.AS_DEPLOYMENT__SIGNAL_MAPPINGS:
				return getSignalMappings();
			case DeploymentPackage.AS_DEPLOYMENT__SERVICE_MAPPINGS:
				return getServiceMappings();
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
			case DeploymentPackage.AS_DEPLOYMENT__ALLOCATIONS:
				getAllocations().clear();
				getAllocations().addAll((Collection<? extends AllocationEntry>)newValue);
				return;
			case DeploymentPackage.AS_DEPLOYMENT__SIGNAL_MAPPINGS:
				getSignalMappings().clear();
				getSignalMappings().addAll((Collection<? extends SignalMapping>)newValue);
				return;
			case DeploymentPackage.AS_DEPLOYMENT__SERVICE_MAPPINGS:
				getServiceMappings().clear();
				getServiceMappings().addAll((Collection<? extends ServiceMapping>)newValue);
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
			case DeploymentPackage.AS_DEPLOYMENT__ALLOCATIONS:
				getAllocations().clear();
				return;
			case DeploymentPackage.AS_DEPLOYMENT__SIGNAL_MAPPINGS:
				getSignalMappings().clear();
				return;
			case DeploymentPackage.AS_DEPLOYMENT__SERVICE_MAPPINGS:
				getServiceMappings().clear();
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
			case DeploymentPackage.AS_DEPLOYMENT__ALLOCATIONS:
				return allocations != null && !allocations.isEmpty();
			case DeploymentPackage.AS_DEPLOYMENT__SIGNAL_MAPPINGS:
				return signalMappings != null && !signalMappings.isEmpty();
			case DeploymentPackage.AS_DEPLOYMENT__SERVICE_MAPPINGS:
				return serviceMappings != null && !serviceMappings.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ASDeploymentImpl
