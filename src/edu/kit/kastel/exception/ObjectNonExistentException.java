package edu.kit.kastel.exception;
/**
 * this will be thrown when the object is not found in the game.
 * @author uoycg
 */
public class ObjectNonExistentException extends GameException {

    private static final String NOT_FOUND_OBJECT_FORMAT = "ERROR: Object %s does not exist in the game.";
    /**
     * Creates a new object non-existent exception with the specified ERROR message.
     * @param object The object that was not found.
     */
    public ObjectNonExistentException(String object) {
        super(String.format(NOT_FOUND_OBJECT_FORMAT, object));
    }
    
}
