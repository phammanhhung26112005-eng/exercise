package edu.kit.kastel.model.card;


import java.util.Objects;

import edu.kit.kastel.ai.AiBehavior;
import edu.kit.kastel.ai.DefensiveStrategy;
import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.game.logic.GameCalculator;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Card;
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Board.FighterRole;
/**
 * represents an attack card in the game.
 * @author uoycg
 */
public class AttackCard extends Card {
    private final int damage;
    private final CardType attackType;
    private boolean successful;
    /**
     * Creates a new attack card with the specified stats.
     * @param name name 
     * @param accuracy accuracy
     * @param cost cost 
     * @param damage damage
     * @param attackType attack Type (MELEE or RANGED)
     * @throws InvalidCommandArgumentException if type or damage is invalid
     */
    public AttackCard(String name, int accuracy, int cost, int damage, String attackType) 
            throws InvalidCommandArgumentException {
        super(name, accuracy, cost);
        this.damage = validateDamage(damage);
        this.attackType = validateAttackType(attackType);
        this.successful = false;
    }
    /**
     * Validates the raw attack type.
     * @param rawAttackType attack type as String to validate
     * @return validated attack type
     * @throws InvalidCommandArgumentException if the attack type is invalid
     */
    private static CardType validateAttackType(String rawAttackType) throws InvalidCommandArgumentException {
        CardType type = CardType.fromString(rawAttackType);
        if (!type.isAttackType()) {
            throw new InvalidCommandArgumentException("ERROR: Invalid attack type.");
        }
        return type;
    }
    /**
     * Valiate damage.
     * @param damage damage to validate
     * @return validated damage
     * @throws InvalidCommandArgumentException if damage is less than 0
     */
    private static int validateDamage(int damage) throws InvalidCommandArgumentException {
        if (damage < 0) {
            throw new InvalidCommandArgumentException("ERROR: Damage cannot be negative.");
        }
        return damage;
    }
    /**
     * gets damage.
     * @return damage
     */
    public int getDamage() {
        return damage;
    }
    @Override
    public CardType getCardType() {
        return this.attackType;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        AttackCard other = (AttackCard) o;

        return this.damage == other.damage && Objects.equals(this.attackType, other.attackType);
    }
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.damage, this.attackType);
    }

    @Override
    public void applyEffect(Fighter user, Fighter target, Board board) {
        if (target == board.getFighter(FighterRole.AI)) {
            AiBehavior currentAiBehavior = board.getAiBehavior();
            if (currentAiBehavior instanceof DefensiveStrategy defensiveStrategy) {
                (defensiveStrategy).addAttackCardDamage(this.damage);
            }
        }
        boolean isRanged = (this.attackType == CardType.DISTANCE);

        this.successful = GameCalculator.isSuccessful(this.getAccuracy(), user.getFighterAccuracy(), board);
        if (this.successful) {
            int baseDamage = GameCalculator.calculateDame(damage, isRanged, board);
            board.setPendingDamage(baseDamage);
        } else {
            board.setPendingDamage(0);
        }

        CardType defense = board.getActiveDefense();
        if (defense != null) {
            switch (defense) {
                case DODGE:
                    if (isRanged) {
                        board.setPendingDamage(0);
                    }
                    break;
                case BLOCK:
                    if (!isRanged) {
                        board.setPendingDamage(0);
                    }
                    break;
                case GEN_DEFENSE:
                    board.modifyPendingDamage(1.0 / 3.0);
                    break;
                default:
                    break;
            }
        }

        target.receiveDamage(board.getPenDingDamage());
        board.clearPendingDamage();
    }
    /**
     * Checks wehther card execution was successful.
     * @return true if the effect was successful, fasle otherwise
     */
    public boolean isSuccessful() {
        return this.successful;
    }
}
