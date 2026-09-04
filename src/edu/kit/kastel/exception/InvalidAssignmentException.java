
package edu.kit.kastel.exception;
/**
 * This implements an exception for invalid assigments in the game.
 * @author uoycg
 */
public class InvalidAssignmentException extends GameException {

    private static final String INVALID_ASSIGNMENT_FORMAT = "ERROR: Invalid assignment %s := %s.";
    /**
     * Creates a new invalid assignment exception with the specified error message.
     * @param source The source object of the invalid assignment.
     * @param target The target object of the invalid assignment.
     */
    public InvalidAssignmentException(String source, String target) {
        super(String.format(INVALID_ASSIGNMENT_FORMAT, source, target));
    }
}