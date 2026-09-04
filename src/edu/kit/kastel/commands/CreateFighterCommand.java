package edu.kit.kastel.commands;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
/**
 * Implements the create fighter command.
 * @author uoycg
 */
public class CreateFighterCommand extends Command {
    private static final String COMMAND_NAME = "create fighter";
    private static final String COMMAND_REGEX = "create fighter [a-zA-Z0-9\\-]+ \\d+ \\d+ \\d+ \\d+ \\d+";
    /**
     * creates new creat fighter Object.
     * @param cmHandler command handler instance
     * @param board the game board instance
     */
    public CreateFighterCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }
    /**
     * Executes the creat fighter command.
     * @param commandArguments arguments parsed from console input
     * @throws InvalidCommandArgumentException if arguments are invalid or stats are <= 0
     */
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        String name = commandArguments[0];
        validateName(name);

        int health = validateInteger(commandArguments[1]);
        int mana = validateInteger(commandArguments[2]);
        int power = validateInteger(commandArguments[3]);
        int defense = validateInteger(commandArguments[4]);
        int speed = validateInteger(commandArguments[5]);

        if (health <= 0 || mana <= 0 || power <= 0 || defense <= 0 || speed <= 0) {
            throw new InvalidCommandArgumentException("ERROR: Fighter stats must be positive.");
        }
        boolean isUpdated = board.getFighterManager().createOrUpdateFighter(name, health, mana, power, defense, speed);
        if (isUpdated) {
            System.out.println("Fighter " + name + " updated");
        } else {
            System.out.println("Fighter " + name + " created.");
        }
    } 
        
}
