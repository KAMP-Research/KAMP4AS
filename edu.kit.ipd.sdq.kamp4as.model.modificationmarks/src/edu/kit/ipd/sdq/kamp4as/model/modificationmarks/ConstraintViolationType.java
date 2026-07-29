/**
 */
package edu.kit.ipd.sdq.kamp4as.model.modificationmarks;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Constraint Violation Type</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see edu.kit.ipd.sdq.kamp4as.model.modificationmarks.ModificationmarksPackage#getConstraintViolationType()
 * @model
 * @generated
 */
public enum ConstraintViolationType implements Enumerator {
	/**
	 * The '<em><b>NONE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NONE_VALUE
	 * @generated
	 * @ordered
	 */
	NONE(0, "NONE", "NONE"),

	/**
	 * The '<em><b>UNALLOCATED</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #UNALLOCATED_VALUE
	 * @generated
	 * @ordered
	 */
	UNALLOCATED(1, "UNALLOCATED", "UNALLOCATED"),

	/**
	 * The '<em><b>MULTIPLE HOSTS</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MULTIPLE_HOSTS_VALUE
	 * @generated
	 * @ordered
	 */
	MULTIPLE_HOSTS(2, "MULTIPLE_HOSTS", "MULTIPLE_HOSTS"),

	/**
	 * The '<em><b>NO BUS PATH</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NO_BUS_PATH_VALUE
	 * @generated
	 * @ordered
	 */
	NO_BUS_PATH(3, "NO_BUS_PATH", "NO_BUS_PATH"),

	/**
	 * The '<em><b>BUS OVERLOAD</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BUS_OVERLOAD_VALUE
	 * @generated
	 * @ordered
	 */
	BUS_OVERLOAD(4, "BUS_OVERLOAD", "BUS_OVERLOAD"),

	/**
	 * The '<em><b>INSUFFICIENT RESOURCES</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INSUFFICIENT_RESOURCES_VALUE
	 * @generated
	 * @ordered
	 */
	INSUFFICIENT_RESOURCES(5, "INSUFFICIENT_RESOURCES", "INSUFFICIENT_RESOURCES"),

	/**
	 * The '<em><b>ASIL MISMATCH</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ASIL_MISMATCH_VALUE
	 * @generated
	 * @ordered
	 */
	ASIL_MISMATCH(6, "ASIL_MISMATCH", "ASIL_MISMATCH"),

	/**
	 * The '<em><b>POWER OVERLOAD</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #POWER_OVERLOAD_VALUE
	 * @generated
	 * @ordered
	 */
	POWER_OVERLOAD(7, "POWER_OVERLOAD", "POWER_OVERLOAD"), /**
	 * The '<em><b>SECURITY DOWNGRADE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SECURITY_DOWNGRADE_VALUE
	 * @generated
	 * @ordered
	 */
	SECURITY_DOWNGRADE(8, "SECURITY_DOWNGRADE", "SECURITY_DOWNGRADE"), /**
	 * The '<em><b>TIMING VIOLATION</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TIMING_VIOLATION_VALUE
	 * @generated
	 * @ordered
	 */
	TIMING_VIOLATION(9, "TIMING_VIOLATION", "TIMING_VIOLATION");

	/**
	 * The '<em><b>NONE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NONE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int NONE_VALUE = 0;

	/**
	 * The '<em><b>UNALLOCATED</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #UNALLOCATED
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int UNALLOCATED_VALUE = 1;

	/**
	 * The '<em><b>MULTIPLE HOSTS</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MULTIPLE_HOSTS
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int MULTIPLE_HOSTS_VALUE = 2;

	/**
	 * The '<em><b>NO BUS PATH</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NO_BUS_PATH
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int NO_BUS_PATH_VALUE = 3;

	/**
	 * The '<em><b>BUS OVERLOAD</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BUS_OVERLOAD
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int BUS_OVERLOAD_VALUE = 4;

	/**
	 * The '<em><b>INSUFFICIENT RESOURCES</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INSUFFICIENT_RESOURCES
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int INSUFFICIENT_RESOURCES_VALUE = 5;

	/**
	 * The '<em><b>ASIL MISMATCH</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ASIL_MISMATCH
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int ASIL_MISMATCH_VALUE = 6;

	/**
	 * The '<em><b>POWER OVERLOAD</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #POWER_OVERLOAD
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int POWER_OVERLOAD_VALUE = 7;

	/**
	 * The '<em><b>SECURITY DOWNGRADE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SECURITY_DOWNGRADE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SECURITY_DOWNGRADE_VALUE = 8;

	/**
	 * The '<em><b>TIMING VIOLATION</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TIMING_VIOLATION
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int TIMING_VIOLATION_VALUE = 9;

	/**
	 * An array of all the '<em><b>Constraint Violation Type</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final ConstraintViolationType[] VALUES_ARRAY =
		new ConstraintViolationType[] {
			NONE,
			UNALLOCATED,
			MULTIPLE_HOSTS,
			NO_BUS_PATH,
			BUS_OVERLOAD,
			INSUFFICIENT_RESOURCES,
			ASIL_MISMATCH,
			POWER_OVERLOAD,
			SECURITY_DOWNGRADE,
			TIMING_VIOLATION,
		};

	/**
	 * A public read-only list of all the '<em><b>Constraint Violation Type</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<ConstraintViolationType> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Constraint Violation Type</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ConstraintViolationType get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ConstraintViolationType result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Constraint Violation Type</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ConstraintViolationType getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ConstraintViolationType result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Constraint Violation Type</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ConstraintViolationType get(int value) {
		switch (value) {
			case NONE_VALUE: return NONE;
			case UNALLOCATED_VALUE: return UNALLOCATED;
			case MULTIPLE_HOSTS_VALUE: return MULTIPLE_HOSTS;
			case NO_BUS_PATH_VALUE: return NO_BUS_PATH;
			case BUS_OVERLOAD_VALUE: return BUS_OVERLOAD;
			case INSUFFICIENT_RESOURCES_VALUE: return INSUFFICIENT_RESOURCES;
			case ASIL_MISMATCH_VALUE: return ASIL_MISMATCH;
			case POWER_OVERLOAD_VALUE: return POWER_OVERLOAD;
			case SECURITY_DOWNGRADE_VALUE: return SECURITY_DOWNGRADE;
			case TIMING_VIOLATION_VALUE: return TIMING_VIOLATION;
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
	private ConstraintViolationType(int value, String name, String literal) {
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
	
} //ConstraintViolationType
