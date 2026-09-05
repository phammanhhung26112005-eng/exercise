package edu.kit.kastel;

import edu.kit.kastel.commands.CommandHandler;
import edu.kit.kastel.model.Board;



/**
 * Main entry point for testing the application from console input.
 * @author uoycg
 */
public final class Main {
    private static final String WELCOME_MESSAGE = "Use one of the following commands: create fighter, create card, list fighter, list card, set avatar, set deck, list deck, start, quit.";
    private Main() { }
    public static void main(String[] args) {
        long seed = 0;
        if (args.length > 0) {
            try {
                seed = Long.parseLong(args[0]);
            } catch (NumberFormatException _) {
                seed = args[0].hashCode();
            }
        }
        Board board = new Board(seed);
        System.out.println(WELCOME_MESSAGE);
        
        CommandHandler commandHandler = new CommandHandler(board, seed);
        commandHandler.handleUserInput();    
    }
}