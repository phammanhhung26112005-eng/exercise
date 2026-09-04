package edu.kit.kastel.model;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages the list of cards in a fighter's  hand.
 * @author uoycg
 */
public class Hand {
    private static final int MAX_HAND_SIZE = 6; 
    private final List<Card> cards;
    /**
     * Creates an empty hand.
     */
    public Hand() {
        this.cards = new ArrayList<>();
    }
    /**
     * Adds a card to the hand.
     * @param card card
     * @return true if the card was successfully added, false otherwise
     */
    public boolean addCard(Card card) {
        if (card != null && cards.size() < MAX_HAND_SIZE) {
            return cards.add(card);
        }
        return false;
    }
    /**
     * Discards the oldest card in the hand.
     */
    public void discardOldestCard() {
        if (!cards.isEmpty()) {
            cards.remove(0);
        }
    }
    /**
     * play card by index.
     * @param index position of the card
     * @return the removed card
     * @throws InvalidCommandArgumentException if the index is invalid
     */
    public Card playCard(int index) throws InvalidCommandArgumentException {
        if (index < 0 || index >= cards.size()) {
            throw new InvalidCommandArgumentException("ERROR: Invalid hand index");
        }
        return cards.remove(index);
    }
    /**
     * Removes all cards from the hand.
     */
    public void clear() {
        this.cards.clear();
    }
    /**
     * Checks if the hand has reached its maximum card limit.
     * @return true if  the hand is full, flase otherwise
     */
    public boolean isFull() {
        return cards.size() >= MAX_HAND_SIZE;
    }
    /**
     * Check if the hand contains no cards.
     * @return true if the is empty, false otherwise
     */
    public boolean isEmpty() {
        return cards.isEmpty();
    }
    /**
     * Get current number of cards in the hand.
     * @return the hand size
     */
    public int getSize() {
        return cards.size();
    }
    /**
     * Get list of cards.
     * @return cards.
     */
    public List<Card> getCards() { 
        return this.cards;
    }
}
