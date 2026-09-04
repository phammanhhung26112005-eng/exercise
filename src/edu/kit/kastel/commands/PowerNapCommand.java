package edu.kit.kastel.commands;


import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Board.FighterRole;
/**
 * Implements Power-nap command.
 * @author uoycg
 */
public class PowerNapCommand extends Command {
    private static final String COMMAND_NAME = "power-nap";
    private static final String COMMAND_REGEX = "power-nap";
    /**
     * Creates a new Power Nap Command object.
     * @param cmHandler command handler instance
     * @param board board instance
     * @throws InvalidCommandArgumentException
     */
    public PowerNapCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        if (commandArguments.length > 0) {
            throw new InvalidCommandArgumentException("ERROR: The power-nap command takes no argument.");
        }

        if (!board.isPlayerAttacking()) {
            throw new InvalidCommandArgumentException("ERROR: cannot use power-nap in defense phase");
        }

        board.startPowerNap(board.getFighter(FighterRole.PLAYER));
        System.out.println("OK");
        cmHandler.setLastExecutedAction(COMMAND_NAME);
    }
}
