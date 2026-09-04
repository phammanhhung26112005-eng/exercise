package edu.kit.kastel.commands;
import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
/**
 * Implements the set avatar command.
 * @author uoycg
 */
public class SetAvatarCommand extends Command {
    private static final String COMMAND_NAME = "set avatar";
    private static final String COMMAND_REGEX = "set avatar \\S+ .";

    /**
     * Creates a new set avatar command object.
     * @param cmHandler command handler 
     * @param board board instance
     */
    public SetAvatarCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        String name = commandArguments[0];
        char avatar = commandArguments[1].charAt(0);

        boolean success = board.getFighterManager().setAvatar(name, avatar);
        if (!success) {
            throw new InvalidCommandArgumentException("ERROR: Fighter unknow or invalid avatar");
        }

        System.out.printf("Set avatar for %s %c%n", name, avatar);
    }
}
