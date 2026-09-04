package edu.kit.kastel.model;

import edu.kit.kastel.exception.InvalidAssignmentException;
import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.card.CardManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 * Manages the collection of all created fighters.
 * @author uoycg
 */
public class FighterManager {
    private final List<Fighter> fighters;
    /**
     * creates new fighter manager.
     */
    public FighterManager() {
        this.fighters = new ArrayList<>();
    }

    /**
     * Creates a new fighter or updates an existing one.
     * @param name name of fighter
     * @param hp Maxhealth
     * @param mana energy
     * @param power power
     * @param defense defense
     * @param speed speed
     * @return true if an existing fighter was updated, false if a new one was created
     * @throws InvalidCommandArgumentException if arguments are invalid
     */
    public boolean createOrUpdateFighter(String name, int hp, int mana, int power, int defense, int speed)
            throws InvalidCommandArgumentException {
        Fighter existingFighter = getFighterInList(name);

        if (existingFighter != null) {
            existingFighter.setStats(hp, mana, power, defense, speed);
            return true;
        } else {
            Fighter newFighter = new Fighter(name, hp, mana, power, defense, speed);
            fighters.add(newFighter);
            return false;
        }
    }
    /**
     * Finds a fighter by name from the stored list.
     * @param name fighter name 
     * @return fighter in list if found, or null otherwise
     */        
    public Fighter getFighterInList(String name) {
        for (Fighter fighter : fighters) {
            if (fighter.getName().equalsIgnoreCase(name)) {
                return fighter;
            }
        }
        return null;
    }
    /**
     * Sets the card dedk for a specified fighter using card indices.
     * @param name fighter name
     * @param cardIndices array of card indices
     * @param cardManager card manager instance 
     * @return true if successful, false if fighter or any card index is invlaid
     * @throws InvalidAssignmentException if deck capacity is exceeded
     */
    public boolean setDeck(String name, int[] cardIndices, CardManager cardManager) 
            throws InvalidAssignmentException {
        Fighter fighter = getFighterInList(name);
        if (fighter == null) {
            return false;
        }

        List<Card> cards = new ArrayList<>();
        for (int index : cardIndices) {
            Card card = cardManager.getCardByIndex(index);
            if (card == null) {
                return false;
            }
            cards.add(card);
        }
        fighter.assignDeck(cards);
        return true;
    }
    /**
     *  Gets deck for specified fighter.
     * @param name name of fighter
     * @return deck of fighter, or null if the fither does not exists
     */
    public List<Card> getDeckCards(String name) {
        Fighter fighter = getFighterInList(name);
        if (fighter == null) {
            return Collections.emptyList();
        }
        return fighter.getDeck().getCards();

    }
    /**
     * Sets the avatar for a specified fighter.
     * @param name name of fighter
     * @param avatar avatar
     * @return true fi succesfull, false otherwise
     */
    public boolean setAvatar(String name, char avatar) {
        Fighter fighter = getFighterInList(name);
        if (fighter == null) {
            return false;
        }
        fighter.setAvatar(avatar);
        return true;
    }
    /**
     * Gets the list of all created fighters.
     * @return list of fighter
     */
    public List<Fighter> getAllfighters() {
        return this.fighters;
    } 
}
