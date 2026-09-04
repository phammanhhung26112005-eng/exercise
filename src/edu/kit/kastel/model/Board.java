package edu.kit.kastel.model;

import java.util.Random;
import edu.kit.kastel.model.card.CardType;
import edu.kit.kastel.exception.ObjectNonExistentException;
import edu.kit.kastel.game.logic.ActionPhaseManager;
import edu.kit.kastel.model.card.CardManager;
import edu.kit.kastel.ai.AiBehavior;
import edu.kit.kastel.ai.OffensiveStrategy;

/**
 * Represents the game board,
 * maanging fighter roles and positional distance.
 * @author uoycg
 */
public class Board {
    private final FighterManager fighterManager = new FighterManager();
    private final CardManager cardManager = new CardManager();
    private ActionPhaseManager actionPhaseManager;
    private AiBehavior aiBehavior;

    private Fighter player; 
    private Fighter ai;

    private Fighter attacker;
    private Fighter defender;

    private int pendingDamage;
    private CardType activeDefense;

    private int playerPowerNapTurns = 0;
    private int aiPowerNapTurns = 0;
    private final Random random;

    /**
     * Creates a new Board.
     * @param player player 
     * @param ai AI opponent 
     * @param seed for the random number generator
     * @throws ObjectNonExistentException if player or AI is null
     */
    public Board(Fighter player, Fighter ai, long seed) throws ObjectNonExistentException {
        if (player == null || ai == null) {
            throw new ObjectNonExistentException("Player Fighter or AI fighter");
        }
        this.player = player;
        this.ai = ai; 
        this.pendingDamage = 0;
        this.activeDefense = null;
        this.random = new Random(seed);
        this.aiBehavior = new OffensiveStrategy();
        
    }
    /**
     * Creates a new board with seed.
     * @param seed
     */
    public Board(long seed) {
        this.pendingDamage = 0;
        this.activeDefense = null;
        this.random = new Random(seed);
    }
    /**
     * Gets the fighter manager instance.
     * @return the fighter manager
     */
    public FighterManager getFighterManager() {
        return this.fighterManager;
    }
    /**
     * Gets the card manager instance.
     * @return the card manager
     */
    public CardManager getCardManager() {
        return this.cardManager;
    }
    /**
     * Determines the attacker at the beginning based on speed.
     */
    public void determineFirstAttacker() {
        if (ai.getStat("SPEED") >= player.getStat("SPEED")) {
            this.attacker = ai;
            this.defender = player;
        } else {
            this.attacker = player;
            this.defender = ai;
        }
    }
    /**
     * Sets the pending damage of current attack.
     * @param damage calculated base damage
     */
    public void setPendingDamage(int damage) {
        this.pendingDamage = Math.max(0, damage);
    }
    /**
     * Modifies the pending damage.
     * @param factor the factor to multiply
     */
    public void modifyPendingDamage(double factor) {
        this.pendingDamage = (int) Math.round(this.pendingDamage * factor);
    }
    /**
     * Clears the pending damage affter application.
     */
    public void clearPendingDamage() {
        this.pendingDamage = 0;
    }
    /**
     * Gets current peding damage.
     * @return pending damage
     */
    public int getPenDingDamage() {
        return this.pendingDamage;
    }
    /**
     * Sets the active defense type.
     * @param defense the defense type to set
     */
    public void setActiveDefense(CardType defense) {
        this.activeDefense = defense;
    }
    /**
     * Gets the active defense type and clears it.
     * @return the active defense type, or null if none was set
     */
    public CardType getActiveDefense() {
        CardType temp = this.activeDefense;
        this.activeDefense = null;
        return temp;
    }
    /**
     * Calculates the current distance(0 to 2).
     * @return the current distance
     */
    public int getDistance() {
        int distance = 2;
        if (player.getPosition().isAdvanced()) {
            distance--;
        }
        if (ai.getPosition().isAdvanced()) {
            distance--;
        }
        return distance;
    }

