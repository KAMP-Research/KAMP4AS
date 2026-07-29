/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.tests;

import edu.kit.ipd.sdq.kamp4as.model.hardware.AutomotiveEthernetBus;
import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwareFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Automotive Ethernet Bus</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class AutomotiveEthernetBusTest extends BusTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(AutomotiveEthernetBusTest.class);
	}

	/**
	 * Constructs a new Automotive Ethernet Bus test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AutomotiveEthernetBusTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Automotive Ethernet Bus test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected AutomotiveEthernetBus getFixture() {
		return (AutomotiveEthernetBus)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(HardwareFactory.eINSTANCE.createAutomotiveEthernetBus());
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

} //AutomotiveEthernetBusTest
