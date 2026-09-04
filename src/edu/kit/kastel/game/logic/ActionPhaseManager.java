package edu.kit.kastel.game.logic;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Card;
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Board.FighterRole;
/**
 * Manages game action phases, card costs, turn progression, and win coditions.
 * @author uoycg
 */
public class ActionPhaseManager {
    private final Board board;
    private int currentTurn;
    private int currentActionInTurn;
    /**
     * Creates a new action phase handler for the specified game board.
     * @param board game board
     */
    public ActionPhaseManager(Board board) {
        this.board = board;
        this.currentTurn = 1;
        this.currentActionInTurn = 1;
    }
    /**
     * Prepares the start of an action for the current attacker.
     */
    public void prepareActionStart() {
        Fighter attacker = board.getFighter(FighterRole.ATTACKER);
        attacker.updateCardcost(3, true);
        attacker.drawCardFromDeck();
    }
    /**
     * Procecsses the attacker's card action, verifies costs and play card.
     * @param cardIndex card's index in attacker's hand
     * @throws InvalidCommandArgumentException if card costs are not enough or index is invalid
     */
    public void processAttackerCardAction(int cardIndex) throws InvalidCommandArgumentException {
        Fighter attacker = board.getFighter(FighterRole.ATTACKER);
        Card card = attacker.getHand().getCards().get(cardIndex);

        if (card.getCardCost() > attacker.getCardCost()) {
            throw new InvalidCommandArgumentException("ERROR : Not enough card costs.");
        }

        attacker.dedectCardCosts(card.getCardCost());
        attacker.playCard(cardIndex);
    }
    /**
     * Processes the denfender's action and forces the 6 card hand by discarding the oldest card.
     * @param actionType type of action(move, chill, card)
     * @param cardIndex index of card is played, or -1 otherwise
     * @param direction the movement direction
     * @throws InvalidCommandArgumentException if card costs are not enough or the index is invalid
     */
    public void processDefenderAction(String actionType, int cardIndex, String direction) throws InvalidCommandArgumentException {
        Fighter defender = board.getFighter(FighterRole.DEFENDER);
        if (defender.getHand().getSize() > 6) {
            defender.getHand().discardOldestCard();
        }
    }
    /**
     * Swaps roles and advances turn,action tracking counters.
     */
    public void handleRoleSwap() {
        board.swapRoles();
        currentActionInTurn++;
        if (currentActionInTurn > 2) {
            currentActionInTurn = 1;
            currentTurn++;
        }
    }
    /**
     * Checks if the game is over.
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return !board.getFighter(FighterRole.PLAYER).isAlive() || !board.getFighter(FighterRole.AI).isAlive();
    }
    /**
     * Gets the current turn number.
     * @return the current turn
     */
    public int getCurrentTurn() {
        return this.currentTurn;
    }
    /**
     * Gets the current aktion number(1 or 2).
     * @return the current action nunmber.
     */
    public int getCurrentActionInTurn() {
        return currentActionInTurn;
    }
    /**
     * Increments the current turn counter.
     */
    public void incrementTurn() {
        this.currentTurn++;
    }
}
