package edu.kit.kastel.commands;
import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Fighter;
import java.util.List;
/**
 * Implements the list fighter command.
 * @author uoycg
 */
public class ListFighterCommand extends Command {
    private static final String COMMAND_NAME = "list fighter";
    private static final String COMMAND_REGEX = "list fighter";
    /**
     * Creates a new list fighter command.
     * @param cmHandler command handler 
     * @param board board
     */
    public ListFighterCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }

    @Override
    public void execute(String[] commandArgumments) throws InvalidCommandArgumentException {
        List<Fighter> fighters = board.getFighterManager().getAllfighters();
        if (fighters == null || fighters.isEmpty()) {
            throw new InvalidCommandArgumentException("ERROR: No fighter defined.");
        } 

        for (int i = 0; i < fighters.size(); i++) {
            Fighter fighter = fighters.get(i);
            String formattedIndex = String.format("%02d", i);
            String formattedName = String.format("%-10s", fighter.getName());

            System.out.printf("%s %s HP:%d Ene:%d Pow:%d Def:%d Spd:%d%n", 
                formattedIndex, 
                formattedName, 
                fighter.getStat("HP"), 
                fighter.getStat("MANA"), 
                fighter.getStat("POWER"), 
                fighter.getStat("DEFENSSE"), 
                fighter.getStat("Speed"));
        }
    }
}
