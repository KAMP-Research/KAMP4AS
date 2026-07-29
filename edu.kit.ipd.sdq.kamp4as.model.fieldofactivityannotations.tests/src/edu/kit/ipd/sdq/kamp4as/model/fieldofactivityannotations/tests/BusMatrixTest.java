/**
 */
package edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.tests;

import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.BusMatrix;
import edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Bus Matrix</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class BusMatrixTest extends ActivityArtifactTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(BusMatrixTest.class);
	}

	/**
	 * Constructs a new Bus Matrix test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BusMatrixTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Bus Matrix test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected BusMatrix getFixture() {
		return (BusMatrix)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(FieldofactivityannotationsFactory.eINSTANCE.createBusMatrix());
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

} //BusMatrixTest
