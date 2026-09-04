package edu.kit.kastel.commands;
import edu.kit.kastel.exception.InvalidAssignmentException;
import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
/**
 * Implements set deck command.
 * @author uoycg
 */
public class SetDeckCommand extends Command {
    private static final String COMMAND_NAME = "set deck";
    private static final String COMMAND_REGEX = "set deck \\S+(?: \\d+)+";
    /**
     * creates a new set deck command object.
     * @param cmHandler command handler 
     * @param board board instance
     */
    public SetDeckCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }
    
    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        String name = commandArguments[0];
        int numCards = commandArguments.length - 1;

        if (numCards > 20) {
            throw new InvalidCommandArgumentException("ERROR: Too many cards in deck.");
        }

        int[] cardIndices = new int[numCards];
        for (int i = 0; i < numCards; i++) {
            cardIndices[i] = Integer.parseInt(commandArguments[i + 1]);
        }
        try {
            boolean success = board.getFighterManager().setDeck(name, cardIndices, board.getCardManager());
            if (!success) {
                throw new InvalidCommandArgumentException("ERROF: Fighter unknow.");
            }
        } catch (InvalidAssignmentException e) {
            throw new InvalidCommandArgumentException(e.getMessage());
        }

        System.out.printf("Set deck for %s - %d cards.%n", name, numCards);
    }
}
