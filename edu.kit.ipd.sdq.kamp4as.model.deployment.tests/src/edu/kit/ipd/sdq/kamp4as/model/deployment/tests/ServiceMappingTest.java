/**
 */
package edu.kit.ipd.sdq.kamp4as.model.deployment.tests;

import edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentFactory;
import edu.kit.ipd.sdq.kamp4as.model.deployment.ServiceMapping;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Service Mapping</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class ServiceMappingTest extends TestCase {

	/**
	 * The fixture for this Service Mapping test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ServiceMapping fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(ServiceMappingTest.class);
	}

	/**
	 * Constructs a new Service Mapping test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ServiceMappingTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Service Mapping test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(ServiceMapping fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Service Mapping test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ServiceMapping getFixture() {
		return fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(DeploymentFactory.eINSTANCE.createServiceMapping());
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

} //ServiceMappingTest
