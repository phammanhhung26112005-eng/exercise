package edu.kit.kastel.exception;
/**
 * This implements a general exception for the game and Act as host for all other exceptions.
 * @author uoycg
 */
public class GameException extends Exception {
    /**
     * Creates a new game exception with the specified error message.
     * @param message Error message of the exception.
     */
    public GameException(String message) {
        super(message);
    }
}
