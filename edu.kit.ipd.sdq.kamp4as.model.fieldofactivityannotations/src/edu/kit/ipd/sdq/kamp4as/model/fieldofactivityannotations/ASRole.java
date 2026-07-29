/**
 */
package edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>AS Role</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see edu.kit.ipd.sdq.kamp4as.model.fieldofactivityannotations.FieldofactivityannotationsPackage#getASRole()
 * @model
 * @generated
 */
public enum ASRole implements Enumerator {
	/**
	 * The '<em><b>ECU ENGINEER</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ECU_ENGINEER_VALUE
	 * @generated
	 * @ordered
	 */
	ECU_ENGINEER(0, "ECU_ENGINEER", "ECU_ENGINEER"),

	/**
	 * The '<em><b>BUS ENGINEER</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BUS_ENGINEER_VALUE
	 * @generated
	 * @ordered
	 */
	BUS_ENGINEER(1, "BUS_ENGINEER", "BUS_ENGINEER"),

	/**
	 * The '<em><b>HARNESS ENGINEER</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #HARNESS_ENGINEER_VALUE
	 * @generated
	 * @ordered
	 */
	HARNESS_ENGINEER(2, "HARNESS_ENGINEER", "HARNESS_ENGINEER"),

	/**
	 * The '<em><b>DIAGNOSTIC ENGINEER</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #DIAGNOSTIC_ENGINEER_VALUE
	 * @generated
	 * @ordered
	 */
	DIAGNOSTIC_ENGINEER(3, "DIAGNOSTIC_ENGINEER", "DIAGNOSTIC_ENGINEER"),

	/**
	 * The '<em><b>CALIBRATION ENGINEER</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CALIBRATION_ENGINEER_VALUE
	 * @generated
	 * @ordered
	 */
	CALIBRATION_ENGINEER(4, "CALIBRATION_ENGINEER", "CALIBRATION_ENGINEER"),

	/**
	 * The '<em><b>TEST ENGINEER</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TEST_ENGINEER_VALUE
	 * @generated
	 * @ordered
	 */
	TEST_ENGINEER(5, "TEST_ENGINEER", "TEST_ENGINEER"),

	/**
	 * The '<em><b>SW DEVELOPER</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SW_DEVELOPER_VALUE
	 * @generated
	 * @ordered
	 */
	SW_DEVELOPER(6, "SW_DEVELOPER", "SW_DEVELOPER"),

	/**
	 * The '<em><b>SAFETY ENGINEER</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SAFETY_ENGINEER_VALUE
	 * @generated
	 * @ordered
	 */
	SAFETY_ENGINEER(7, "SAFETY_ENGINEER", "SAFETY_ENGINEER"),

	/**
	 * The '<em><b>POWER ENGINEER</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #POWER_ENGINEER_VALUE
	 * @generated
	 * @ordered
	 */
	POWER_ENGINEER(8, "POWER_ENGINEER", "POWER_ENGINEER"), /**
	 * The '<em><b>SECURITY ENGINEER</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SECURITY_ENGINEER_VALUE
	 * @generated
	 * @ordered
	 */
	SECURITY_ENGINEER(9, "SECURITY_ENGINEER", "SECURITY_ENGINEER"), /**
	 * The '<em><b>SERVICE ARCHITECT</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SERVICE_ARCHITECT_VALUE
	 * @generated
	 * @ordered
	 */
	SERVICE_ARCHITECT(10, "SERVICE_ARCHITECT", "SERVICE_ARCHITECT");

	/**
	 * The '<em><b>ECU ENGINEER</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ECU_ENGINEER
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int ECU_ENGINEER_VALUE = 0;

	/**
	 * The '<em><b>BUS ENGINEER</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BUS_ENGINEER
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int BUS_ENGINEER_VALUE = 1;

	/**
	 * The '<em><b>HARNESS ENGINEER</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #HARNESS_ENGINEER
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int HARNESS_ENGINEER_VALUE = 2;

	/**
	 * The '<em><b>DIAGNOSTIC ENGINEER</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #DIAGNOSTIC_ENGINEER
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int DIAGNOSTIC_ENGINEER_VALUE = 3;

	/**
	 * The '<em><b>CALIBRATION ENGINEER</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CALIBRATION_ENGINEER
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int CALIBRATION_ENGINEER_VALUE = 4;

	/**
	 * The '<em><b>TEST ENGINEER</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TEST_ENGINEER
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int TEST_ENGINEER_VALUE = 5;

	/**
	 * The '<em><b>SW DEVELOPER</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SW_DEVELOPER
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SW_DEVELOPER_VALUE = 6;

	/**
	 * The '<em><b>SAFETY ENGINEER</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SAFETY_ENGINEER
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SAFETY_ENGINEER_VALUE = 7;

	/**
	 * The '<em><b>POWER ENGINEER</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #POWER_ENGINEER
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int POWER_ENGINEER_VALUE = 8;

	/**
	 * The '<em><b>SECURITY ENGINEER</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SECURITY_ENGINEER
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SECURITY_ENGINEER_VALUE = 9;

	/**
	 * The '<em><b>SERVICE ARCHITECT</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SERVICE_ARCHITECT
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SERVICE_ARCHITECT_VALUE = 10;

	/**
	 * An array of all the '<em><b>AS Role</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final ASRole[] VALUES_ARRAY =
		new ASRole[] {
			ECU_ENGINEER,
			BUS_ENGINEER,
			HARNESS_ENGINEER,
			DIAGNOSTIC_ENGINEER,
			CALIBRATION_ENGINEER,
			TEST_ENGINEER,
			SW_DEVELOPER,
			SAFETY_ENGINEER,
			POWER_ENGINEER,
			SECURITY_ENGINEER,
			SERVICE_ARCHITECT,
		};

	/**
	 * A public read-only list of all the '<em><b>AS Role</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<ASRole> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>AS Role</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ASRole get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ASRole result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>AS Role</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ASRole getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ASRole result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>AS Role</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ASRole get(int value) {
		switch (value) {
			case ECU_ENGINEER_VALUE: return ECU_ENGINEER;
			case BUS_ENGINEER_VALUE: return BUS_ENGINEER;
			case HARNESS_ENGINEER_VALUE: return HARNESS_ENGINEER;
			case DIAGNOSTIC_ENGINEER_VALUE: return DIAGNOSTIC_ENGINEER;
			case CALIBRATION_ENGINEER_VALUE: return CALIBRATION_ENGINEER;
			case TEST_ENGINEER_VALUE: return TEST_ENGINEER;
			case SW_DEVELOPER_VALUE: return SW_DEVELOPER;
			case SAFETY_ENGINEER_VALUE: return SAFETY_ENGINEER;
			case POWER_ENGINEER_VALUE: return POWER_ENGINEER;
			case SECURITY_ENGINEER_VALUE: return SECURITY_ENGINEER;
			case SERVICE_ARCHITECT_VALUE: return SERVICE_ARCHITECT;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private ASRole(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
	  return value;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
	  return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLiteral() {
	  return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}
	
} //ASRole
