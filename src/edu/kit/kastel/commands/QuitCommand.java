package edu.kit.kastel.commands;
import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
/**
 * Implements quit command.
 * @author uoycg
 */
public class QuitCommand extends Command {
    private static final String COMMAND_NAME = "quit";
    private static final String COMMAND_REGEX = "quit";
    /**
     * creates new quit command object.
     * @param cmHandlder command handler
     * @param board board instance
     */
    public QuitCommand(CommandHandler cmHandlder, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandlder, board);
    }
    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        cmHandler.quit();
    }
}
