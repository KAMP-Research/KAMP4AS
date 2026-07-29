/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.tests;

import edu.kit.ipd.sdq.kamp4as.model.hardware.CanFdBus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwareFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Can Fd Bus</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class CanFdBusTest extends BusTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(CanFdBusTest.class);
	}

	/**
	 * Constructs a new Can Fd Bus test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CanFdBusTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Can Fd Bus test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected CanFdBus getFixture() {
		return (CanFdBus)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(HardwareFactory.eINSTANCE.createCanFdBus());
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

} //CanFdBusTest
