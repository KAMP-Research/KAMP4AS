/**
 */
package edu.kit.ipd.sdq.kamp4as.model.hardware.tests;

import edu.kit.ipd.sdq.kamp4as.model.hardware.HardwareFactory;
import edu.kit.ipd.sdq.kamp4as.model.hardware.NodeRepository;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Node Repository</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class NodeRepositoryTest extends EntityTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(NodeRepositoryTest.class);
	}

	/**
	 * Constructs a new Node Repository test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NodeRepositoryTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Node Repository test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected NodeRepository getFixture() {
		return (NodeRepository)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(HardwareFactory.eINSTANCE.createNodeRepository());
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

} //NodeRepositoryTest
