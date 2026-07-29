/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.tests;

import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwareFactory;
import edu.kit.ipd.sdq.kamp4as.model.hardware.PowerRepository;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Power Repository</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class PowerRepositoryTest extends EntityTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(PowerRepositoryTest.class);
	}

	/**
	 * Constructs a new Power Repository test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PowerRepositoryTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Power Repository test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected PowerRepository getFixture() {
		return (PowerRepository)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(HardwareFactory.eINSTANCE.createPowerRepository());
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

} //PowerRepositoryTest
