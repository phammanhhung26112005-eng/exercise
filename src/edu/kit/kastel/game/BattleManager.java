package edu.kit.kastel.game;

import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Board.FighterRole;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Card;
import edu.kit.kastel.exception.ObjectNonExistentException;
import edu.kit.kastel.game.logic.ActionPhaseManager;
import edu.kit.kastel.model.card.AttackCard;
import edu.kit.kastel.model.card.CardType;
import edu.kit.kastel.model.card.DefenseCard;
import edu.kit.kastel.model.card.EffectCard;

import java.util.Scanner;

import edu.kit.kastel.ai.AiBehavior;
import edu.kit.kastel.ai.OffensiveStrategy;
import edu.kit.kastel.commands.CommandHandler;
/**
 * Manages the overall battle state, board, action phases, and rendering.
 * @author uoycg
 */
public class BattleManager {

    private final Board board;
    private final ActionPhaseManager actionPhaseManager;
    private final GameRenderer renderer;
    private AiBehavior aiBehavior;
    /**
     * Creates a new BattleManager.
     * @param player player fighter
     * @param ai AI fighter
     * @param seed the random seed
     * @throws ObjectNonExistentException if player or AI is null
     */
    public BattleManager(Fighter player, Fighter ai, long seed) throws ObjectNonExistentException {
        this.board = new Board(player, ai, seed);
        this.actionPhaseManager = new ActionPhaseManager(board);
        this.board.setActionPhaseManager(this.actionPhaseManager);
        this.renderer = new GameRenderer();
        this.aiBehavior = new OffensiveStrategy();
        board.determineFirstAttacker();
    }
    /**
     * Initializes the battle and sets up the initial game states.
     */
    public void initializeBattle() {
        board.getFighter(FighterRole.PLAYER).updateCardcost(10, false);
        board.getFighter(FighterRole.AI).updateCardcost(10, false);

        board.getFighter(FighterRole.PLAYER).getDeck().shuffle(board.getRandom());
        board.getFighter(FighterRole.AI).getDeck().shuffle(board.getRandom());

        for (int i = 0; i < 3; i++) {
            board.getFighter(FighterRole.PLAYER).drawCardFromDeck();
            board.getFighter(FighterRole.AI).drawCardFromDeck();
        }

        board.determineFirstAttacker();
        
    }
    /**
     * Gets board.
     * @return board
     */
    public Board getBoard() { 
        return board;
    }
    /**
     * Gets the action phase manager.
     * @return the action phase manager instance
     */
    public ActionPhaseManager getActionPhaseManager() {
        return this.actionPhaseManager; 
    }
    /**
     * Gets the game renderer.
     * @return game renderer instance
     */
    public GameRenderer getRenderer() {
        return renderer;
    }
    /**
     * Checks if the battle has concluded.
     * @return true if the game is over, false otherwise
     */
    public boolean isBattleOver() {
        return actionPhaseManager.isGameOver();
    }
    /**
     * Starts and manages the main battle loop.
     * @param commandHandler commandHander
     */
    public void startBattle(CommandHandler commandHandler) {
        initializeBattle();
        commandHandler.setInCombat(true);
        System.out.println(board.getFighter(FighterRole.PLAYER).getName() 
            + " and " + board.getFighter(FighterRole.AI).getName() + "battel!");

        while (!isBattleOver()) {
            System.out.println("--- Turn " + actionPhaseManager.getCurrentTurn() + " ---");
            board.determineFirstAttacker();
            
            processSingleActionForBattle(commandHandler);
            
            if (!isBattleOver()) {
                actionPhaseManager.handleRoleSwap();
                processSingleActionForBattle(commandHandler);
            }
            if (!isBattleOver()) {
                actionPhaseManager.incrementTurn();
            }
        }

        renderer.renderGameOver(board);
        commandHandler.setInCombat(false);
    }

