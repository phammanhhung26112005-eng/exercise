package edu.kit.kastel.model.card;

import java.util.Objects;
import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.game.logic.GameCalculator;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Card;
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Board.FighterRole;
/**
 * Represents a effect card.
 * @author uoycg
 */
public class EffectCard extends Card {
    private final int value;
    private final CardType effectType;
    private boolean successful;
    /**
     * Creates an effect card.
     * @param name card name
     * @param accuracy accuracy 
     * @param cost cost 
     * @param value value effect
     * @param rawEffectType effect type as String
     * @throws InvalidCommandArgumentException if type or value is invalid
     */
    public EffectCard(String name, int accuracy, int cost, String rawEffectType, int value)
            throws InvalidCommandArgumentException {
        super(name, accuracy, cost);
        this.effectType = validateEffectType(rawEffectType);
        this.value = validateValue(value);
        this.successful = false;
    }
    /**
     * Validates the raw effect type string
     * @param rawEffectType raw effe type string to validate
     * @return the validated CardType
     * @throws InvalidCommandArgumentException
     */
    private static CardType validateEffectType(String rawEffectType) throws InvalidCommandArgumentException {
        CardType type = CardType.fromString(rawEffectType);
        if (!type.isEffectType()) {
            throw new InvalidCommandArgumentException("ERROR: Invalid effect type.");
        }
        return type;
    }
    /**
     * validate value of effect card
     * @param value value to validate
     * @return  value
     * @throws InvalidCommandArgumentException false if value is less than 0, false otherwise
     */
    private static int validateValue(int value) throws InvalidCommandArgumentException {
        if (value < 0) {
            throw new InvalidCommandArgumentException("ERROR: Effect value cannot be negativ.");
        }
        return value;
    }
    @Override  
    public void applyEffect(Fighter user, Fighter target, Board board) {
        this.successful = GameCalculator.isSuccessful(this.getAccuracy(), user.getFighterAccuracy(), board);
        if (!this.successful) {
            return;
        }
        switch (effectType) {
            case HEAL:
                user.heal(value);
                break;
            case DAMAGE:
                if (user == board.getFighter(FighterRole.ATTACKER)) {
                    target.receiveRawDamage(value);
                } else {
                    user.setDamageReduction(this.value);
                }
                break;
            case POWER_BUFF:
                user.modifyStat("POWER", this.value);
                break;
            case POWER_DEBUFF:
                target.modifyStat("POWER", this.value * (-1));
                break;
            case ENERGY_BUFF:
                user.modifyStat("ENERGY", this.value);
                break;
            case ENERGY_DEBUFF:
                target.modifyStat("ENERGY", this.value * (-1));
                break;
            case DEFENSE_BUFF:
                user.modifyStat("DEFENSE", this.value);
                break;
            case DEFENSE_DEBUFF:
                target.modifyStat("DEFENSE", this.value * (-1));
                break;
            case SPEED_BUFF:
                user.modifyStat("SPEED", this.value);
                break;
            case SPEED_DEBUFF:
                target.modifyStat("SPEED", this.value * (-1));
                break;
            default:
                break;
        }
    }
    @Override
    public CardType getCardType() {
        return this.effectType;
    }
    /**
     * get effect card value.
     * @return value
     */
    public int getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        EffectCard other = (EffectCard) o;
        return this.value == other.value && this.effectType == other.effectType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.effectType, this.value);
    }
    /**
     * Checks wehther card execution was successful.
     * @return true if the effect was successful, fasle otherwise
     */
    public boolean isSuccessful() {
        return this.successful;
    }
}
