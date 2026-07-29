/**
 */
package edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.provider;


import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsFactory;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage;

import edu.kit.ipd.sdq.kamp4as.model.hardware.provider.EntityItemProvider;

import java.util.Collection;
import java.util.List;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EStructuralFeature;

import org.eclipse.emf.edit.provider.ComposeableAdapterFactory;
import org.eclipse.emf.edit.provider.IItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ViewerNotification;

/**
 * This is the item provider adapter for a {@link edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ElementActivityAnnotation} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class ElementActivityAnnotationItemProvider extends EntityItemProvider {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ElementActivityAnnotationItemProvider(AdapterFactory adapterFactory) {
		super(adapterFactory);
	}

	/**
	 * This returns the property descriptors for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public List<IItemPropertyDescriptor> getPropertyDescriptors(Object object) {
		if (itemPropertyDescriptors == null) {
			super.getPropertyDescriptors(object);

			addAnnotatedElementPropertyDescriptor(object);
		}
		return itemPropertyDescriptors;
	}

	/**
	 * This adds a property descriptor for the Annotated Element feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addAnnotatedElementPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add
			(createItemPropertyDescriptor
				(((ComposeableAdapterFactory)adapterFactory).getRootAdapterFactory(),
				 getResourceLocator(),
				 getString("_UI_ElementActivityAnnotation_annotatedElement_feature"),
				 getString("_UI_PropertyDescriptor_description", "_UI_ElementActivityAnnotation_annotatedElement_feature", "_UI_ElementActivityAnnotation_type"),
				 FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ANNOTATED_ELEMENT,
				 true,
				 false,
				 true,
				 null,
				 null,
				 null));
	}

	/**
	 * This specifies how to implement {@link #getChildren} and is used to deduce an appropriate feature for an
	 * {@link org.eclipse.emf.edit.command.AddCommand}, {@link org.eclipse.emf.edit.command.RemoveCommand} or
	 * {@link org.eclipse.emf.edit.command.MoveCommand} in {@link #createCommand}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Collection<? extends EStructuralFeature> getChildrenFeatures(Object object) {
		if (childrenFeatures == null) {
			super.getChildrenFeatures(object);
			childrenFeatures.add(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS);
		}
		return childrenFeatures;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EStructuralFeature getChildFeature(Object object, Object child) {
		// Check the type of the specified child object and return the proper feature to use for
		// adding (see {@link AddCommand}) it as a child.

		return super.getChildFeature(object, child);
	}

	/**
	 * This returns ElementActivityAnnotation.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage("full/obj16/ElementActivityAnnotation"));
	}

	/**
	 * This returns the label text for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getText(Object object) {
		String label = ((ElementActivityAnnotation)object).getId();
		return label == null || label.length() == 0 ?
			getString("_UI_ElementActivityAnnotation_type") :
			getString("_UI_ElementActivityAnnotation_type") + " " + label;
	}


	/**
	 * This handles model notifications by calling {@link #updateChildren} to update any cached
	 * children and by creating a viewer notification, which it passes to {@link #fireNotifyChanged}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void notifyChanged(Notification notification) {
		updateChildren(notification);

		switch (notification.getFeatureID(ElementActivityAnnotation.class)) {
			case FieldofactivityannotationsPackage.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS:
				fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), true, false));
				return;
		}
		super.notifyChanged(notification);
	}

	/**
	 * This adds {@link org.eclipse.emf.edit.command.CommandParameter}s describing the children
	 * that can be created under this object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected void collectNewChildDescriptors(Collection<Object> newChildDescriptors, Object object) {
		super.collectNewChildDescriptors(newChildDescriptors, object);

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createFlashImage()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createBusMatrix()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createGatewayConfig()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createHarnessDrawing()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createDiagnosticSpec()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createCalibration()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createResidualBusSimulation()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createHilSetup()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createTestCase()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createPowerDistributionSchematic()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createSafetyCase()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createSecurityCase()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createKeyMaterial()));

		newChildDescriptors.add
			(createChildParameter
				(FieldofactivityannotationsPackage.Literals.ELEMENT_ACTIVITY_ANNOTATION__ARTIFACTS,
				 FieldofactivityannotationsFactory.eINSTANCE.createServiceInterfaceDescription()));
	}

	/**
	 * Return the resource locator for this item provider's resources.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		return ASFieldOfActivityAnnotationsEditPlugin.INSTANCE;
	}

}
