package edu.kit.kastel.game.logic;


import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Board.FighterRole;
/**
 * Calculator uitlity for handling game rules and damage.
 * @author uoycg
 */
public final class GameCalculator {


    private GameCalculator() { }
    /**
     * Checks if an action is successful.
     * @param cardAccuracy card accuracy
     * @param fighterAccuracy fighter accuracy
     * @param board current board
     * @return true if the action is succesfsull, false otherwise
     */
    public static boolean isSuccessful(int cardAccuracy, int fighterAccuracy, Board board) {
        int targetProbablity = cardAccuracy + fighterAccuracy;
        int generatedValue = board.getRandom().nextInt(0, 100);
        return generatedValue <= targetProbablity;
    }
    /**
     * Calculates combat damage dealt by the attacker.
     * @param cardDamge damge of card
     * @param isRanged true if it is a distance card, false for melee
     * @param board current board
     * @return rounded final damage value
     */
    public static int calculateDame(int cardDamge, boolean isRanged, Board board) {
        Fighter attacker = board.getFighter(FighterRole.ATTACKER);
        Fighter defender = board.getFighter(FighterRole.DEFENDER);
        
        int distance = board.getDistance();

        int distanceFactor = 4 - distance;
        int attackBonus = attacker.getPosition().isAdvanced() ? 8 : 0;

        boolean isGrounded = !defender.getPosition().isAir();
        boolean defenseCriteria = (isGrounded && isRanged) || (!isGrounded && !isRanged);
        int defenseBonus = defenseCriteria ? 4 : 0;
        int attackStat = isRanged ? attacker.getStat("MANA") : attacker.getStat("POWER");

        double rawDamage = (double) cardDamge * (attackStat + attackBonus) * distanceFactor / (defender.getStat("DEFENSE") + defenseBonus);

        return (int) Math.round(Math.max(0, rawDamage));
    }
}
