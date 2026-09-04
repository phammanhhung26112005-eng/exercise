package edu.kit.kastel.commands;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.exception.ObjectNonExistentException;
/**
 * Abstract base class for all game commands and validatoin helpers.
 * @author uoycg 
 */
public abstract class Command {
    private static final String INVALID_FORMAT_MESSAGE = "ERROR: Invalid arguments format.";
    /**
     * this is command handler.
     */
    protected final CommandHandler cmHandler;
    /**
     * this is current board game.
     */
    protected final Board board;

    private final String commandName;
    private final String commandRegex;
    /**
     * Creates new command.
     * @param commandName command name
     * @param commandRegex regular expression to match input against
     * @param cmHandler handler instance
     * @param board board instance
     */
    protected Command(String commandName, String commandRegex, CommandHandler cmHandler, Board board) {
        this.commandName = commandName;
        this.commandRegex = commandRegex;
        this.cmHandler = cmHandler;
        this.board = board;
    }
    /**
     * Gets command name.
     * @return the command name
     */
    public final String getCommandName() {
        return this.commandName;
    }
    /**
     * get regular expression used to validate and match command input.
     * @return command regex pattern
     */
    public final String getCommandRegex() {
        return this.commandRegex;
    }
    /**
     * Executes the command with given parsed arguments.
     * @param commandArguments arguments parsed from the console input
     * @throws InvalidCommandArgumentException if the arguments do not match required types of formats
     */
    public abstract void execute(String[] commandArguments) throws InvalidCommandArgumentException;
    /**
     * Validates and parses an integer argument.
     * @param value the string containing the number value
     * @return the parsed integer value
     * @throws InvalidCommandArgumentException if the input is not a valid integer
     */
    protected final int validateInteger(String value) throws InvalidCommandArgumentException {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException _) {
            throw new InvalidCommandArgumentException(INVALID_FORMAT_MESSAGE);
        }
    }
    /**
     * Validates a name string ensuring it contains only ASCII letters, numbers, hypens and no spaces.
     * @param name name to validate
     * @throws InvalidCommandArgumentException if the name contains invalid charactes or null
     */
    protected final void validateName(String name) throws InvalidCommandArgumentException {
        if (name == null || !name.matches("^[a-zA-Z0-9-]+$")) {
            throw new InvalidCommandArgumentException(INVALID_FORMAT_MESSAGE);
        }
    }
    /**
     * Validates whether a fighter exixsts.
     * @param name fighter name to look up
     * @throws ObjectNonExistentException if no fighter exists
     */
    protected final void validateFighterExists(String name) throws ObjectNonExistentException {
        if (board.getFighterByName(name) == null) {
            throw new ObjectNonExistentException(name);
        }
    }
}
