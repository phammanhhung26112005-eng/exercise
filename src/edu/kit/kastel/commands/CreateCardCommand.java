package edu.kit.kastel.commands;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.card.CardType;
/**
 * Implements create card command.
 * @author uoycg
 */
public class CreateCardCommand extends Command {
    private static final String COMMAND_NAME = "create card";
    private static final String COMMAND_REGEX = 
        "create card\\s+[a-zA-Z0-9-]+\\s+[a-zA-Z0-9.+_-]+\\s+\\d+\\s+\\d+(\\s+\\d+)?";
    /**
     * Creates a new creates card command object.
     * @param cmHandler command handler 
     * @param board board instance
     */
    public CreateCardCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }
    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        String name = commandArguments[0];
        validateName(name);

        String typeStr = commandArguments[1];
        int accuracy = validateInteger(commandArguments[2]);
        int cost = validateInteger(commandArguments[3]);

        CardType type = CardType.fromString(typeStr);
        if (type.isDefenseType() && commandArguments.length == 5) {
            throw new InvalidCommandArgumentException("ERROR: Defense card do not accept an argument.");
        }
        int argument = (commandArguments.length == 5) ? validateInteger(commandArguments[4]) : 0;

        boolean isUpdate = board.getCardManager().createOrUpdateCard(name, typeStr, accuracy, cost, argument);
        if (isUpdate) {
            System.out.println("Card " + name + "updated.");
        } else {
            System.out.println("Card" + name + "created.");
        }
    }
}
