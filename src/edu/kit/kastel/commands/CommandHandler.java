package edu.kit.kastel.commands;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import edu.kit.kastel.model.Card;
/**
 * Handles input and dynamically switches active commands between different game states.
 * @author uoycg
 */
public class CommandHandler {
    private static final String COMMAND_DELMITER_REGEX = "\\s+";
    private static final String COMMAND_DELMITER_REPLACEMENT = " ";
    private static final String COMMAND_NOT_FOUND_ERROR = "ERORR: Command '%s' not recognised%n";

    private final Map<String, Command> mainMenuCommands;
    private final Map<String, Command> combatCommands;
    private final Board board;
    private final long seed;
    private boolean running = false;
    private final Scanner scanner;
    private boolean inCombat = false;
    
    private Card lastExecuteCard;
    private String lastExecutedAction;
    private String lastExecutedDefenseAction;
    private Card lastExecutedDefenseCard;

    /**
     * Creates a new command handler and initializes command mnappings.
     * @param board the game board insctance
     * @param seed for random number generator
     */

    public CommandHandler(Board board, long seed) {
        this.board = board;
        this.seed = seed;
        this.mainMenuCommands = new LinkedHashMap<>();
        this.combatCommands = new LinkedHashMap<>();
        this.scanner = new  Scanner(System.in);
        this.initCommands();
    }
    /**
     * Starts the input loop, continously reading commands from standart input.
     */
    public void handleUserInput() {
        this.running = true;
        while (running) {
            if (scanner.hasNextLine()) {
                executeCommand(scanner.nextLine());
            }
            
        }
    }
    /**
     * Reads and excutes a single line of input.
     * @param scanner the active scanner instance
     */
    public void handleSingleInput(Scanner scanner) {
        if (scanner.hasNextLine()) {
            executeCommand(scanner.nextLine());
        }
        //delete this later. if its useless
    }
    /**
     * Terminates the input loop.
     */
    public void quit() {
        this.running = false;
    }
    /**
     * Sets the combot state.
     * @param inCombat true if entering combat mode, false for main menu
     */
    public void setInCombat(boolean inCombat) {
        this.inCombat = inCombat;
    }
    /**
     * Pares and executes a single line of input.
     * @param input the raw input string
     * @return true if command successfully executed, false otherwise
     */
    public boolean executeCommand(String input) {
        String strippedInput = input.strip().replaceAll(COMMAND_DELMITER_REGEX, COMMAND_DELMITER_REPLACEMENT);
        String[] splitCommand = strippedInput.split(COMMAND_DELMITER_REGEX);
        Map<String, Command> activeCommands = inCombat ? combatCommands : mainMenuCommands;

        for (Command command : activeCommands.values()) {
            if (strippedInput.matches(command.getCommandRegex())) {
                int wordCount = command.getCommandName().split("\\s+").length;
                String[] commmandArguments = java.util.Arrays.copyOfRange(splitCommand, wordCount, splitCommand.length);
                try {
                    command.execute(commmandArguments);
                    return true;
                } catch (InvalidCommandArgumentException e) {
                    System.out.println(e.getMessage());
                    return false;
                }
            }
        }
        System.out.printf(COMMAND_NOT_FOUND_ERROR, input);
        return false;
    }
   
    private void initCommands() {
        this.addCommand(new StartCommand(this, board), false);
        this.addCommand(new QuitCommand(this, board), true);
        this.addCommand(new CreateCardCommand(this, board), false);
        this.addCommand(new ListCardCommand(this, board), false);
        this.addCommand(new ListDeckCommand(this, board), false);
        this.addCommand(new SetDeckCommand(this, board), false);
        this.addCommand(new ListFighterCommand(this, board), false);
        this.addCommand(new SetAvatarCommand(this, board), false);
        this.addCommand(new CreateFighterCommand(this, board), false);
        
        this.addCommand(new HandCommand(this, board), true);
        this.addCommand(new MoveCommand(this, board), true);
        this.addCommand(new ChillCommand(this, board), true);
        this.addCommand(new PowerNapCommand(this, board), true);
        this.addCommand(new SmackCommand(this, board), true);
        this.addCommand(new PlayCardCommand(this, board), true);
        
    }
    private void addCommand(Command command, boolean isCombat) {
        if (isCombat) {
            this.combatCommands.put(command.getCommandName(), command);
        } else {
            this.mainMenuCommands.put(command.getCommandName(), command);
        }
    }
    /**
     * Gets seed.
     * @return seed
     */
    public long getSeed() {
        return this.seed;
    }
    /**
     * get scanner.
     * @return scanner
     */
    public Scanner getScanner() {
        return this.scanner;
    }
    /**
     * Sets the last executed Card.
     * @param card card
     */
    public void setLastExecutedCard(Card card) {
        this.lastExecuteCard = card;
    }
    /**
     * Gets the last executed card.
     * @return executed card
     */
    public Card getLastExecuteCard() {
        return this.lastExecuteCard;
    }
    /**
     * set last executed defense action.
     * @param action defense action
     */
    public void setLastExecutedDefenseAction(String action) {
        this.lastExecutedDefenseAction = action;
    }
    /**
     * gets last executed defense action.
     * @return exected defense action.
     */
    public String getLastExecutedDefenseAction() {
        return this.lastExecutedDefenseAction;
    }
    /**
     * set last executed defense card.
     * @param card defense card.
     */
    public void setLastExecutedDefenseCard(Card card) {
        this.lastExecutedDefenseCard = card;
    }
    /**
     * get last executed defense card.
     * @return defense card
     */
    public Card getLastExecutedDefenseCard() {
        return this.lastExecutedDefenseCard;
    }
    /**
     * set last executed action.
     * @param action executed action
     */
    public void setLastExecutedAction(String action) {
        this.lastExecutedAction = action;
    }
    /**
     * get last executed action.
     * @return exeucted action
     */
    public String getLastExecutedAction() {
        return this.lastExecutedAction;
    }
}
