/**
 */
package edu.kit.ipd.sdq.kamp4as.model.deployment.tests;

import edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentFactory;
import edu.kit.ipd.sdq.kamp4as.model.deployment.SignalMapping;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Signal Mapping</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class SignalMappingTest extends TestCase {

	/**
	 * The fixture for this Signal Mapping test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SignalMapping fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(SignalMappingTest.class);
	}

	/**
	 * Constructs a new Signal Mapping test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SignalMappingTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Signal Mapping test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(SignalMapping fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Signal Mapping test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SignalMapping getFixture() {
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
		setFixture(DeploymentFactory.eINSTANCE.createSignalMapping());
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

} //SignalMappingTest