    /**
     * Swaps the attacker and defender roles.
     */
    public void swapRoles() {
        Fighter temp = this.attacker;
        this.attacker = this.defender;
        this.defender = temp;
    }
    /**
     * Starts the power-nap state.
     * @param fighter who is taking a power nap
     */
    public void startPowerNap(Fighter fighter) {
        if (fighter == player) {
            this.playerPowerNapTurns = 4;
        } else if (fighter == ai) {
            this.aiPowerNapTurns = 4;
        }
    }
    /**
     * Decrements the power-nap turn counters.
     */
    public void tickPowerNaps() {
        if (playerPowerNapTurns > 0) {
            playerPowerNapTurns--;
        }
        if (aiPowerNapTurns > 0) {
            aiPowerNapTurns--;
        }
    }
    /**
     * Checks whether a specific fighter is currently in a power-nap state.
     * @param fighter the fighter to check
     * @return true if the fighter is currently power-napping, false otherwise
     */
    public boolean isPowerNapActive(Fighter fighter) {
        if (fighter == player) {
            return playerPowerNapTurns > 0;
        } else if (fighter == ai) {
            return aiPowerNapTurns > 0;
        }
        return false;
    }
    /**
     * Gets the visual symbol representing the power-nap on board.
     * @param fighter whose symbol to get
     * @return the power-nap symbol 
     */
    public String getPowerNapSymbol(Fighter fighter) {
        int turns = (fighter == player) ? playerPowerNapTurns : aiPowerNapTurns;
        if (turns <= 0) {
            return "";
        }
        return (turns > 1) ? ":" : ".";
    }
    /**
     * Checks if the player is currently the attacker.
     * @return true if player is attacking, false otherwise
     */
    public boolean isPlayerAttacking() {
        return this.attacker == this.player;
    }
    /**
     * Represents the role of a fighter on a board.
     */
    public enum FighterRole {
        /**
         * player.
         */
        PLAYER,
        /**
         * bot.
         */
        AI, 
        /**
         * attacker.
         */
        ATTACKER, 
        /**
         * defender.
         */
        DEFENDER;
    }
    /**
     * Gets a fighter by their specific role.
     * @param role fighter role 
     * @return fighter
     */
    public Fighter getFighter(FighterRole role) {
        return switch (role) {
            case PLAYER -> this.player;
            case AI -> this.ai;
            case ATTACKER -> this.attacker;
            case DEFENDER -> this.defender;
        };
    }
    /**
     * Gets seed.
     * @return seed
     */
    public Random getRandom() {
        return this.random;
    }
    /**
     * Finds a fighter by name.
     * @param name the name of the fighter
     * @return Fighter object if found, or null otherwise
     */
    public Fighter getFighterByName(String name) {
        if (name == null) {
            return null;
        }
        if (player.getName().equalsIgnoreCase(name)) {
            return player;
        }
        if (ai.getName().equalsIgnoreCase(name)) {
            return ai;
        }
        return null;
    }
    /**
     * Sets the player and AI fighter for the board.
     * @param player player fighter
     * @param ai bot fighter
     */
    public void setPlayerAndAi(Fighter player, Fighter ai) {
        this.player = player;
        this.ai = ai;
    }
    /**
     * sets action phase manager.
     * @param actionPhaseManager action manager manager
     */
    public void setActionPhaseManager(ActionPhaseManager actionPhaseManager) {
        this.actionPhaseManager = actionPhaseManager;
    }
    /**
     * Gets current turn number.
     * @return current Turn
     */
    public int getCurrentTurn() {
        return this.actionPhaseManager.getCurrentTurn();
    }
    /**
     * Gets the number of Actions sice the power-nap started.
     * @param fighter fighter to check
     * @return the number of actons elapsed power nap 
     */
    public int getActionsSincePowerNap(Fighter fighter) {
        int turns = (fighter == player) ? playerPowerNapTurns : aiPowerNapTurns;
        if (turns <= 0) {
            return 0;
        }
        return 5 - turns;
    }
    /**
     * Sets the current AI behavior strategy.
     * @param aiBehavior ai behavior
     */
    public void setAiBehavior(AiBehavior aiBehavior) {
        this.aiBehavior = aiBehavior;
    }
    /**
     * Gets the current AI behavior strategy.
     * @return AI behavior 
     */
    public AiBehavior getAiBehavior() {
        return this.aiBehavior;
    }
}