    private void processSingleActionForBattle(CommandHandler commandHandler) {
        renderer.render(board);
        Fighter attacker = board.getFighter(FighterRole.ATTACKER);
        Fighter player = board.getFighter(FighterRole.PLAYER);
        Fighter defender = board.getFighter(FighterRole.DEFENDER);
        Fighter ai = board.getFighter(FighterRole.AI);

        boolean isPlayerAttacker = (attacker == player);
        String moveType = isPlayerAttacker ? "an attack" : "a defense";
        
        System.out.println(player.getName() + " chooses " + moveType + " move.");
        System.out.println("Available Card Cost: " + board.getFighter(FighterRole.PLAYER).getCardCost());
        System.out.println();
        System.out.println();
        commandHandler.setLastExecutedCard(null);
        commandHandler.setLastExecutedAction(null);
        commandHandler.setLastExecutedDefenseAction(null);
        commandHandler.setLastExecutedDefenseCard(null);

        if (defender == ai) {
            aiBehavior.execute(board, ai);
            if (!isBattleOver()) {
                handlePlayerInput(commandHandler);
            }
        } else {
            handlePlayerInput(commandHandler);
            if (!isBattleOver()) {
                aiBehavior.execute(board, ai);
            }
        }
        printActionResults(commandHandler, attacker, defender);
    }
    private void printActionResults(CommandHandler commandHandler, Fighter attacker, Fighter defender) {
        printAttackerResults(commandHandler, attacker, defender);
        printDefenderResults(commandHandler, attacker, defender);
    }
    private void printAttackerResults(CommandHandler commandHandler, Fighter attacker, Fighter defender) {
        String attackerAction = commandHandler.getLastExecutedAction();
        Card attackCard = commandHandler.getLastExecuteCard();
        String attackerDisPlay = (attackCard != null) ? attackCard.getName() : attackerAction;

        System.out.println(attacker.getName() + "'s attack: " + attackerDisPlay);
        if (attackCard != null) {
            boolean isFailed = false;
            if (attackCard instanceof AttackCard ac) {
                isFailed = !ac.isSuccessful();
            } else if (attackCard instanceof EffectCard ec) {
                isFailed = !ec.isSuccessful();
            }

            if (isFailed) {
                System.out.println("It failed");
            } else if (isStateModifyingType(attackCard.getCardType())) {
                CardType ct = attackCard.getCardType();
                String targetName = isBuffType(ct) ? attacker.getName() : defender.getName();
                System.out.println(targetName + " " + ct.getKey());
            }
        }
    }
    private void printDefenderResults(CommandHandler commandHandler, Fighter attacker, Fighter defender) {
        String defenderAction = commandHandler.getLastExecutedDefenseAction();
        Card defenderCard = commandHandler.getLastExecutedDefenseCard();
        String defenderDisPlay = (defenderCard != null) ? defenderCard.getName() : defenderAction;
        System.out.println(defender.getName() + "'s defense: " + defenderDisPlay);

        if (defenderCard != null) {
            boolean isDefenseFailed = false;
            if (defenderCard instanceof DefenseCard dc) {
                isDefenseFailed = !dc.isSuccessful();
            } else if (defenderCard instanceof EffectCard ec) {
                isDefenseFailed = !ec.isSuccessful();
            }
            if (isDefenseFailed) {
                System.out.println("It failed");
            } else if (isStateModifyingType(defenderCard.getCardType())) {
                CardType ct = defenderCard.getCardType();
                String targetName = isBuffType(ct) ? defender.getName() : attacker.getName();
                System.out.println(targetName + " " + ct.getKey());
            }
        } 
    }

    private void handlePlayerInput(CommandHandler cmdHandler) {
        Scanner scanner = cmdHandler.getScanner();
        boolean actionFinished = false;
        while (!actionFinished && !isBattleOver()) {
            if (scanner.hasNextLine()) {
                String input = scanner.nextLine();
                
                if (input.equalsIgnoreCase("hand")) {
                    cmdHandler.executeCommand(input);
                } else {
                    boolean sucess = cmdHandler.executeCommand(input);
                    if (sucess) {
                        actionFinished = true;
                    }
                }
            }   
        }
    }
    private boolean isStateModifyingType(CardType type) {
        return switch (type) {
            case ENERGY_BUFF, ENERGY_DEBUFF, POWER_BUFF, POWER_DEBUFF,
                DEFENSE_BUFF, DEFENSE_DEBUFF, SPEED_BUFF, SPEED_DEBUFF -> true;
            default -> false; 
        };
    }
    private boolean isBuffType(CardType type) {
        return switch (type) {
            case ENERGY_BUFF, POWER_BUFF, DEFENSE_BUFF, SPEED_BUFF -> true;
            default -> false;
        };
    }
}
