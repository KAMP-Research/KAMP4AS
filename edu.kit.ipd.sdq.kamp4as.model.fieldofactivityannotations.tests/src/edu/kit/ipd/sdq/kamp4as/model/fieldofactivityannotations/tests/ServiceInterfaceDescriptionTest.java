/**
 */
package edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.tests;

import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsFactory;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.ServiceInterfaceDescription;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Service Interface Description</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class ServiceInterfaceDescriptionTest extends ActivityArtifactTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(ServiceInterfaceDescriptionTest.class);
	}

	/**
	 * Constructs a new Service Interface Description test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ServiceInterfaceDescriptionTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Service Interface Description test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected ServiceInterfaceDescription getFixture() {
		return (ServiceInterfaceDescription)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(FieldofactivityannotationsFactory.eINSTANCE.createServiceInterfaceDescription());
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#tearDown()
	 * @generated
	 */
	@Override
	protected void tearDown() throws Exception {
		setFixture(null);
	}

} //ServiceInterfaceDescriptionTest
