package edu.kit.kastel.model;

import edu.kit.kastel.exception.InvalidAssignmentException;
import edu.kit.kastel.exception.InvalidCommandArgumentException;
import java.util.List;

/**
 * Represents a fighter in the game witrh combats stats and a card deck.
 * @author uoycg
 */
public class Fighter {

    private final String name;
    private int maxHealth;

    private int currentHealth;
    private int mana;
    private int power;
    private int defense;
    private int speed;
    private int cardCost;
    private int damageReduction = 0;
    private int fighterAccuracy;

    private final Position position;
    
    private char avatar;
    private final Deck deck;
    private final Hand hand;
    /**
     * Creates a new fighter with the specified stats and an empty card deck.
     * @param name name
     * @param hp max health
     * @param mana energy stat
     * @param power attack power
     * @param defense defense stat
     * @param speed speed stat
     * @throws InvalidCommandArgumentException If atrributes contain invalid values (negative or bad name format).
     */
    public Fighter(String name, int hp, int mana, int power, int defense, int speed)
            throws InvalidCommandArgumentException {
        if (name == null || name.isEmpty()) {
            throw new InvalidCommandArgumentException("ERROR:Fighter name cannot be null or empty.");
        }
        if (hp <= 0 || mana <= 0 || power <= 0 || defense <= 0 || speed <= 0) {
            throw new InvalidCommandArgumentException("ERROR: Fighter stats must be positive.");
        }

        this.name = name;
        this.maxHealth = hp;
        this.currentHealth = hp;
        this.mana = mana;
        this.power = power;
        this.defense = defense;
        this.speed = speed;
        this.cardCost = 0;
        this.position = new Position();
        this.fighterAccuracy = 0;
        this.avatar = 'X';
        this.deck = new Deck();
        this.hand = new Hand();
    }
    /**
     * Sets the avatar of the fighter.
     * @param avatar the avatar character 
     */
    public void setAvatar(char avatar) {
        this.avatar = avatar; 
    }
    /**
     * Asisigns a list of cards to the fighter's deck.
     * @param cards the list of cards to assign
     * @throws InvalidAssignmentException If the deck size exceeds 20 cards
     */
    public void assignDeck(List<Card> cards) throws InvalidAssignmentException {
        if (cards == null || cards.size() > 20) {
            throw new InvalidAssignmentException("Deck", this.name);
        }
        this.hand.clear();
        this.deck.assignCards(cards);
    }
    /**
     * Draws the top card from deck if hand not full.
     * @throws InvalidCommandArgumentException if the deck is empty
     * @return true if the card was successfully added, false otherwise
     */
    public boolean drawCardFromDeck() {
        if (deck.isEmpty()) {
            return false;
        }
        Card card = deck.drawCard();
        return hand.addCard(card);
    }
    /**
     * Play Card by index.
     * @param index index
     * @return played card
     * @throws InvalidCommandArgumentException if index is out of bounds
     */
    public Card playCard(int index) throws InvalidCommandArgumentException {
        return hand.playCard(index);
    }
    /**
     * Restores health up to max health limit.
     * @param amount
     */
    public void heal(int amount) {
        if (amount > 0) {
            this.currentHealth = Math.min(this.maxHealth, this.currentHealth + amount);
        }
    }
    /**
     * Gets current card cost.
     * @return card's costs
     */
    public int getCardCost() {
        return this.cardCost;
    }
    /**
     * Modifies or set the fighter's card costs.
     * @param amount
     * @param isAdditive
     */
    public void updateCardcost(int amount, boolean isAdditive) {
        if (isAdditive) {
            this.cardCost = Math.max(0, this.cardCost + amount);
        } else {
            this.cardCost = Math.max(0, amount);
        }
    }
    /**
     * Deducts the amount from the card's costs.
     * @param amount the amount of card costs to deduct
     */
    public void dedectCardCosts(int amount) {
        if (amount > 0) {
            this.cardCost = Math.max(0, this.cardCost - amount);
        }
    }
    /**
     * Modifies a specific fighter statistic.
     * @param statType the type of stat
     * @param amount amount to change
     */
    public void modifyStat(String statType, int amount) {
        switch (statType.toUpperCase()) {
            case "POWER":
                this.power = Math.max(0, this.power + amount);
                break;
            case "DEFENSE":
                this.defense = Math.max(0, this.defense + amount);
                break;
            case "SPEED":
                this.speed = Math.max(0, this.speed + amount);
                break;
            case "ENERGY":
                this.mana = Math.max(0, this.mana + amount);
                break;
            default:
                break;
        }
    }
    /**
     * Checks if the fighter is still alive.
     * @return true if health is greater than 0, false otherwise
     */
    public boolean isAlive() {
        return this.currentHealth > 0;
    }
    /**
     * Gets fighter's name.
     * @return name
     */
    public String getName() {
        return this.name;
    }
    /**
     * Get current health.
     * @return current health
     */
    public int getCurrentHealth() {
        return this.currentHealth;
    }
    /**
     * Gets deck.
     * @return deck
     */
    public Deck getDeck() {
        return this.deck;
    }
    /**
     * Gets hand.
     * @return hand
     */
    public Hand getHand() {
        return this.hand;
    }
    /**
     * Gets a specific stat value by name.
     * @param statName name of the stat.
     * @return stat value
     */
    public int getStat(String statName) {
        switch (statName.toUpperCase()) {
            case "POWER": return this.power;
            case "DEFENSE": return this.defense;
            case "SPEED": return this.speed;
            case "MANA": return this.mana;
            case "HP": return this.maxHealth;
            default: return 0;
        }
    }
    /**
     * Sets all fighter stats.
     * @param hp max health
     * @param mana energy
     * @param power power
     * @param defense defense
     * @param speed speed
     */
    public void setStats(int hp, int mana, int power, int defense, int speed) {
        this.maxHealth = hp;
        this.mana = mana;
        this.power = power;
        this.speed = speed;
        this.defense = defense;
    }
    /**
     * Get avatar.
     * @return avatar
     */
    public char getAvatar() {
        return this.avatar;
    }
    /**
     * Gets the position.
     * @return position
     */
    public Position getPosition() {
        return this.position;
    }
    /**
     * Sets the damage reduction.
     * @param damageRedution the reduction value
     */
    public void setDamageReduction(int damageRedution) {
        this.damageReduction = damageRedution;
    }
    /**
     * Receives standard damage, reduced by active damage reduction, the resets.
     * @param damage damage the incoming damage amount
     */
    public void receiveDamage(int damage) {
        if (damage > 0) {
            int actualDamge = Math.max(0, damage - this.damageReduction);
            this.damageReduction = 0;
            this.currentHealth = Math.max(0, this.currentHealth - actualDamge);
        }
    }
    /**
     * Receives raw damage directly from an attack effect.
     * @param damage damage amount
     */
    public void receiveRawDamage(int damage) {
        this.currentHealth = Math.max(0, this.currentHealth - damage);
    }
    /**
     * Gets fighter's accuracy.
     * @return fighter's accuracy
     */
    public int getFighterAccuracy() {
        return this.fighterAccuracy;
    }
    
}
