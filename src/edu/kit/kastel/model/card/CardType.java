package edu.kit.kastel.model.card;

import edu.kit.kastel.exception.InvalidCommandArgumentException;

/**
 * enum attack type for the attack card.
 * @author uoycg
 */
public enum CardType {
    /**
     * Melee attack type.
     */
    MELEE("melee"),
    /**
     * Distance attack type.
     */
    DISTANCE("distance"),
    /**
     * Dodge card type.
     */
    DODGE("dodge"),
    /**
     * Block card type.
     */
    BLOCK("block"),
    /**
     * General defense card type.
     */
    GEN_DEFENSE("gen.defense"),
    /**
     * Basic defense card type.
     */
    BAS_DEFENSE("bas.defense"),
    /**
     * Heal effect type.
     */
    HEAL("heal"),
    /**
     * Positive Buff.
     */
    BUFF("buff"),
    /**
     * Negative debuff.
     */
    DEBUFF("debuff"),
    /**
     * direct damage effect.
     */
    DAMAGE("damage"),
    /**
     * energie buff effect.
     */
    ENERGY_BUFF("energy+"),
    /**
     * energie debuff effect.
     */
    ENERGY_DEBUFF("energy-"),
    /**
     * power buff.
     */
    POWER_BUFF("power+"),
    /**
     * power debuff.
     */
    POWER_DEBUFF("power-"),
    /**
     * defense buff.
     */
    DEFENSE_BUFF("defense+"),
    /**
     * defense debuff.
     */
    DEFENSE_DEBUFF("defense-"),
    /**
     * speed buff.
     */
    SPEED_BUFF("speed+"),
    /**
     * speed debuff.
     */
    SPEED_DEBUFF("speed-");
    
    private final String key;
    /**
     * Constructs constant with its corresponding key String.
     * @param key the card Type
     */
    CardType(String key) {
        this.key = key;
    }
    /**
     * Checks if this card type is an effect type.
     * @return true if this card type is an effect type, false otherwise
     */
    public boolean isEffectType() {
        switch (this) {
            case HEAL, DAMAGE, 
                ENERGY_BUFF, ENERGY_DEBUFF, 
                POWER_BUFF, POWER_DEBUFF, 
                DEFENSE_BUFF, DEFENSE_DEBUFF, 
                SPEED_BUFF, SPEED_DEBUFF:
                return true;
            default:
                return false;
        }
    }
    /**
     * checks if this card type is a defense card.
     * @return true if this card is defense card, false otherwise
     */
    public boolean isDefenseType() {
        switch (this) {
            case DODGE, BLOCK, GEN_DEFENSE, BAS_DEFENSE: // Thay các giá trị defense thực tế của bạn vào đây
                return true;
            default:
                return false;
        }
    }
    /**
     * Checks if this card is attack card.
     * @return true if is attack card, false otherwise.
     */
    public boolean isAttackType() {
        switch (this) {
            case MELEE, DISTANCE:
                return true;
            default:
                return false;
        }
    }
    /**
     * Converts input into its corresponding CardType enum constant.
     * @param input raw string of the card type
     * @return the matching CardType enum constants
     * @throws InvalidCommandArgumentException if the input String does not macht
     */
    public static CardType fromString(String input) throws InvalidCommandArgumentException {
        if (input != null) {
            for (CardType type : CardType.values()) {
                if (type.key.equalsIgnoreCase(input)) {
                    return type;
                }
            }
        }
        throw new InvalidCommandArgumentException("ERROR : Invalid card type");
    }
    /**
     * gets key.
     * @return key
     */
    public String getKey() {
        return this.key;
    }
}
