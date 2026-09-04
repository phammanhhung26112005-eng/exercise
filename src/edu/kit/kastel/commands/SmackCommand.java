package edu.kit.kastel.commands;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Board.FighterRole;
import edu.kit.kastel.model.card.CardType;

import java.util.Random;
import java.util.Scanner;

/**
 * Implements smack command.
 * @author uoycg
 */
public class SmackCommand extends Command {
    private static final String COMMAND_NAME = "smack";
    private static final String COMMAND_REGEX = "smack";
    /**
     * Creates a new smack command object.
     * @param cmHandler command handler
     * @param board board instance
     */
    public SmackCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        if (commandArguments.length > 0) {
            throw new InvalidCommandArgumentException("ERROR: The smack command takes no arguments.");
        }
        if (!board.isPlayerAttacking()) {
            throw new InvalidCommandArgumentException("ERROR: Cannot smack druing the defense phase.");
        }

        System.out.println("Smack Math Challenge!");
        Random random = board.getRandom();
        int phases = board.isPowerNapActive(board.getFighter(FighterRole.PLAYER)) ? 3 : 4;
        int[] numbers = new int[phases];
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < phases; i++) {
            numbers[i] = random.nextInt(1, 100);
            sb.append(numbers[i]);
            if (i < phases - 1) {
                sb.append(",");
            }
        }
        System.out.println(sb.toString());
        try (Scanner scanner = new Scanner(System.in)) {
            int sum = 0;
            boolean success = true;

            for (int i = 0; i < phases && success; i++) {
                sum += numbers[i];

                if (!scanner.hasNextLine()) {
                    success = false;
                } else {
                    success = processPhase(scanner, sum);
                }
            }
            if (success) {
                System.out.println("Correct!");
            } else {
                System.out.println("Oh no!");
            }
            cmHandler.setLastExecutedAction(COMMAND_NAME);
        }
    }
    
    private boolean processPhase(Scanner scanner, int expetedSum) {
        String inputLine = scanner.nextLine().trim();
        
        int userValue;
        try {
            userValue = Integer.parseInt(inputLine);
        } catch (NumberFormatException _) {
            return false;
        }
        if (userValue != expetedSum) {
            return false;
        }
        applyPhaseSuccess();
        return true;
    }

    private void applyPhaseSuccess() {
        if (board.getActiveDefense() == CardType.BAS_DEFENSE) {
            return;
        }

        board.getFighter(FighterRole.DEFENDER).receiveDamage(1);
        board.getFighter(FighterRole.ATTACKER).updateCardcost(1, true);
    }
}
