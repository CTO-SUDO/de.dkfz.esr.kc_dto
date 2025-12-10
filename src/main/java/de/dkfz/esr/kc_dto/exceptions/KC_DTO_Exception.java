package de.dkfz.esr.kc_dto.exceptions;

/**
 * Exception class for Knowledge Connector DTO operations.
 * <p>
 * This exception is thrown when errors occur during DTO operations
 * such as serialization, deserialization, or data validation.
 *
 * @author CTO SUDO
 */
public class KC_DTO_Exception extends Exception {

	/**
	 * Serial version UID for serialization compatibility.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Constructs a new KC_DTO_Exception with a default message.
	 */
	public KC_DTO_Exception() {
		super("KC DTO Exception thrown");
	}

	/**
	 * Constructs a new KC_DTO_Exception with the specified message.
	 *
	 * @param message the detail message
	 */
	public KC_DTO_Exception(String message) {
		super(message);
	}

	/**
	 * Constructs a new KC_DTO_Exception with the specified cause.
	 *
	 * @param cause the underlying cause for this exception
	 */
	public KC_DTO_Exception(Throwable cause) {
		super(cause);
	}

	/**
	 * Constructs a new KC_DTO_Exception with the specified message and cause.
	 *
	 * @param message the detail message
	 * @param cause   the underlying cause for this exception
	 */
	public KC_DTO_Exception(String message, Throwable cause) {
		super(message, cause);
	}
}
