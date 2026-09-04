package edu.kit.kastel.model.card;

import java.util.Objects;
import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.game.logic.GameCalculator;
import edu.kit.kastel.model.Card;
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Board;
/**
 * Represents a defense card in the game.
 * @author uoycg
 */
public class DefenseCard extends Card {
    private final CardType defenseType;
    private boolean successful;
    /**
     * Creates a new DefenseCard with specified attributes. 
     * @param name name
     * @param accuracy accuracy
     * @param cost cost
     * @param rawDefenseType defense type as String
     * @throws InvalidCommandArgumentException if the defense type is 
     */
    public DefenseCard(String name, int accuracy, int cost, String rawDefenseType)
            throws InvalidCommandArgumentException {
        super(name, accuracy, cost);
        this.defenseType = validateDefenseCard(rawDefenseType);
        this.successful = false;
    }
    /**
     * Validates the raw defense type.
     * @param rawDefenseType defense type String to validate
     * @return the validated CardType
     * @throws InvalidCommandArgumentException if the defense type is invalid
     */
    private static CardType validateDefenseCard(String rawDefenseType) throws InvalidCommandArgumentException {
        CardType type = CardType.fromString(rawDefenseType);
        if (!type.isDefenseType()) {
            throw new InvalidCommandArgumentException("ERROR: Invalid defense type.");
        }
        return type;
    }


    @Override
    public void applyEffect(Fighter user, Fighter target, Board board) {
        this.successful = GameCalculator.isSuccessful(this.getAccuracy(), user.getFighterAccuracy(), board);
        if (this.successful) {
            board.setActiveDefense(this.defenseType);
        }
    }
    @Override
    public CardType getCardType() {
        return this.defenseType;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        DefenseCard other = (DefenseCard) o;
        return this.defenseType == other.defenseType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.defenseType);
    }
    /**
     * Checks wehther card execution was successful.
     * @return true if the effect was successful, fasle otherwise
     */
    public boolean isSuccessful() {
        return this.successful;
    }
}

