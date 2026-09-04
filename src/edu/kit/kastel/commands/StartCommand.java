package edu.kit.kastel.commands;


import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.exception.ObjectNonExistentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Board.FighterRole;
import edu.kit.kastel.game.BattleManager;
/**
 * Implements start battle command.
 * @author uoycg
 */
public class StartCommand extends Command  {
    private static final String COMMAND_NAME = "start";
    private static final String COMMAND_REGEX = "start \\S+ \\S+";
    /**
     * creates new start battle command object.
     * @param cmHandler command handler
     * @param board board instance
     */
    public StartCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }
    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        String playerName = commandArguments[0];
        String aiName = commandArguments[1];

        Fighter player = board.getFighterManager().getFighterInList(playerName);
        Fighter ai = board.getFighterManager().getFighterInList(aiName);

        if (board.getFighterManager().getDeckCards(playerName).isEmpty()
                || board.getFighterManager().getDeckCards(aiName).isEmpty()) {
            throw new InvalidCommandArgumentException("ERROR: Fighter has no assigned."); 
        }
        board.setPlayerAndAi(player, ai);
        System.out.printf("%s and %s battle!%n", playerName, aiName);
        System.out.println(board.getFighter(FighterRole.PLAYER).getStat("SPEED"));
        cmHandler.setInCombat(true);
        try {
            BattleManager battleManager = new BattleManager(player, ai, cmHandler.getSeed());
            battleManager.startBattle(cmHandler);
        } catch (ObjectNonExistentException e) {
            throw new InvalidCommandArgumentException(e.getMessage());
        }
    }
}   
