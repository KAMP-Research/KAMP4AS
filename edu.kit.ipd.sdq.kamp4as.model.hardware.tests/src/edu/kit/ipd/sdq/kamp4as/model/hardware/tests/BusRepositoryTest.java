/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.tests;

import edu.kit.ipd.sdq.kamp4as.model.hardware.BusRepository;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwareFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Bus Repository</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class BusRepositoryTest extends EntityTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(BusRepositoryTest.class);
	}

	/**
	 * Constructs a new Bus Repository test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BusRepositoryTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Bus Repository test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected BusRepository getFixture() {
		return (BusRepository)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(HardwareFactory.eINSTANCE.createBusRepository());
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

} //BusRepositoryTest
