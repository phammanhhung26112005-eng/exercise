package edu.kit.kastel.commands;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;

/**
 * Implements chill command.
 * @author uoycg
 */
public class ChillCommand extends Command {
    private static final String COMMAND_NAME = "chill";
    private static final String COMMAND_REGEX = "chill";
    /**
     * Creates chill commmand object.
     * @param cmHandler command handler instance.
     * @param board board instance
     */
    public ChillCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }
    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        if (commandArguments.length > 0) {
            throw new InvalidCommandArgumentException("ERROR: The chill command takes no arguments.");
        }
        if (board.isPlayerAttacking()) {
            throw new InvalidCommandArgumentException("ERROR: Can not chill in attack phase.");
        }
        System.out.println("OK.");
        cmHandler.setLastExecutedAction(COMMAND_NAME);
    }
}
