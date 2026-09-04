package edu.kit.kastel;

import edu.kit.kastel.commands.CommandHandler;
import edu.kit.kastel.model.Board;

/**
 * Main entry point for testing the application from console input.
 * @author uoycg
 */
public class Main {
    private static final int SEED_ARG_INDEX = 0;
    private static final String SEED_PREFIX = "seed=";

    /**
     * Main method to start the program and register commands.
     * @param args command line arguments, expects seed=VALUE
     */
    public static void main(String[] args) {
        long seed = 0;
        if (args.length > 0 && args[SEED_ARG_INDEX].startsWith(SEED_PREFIX)) {
            try {
                seed = Long.parseLong(args[SEED_ARG_INDEX].substring(SEED_PREFIX.length()));
            } catch (NumberFormatException _) {
                seed = 0;
            }
        }

        Board board = new Board(seed);
        CommandHandler commandHandler = new CommandHandler(board, seed);

        

       
        commandHandler.handleUserInput();
        
    }
}