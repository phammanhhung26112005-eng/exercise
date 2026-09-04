package edu.kit.kastel.model;

import edu.kit.kastel.exception.InvalidAssignmentException;
import edu.kit.kastel.exception.InvalidCommandArgumentException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Represents a deck.
 * @author uoycg
 */
public class Deck {
    private static final int MAX_CAPACITY = 20;
    
    private final List<Card> cards;
    /**
     * Creates an empty card deck.
     */
    public Deck() {
        this.cards = new ArrayList<>();
    }
    /**
     * Assigns a new List of cards to the deck, replacing existing cards.
     * @param newCards list of cards to assign
     * @throws InvalidAssignmentException if newCards is null or exceeded capacity limit
     */
    public void assignCards(List<Card> newCards) throws InvalidAssignmentException {
        if (newCards == null || newCards.size() > MAX_CAPACITY) {
            throw new InvalidAssignmentException("Deck", "Deck capacity exceeded or null cards.");
        }
        this.cards.clear();
        this.cards.addAll(newCards);
    }
    /**
     * Add a card.
     * @param card card
     * @throws InvalidAssignmentException if deck is full or card is null 
     */
    public void addCard(Card card) throws InvalidAssignmentException {
        if (card == null || cards.size() >= MAX_CAPACITY) {
            throw new InvalidAssignmentException("Deck", "Cannot add card. Deck is full or card is null.");
        }
        this.cards.add(card);
    }
    /**
     * After drawing, removes the top card.
     * @return the top card
     * @throws InvalidCommandArgumentException the deck is empty
     */
    public Card drawCard() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(0);
    }
    /**
     * Schuffels all cards.
     * @param random random generator
     */
    public void shuffle(Random random) {
        Collections.shuffle(this.cards);
    }
    /**
     * Gets the numbwers of cards currently.
     * @return cards size
     */
    public int getSize() {
        return this.cards.size();
    }
    /**
     * Checks if the deck has no cards left.
     * @return true if deck is empty, false otherwise
     */
    public boolean isEmpty() {
        return cards.isEmpty();
    }
    /**
     * Clear all cards from the deck.
     */
    public void clear() {
        this.cards.clear();
    }
    /**
     * Get cards.
     * @return cards
     */
    public List<Card> getCards() {
        return new ArrayList<>(cards);
    }
}
