package edu.kit.kastel.exception;
/**
 * Implements an exception for invalid command arguments.
 * @author uoycg
 */
public class InvalidCommandArgumentException extends GameException {
    /**
     * Creates a new invalid command argument exception with the specified error message.
     * @param message Error message of the exception.
     */
    public InvalidCommandArgumentException(String message) {
        super(message);
    }
}