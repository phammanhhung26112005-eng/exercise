package edu.kit.kastel.model.card;
import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Card;
import edu.kit.kastel.model.Fighter;

import java.util.ArrayList;
import java.util.List;
/**
 * Manages the collection of all created cards.
 * @author uoycg
 */
public class CardManager {
    private final List<Card> cards;
    /**
     * creates new Card manager.
     */
    public CardManager() {
        this.cards = new ArrayList<>();
    }
    /**
     * Creates a new card or updates an existing one.
     * @param name card nam 
     * @param typeStr card type as string
     * @param accuracy accuracy
     * @param cost card cost
     * @param argument argument
     * @return true if updated, false if newly created
     * @throws InvalidCommandArgumentException if card type or arguments are invalid
     */
    public boolean createOrUpdateCard(String name, String typeStr, int accuracy, int cost, int argument) 
            throws InvalidCommandArgumentException {
        CardType type = CardType.fromString(typeStr);
        Card existingCard = getCardInList(name);
        Card newCard = createCardInstance(name, typeStr, type, accuracy, cost, argument);

        if (existingCard != null) { 
            int index = cards.indexOf(existingCard);
            cards.set(index, newCard);
            return true;
        } else { 
            cards.add(newCard);
            return false;
        }
    }

    private Card createCardInstance(String name, String typeStr, CardType type, int accuracy, int cost, int argument)
            throws InvalidCommandArgumentException {
        if (type.isAttackType()) {
            return new AttackCard(name, accuracy, cost, argument, typeStr);
        } else if (type.isDefenseType()) {
            return new DefenseCard(name, accuracy, cost, typeStr);
        } else if (type.isEffectType()) {
            return new EffectCard(name, accuracy, cost, typeStr, argument);
        } else {
            throw new InvalidCommandArgumentException("ERROR: Unknow card type");
        }
    }
    /**
     * Gets a card by name.
     * @param name card name
     * @return the card object, or null if not found
     */
    public Card getCardInList(String name) {
        if (name == null) {
            return null;
        }
        for (Card card : cards) {
            if (card.getName().equalsIgnoreCase(name)) {
                return card;
            }
        }
        return null;
    }
    /**
     * Gets card in list cards by index.
     * @param index index of card
     * @return the card if found or null otherwise
     */
    public Card getCardByIndex(int index) {
        if (index < 0 || index >= cards.size()) {
            return null;
        }
        return cards.get(index);
    }
    /**
     * Gets List of all cards.
     * @return list of card
     */
    public List<Card> getAllCards() {
        return this.cards;
    }
    /**
     * Gets card in hand by name.
     * @param fighter fighter
     * @param name card name
     * @return list of card
     */
    public Card getCardInHand(Fighter fighter, String name) {
        if (fighter == null || name == null || fighter.getHand() == null) {
            return null;
        }
        for (Card card : fighter.getHand().getCards()) {
            if (card.getName().equalsIgnoreCase(name)) {
                return card;
            }
        }
        return null;
    }
}
