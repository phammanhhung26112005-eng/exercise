package edu.kit.kastel.commands;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Position;
import edu.kit.kastel.model.Board.FighterRole;
/**
 * Implements move command.
 * @author uoycg
 */
public class MoveCommand extends Command {
    private static final String COMMAND_NAME = "move";
    private static final String COMMAND_REGEX = "move\\S+([a-z]+)";
/**
 * Creates new move command object.
 * @param cmHandler command handler instance
 * @param board board instance
 */
    public MoveCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        if (commandArguments.length != 1) {
            throw new InvalidCommandArgumentException("ERROR: the move comand ");
        }

        if (board.isPlayerAttacking()) {
            throw new InvalidCommandArgumentException("ERROR: Cannot move druing attack phase");
        }

        String direction = commandArguments[0];
        Fighter player = board.getFighter(FighterRole.DEFENDER);
        Position pos = player.getPosition();
        Fighter ai = board.getFighter(FighterRole.AI);
        Position aiPos = ai.getPosition();

        if (direction.contains("f") && board.getDistance() < 1) {
            throw new InvalidCommandArgumentException("ERROR: Distance must be at least 1 to move forward.");
        }
        if (direction.contains("r") && !pos.isAdvanced()) {
            throw new InvalidCommandArgumentException("ERROR: Already in retreated position.");
        }
        if (direction.contains("a") && pos.isAir()) {
            throw new InvalidCommandArgumentException("ERROR: Fighter is already in air.");
        }
        if (direction.contains("l") && !pos.isAir()) {
            throw new InvalidCommandArgumentException("ERROR: Fighter is already on the ground.");
        }
        pos.applyMovement(direction, aiPos);
        cmHandler.setLastExecutedDefenseAction(COMMAND_NAME);
        System.out.println("OK");
    }
}
