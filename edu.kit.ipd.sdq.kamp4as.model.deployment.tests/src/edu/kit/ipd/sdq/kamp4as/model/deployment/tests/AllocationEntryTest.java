/**
 */
package edu.kit.ipd.sdq.kamp4as.model.deployment.tests;

import edu.kit.ipd.sdq.kamp4as.model.deployment.AllocationEntry;
import edu.kit.ipd.sdq.kamp4as.model.deployment.DeploymentFactory;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Allocation Entry</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class AllocationEntryTest extends TestCase {

	/**
	 * The fixture for this Allocation Entry test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AllocationEntry fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(AllocationEntryTest.class);
	}

	/**
	 * Constructs a new Allocation Entry test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AllocationEntryTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Allocation Entry test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(AllocationEntry fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Allocation Entry test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AllocationEntry getFixture() {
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
		setFixture(DeploymentFactory.eINSTANCE.createAllocationEntry());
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

} //AllocationEntryTest
