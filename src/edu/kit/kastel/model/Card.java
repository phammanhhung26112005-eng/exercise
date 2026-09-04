package edu.kit.kastel.model;

import java.util.Objects;
import edu.kit.kastel.model.card.CardType;
import edu.kit.kastel.exception.InvalidCommandArgumentException;
import java.util.List;
/**
 * Represents a card in the game.
 * @author uoycg
 */
public abstract class Card {
    private final String name;
    private final int cardCost;
    private final int accurary;
    /**
     * Creates a new card with the specified stats.
     * @param name name
     * @param accurary accuracy
     * @param cost cost
     * @throws InvalidCommandArgumentException if any parameter is invalid
     */
    protected Card(String name, int accurary, int cost) throws InvalidCommandArgumentException {
        if (name == null || name.isEmpty() || name.contains(" ")) {
            throw new InvalidCommandArgumentException("ERROR: Card name cannot be null or empty or contains spaces.");
        }
        if (accurary < 0 || accurary > 100) {
            throw new InvalidCommandArgumentException("ERROR: Card accuracy must be between 0 and 100.");
        }
        if (cost < 0) {
            throw new InvalidCommandArgumentException("ERROR: Card cost cannot be negative.");
        }
        this.name = name;
        this.cardCost = cost;
        this.accurary = accurary;
    }
    /**
     * Execute the card's effect on the target fightet.
     * @param user the fighter using the card
     * @param target the fighter receiving the effect
     * @param board current board
     */
    public abstract void applyEffect(Fighter user, Fighter target, Board board);
    /**
     * Gets name.
     * @return name
     */
    public String getName() {
        return name;
    }
    /**
     * gets accuracy.
     * @return  accuracy
     */
    public int getAccuracy() {
        return accurary;
    }
    /**
     * gets card cost.
     * @return cost
     */
    public int getCardCost() {
        return cardCost;
    }
    /**
     * Gets index of card in list card from Card Manager.
     * @param allCards list card
     * @return index of Card
     */
    public int getIndex(List<Card> allCards) {
        return allCards.indexOf(this);
    } 
    /**
     * Checks if this card is equal to another object.
     * @param obj the object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Card other = (Card) obj;
        return this.accurary == other.accurary && this.cardCost == other.cardCost && Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.accurary, this.cardCost);
    }

    @Override
    public String toString() {
        return this.name + " (" +  this.accurary + "%, cost: " + this.cardCost + ")";
    }
    /**
     * Gets the specific type of the card.
     * @return the CardType
     */
    public abstract CardType getCardType();
}
