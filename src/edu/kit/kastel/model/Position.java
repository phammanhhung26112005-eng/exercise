package edu.kit.kastel.model;

import edu.kit.kastel.exception.InvalidCommandArgumentException;

/**
 * Represents the position of a fighter.
 * @author uoycg
 */
public class Position {
    private boolean isAir;
    private boolean isAdvanced;
    /**
     * Creates new postion intialized to default values.
     */
    public Position() {
        this.isAir = false;
        this.isAdvanced = false;
    }
    /**
     * Checks if the fighter is in the air.
     * @return true if in air, false otherwise
     */
    public boolean isAir() {
        return this.isAir;
    }
    /**
     * Set the vertical position of the fighter.
     * @param air true to place in the air, false otherwise
     */
    public void setAir(boolean air) {
        this.isAir = air;
    }
    /**
     * Checks if the fighter in an advanced horizontal porition.
     * @return true if fighter is advanced , false otherwise
     */
    public boolean isAdvanced() {
        return this.isAdvanced;
    }
    /**
     * Sets the horizontal position of the fighter.
     * @param advanced true if advanced, false otherwise
     */
    public void setAdvanced(boolean advanced) {
        this.isAdvanced = advanced;
    }
    /**
     * Applies the movement direction.
     * @param direction movement direction
     * @throws InvalidCommandArgumentException if direction is invalid
     */
    public void applyMovement(String direction) throws InvalidCommandArgumentException {
        switch (direction) {
            case "f" -> this.isAdvanced = true;
            case "r" -> this.isAdvanced = false;
            case "a" -> this.isAir = true;
            case "l" -> this.isAir = false;
            case "fa" -> {
                this.isAdvanced = true;
                this.isAir = true;
            }
            case "fl" -> {
                this.isAdvanced = true;
                this.isAir = false;
            }
            case "ra" -> {
                this.isAdvanced = false;
                this.isAir = true;
            }
            case "rl" -> {
                this.isAdvanced = false;
                this.isAir = false;
            }
            default -> throw new InvalidCommandArgumentException("ERROR: Invalid direction.");
        }
    }
    /**
     * Applies the movement direction.
     * @param direction movement direction
     * @param opponentPosition opponent current position
     * @throws InvalidCommandArgumentException if direction is invalid
     */
    public void applyMovement(String direction, Position opponentPosition) throws InvalidCommandArgumentException {
        if ("f".equalsIgnoreCase(direction) && this.isAdvanced && !opponentPosition.isAdvanced()) {
            opponentPosition.setAdvanced(isAdvanced);
            this.isAdvanced = true;
        } else {
            applyMovement(direction);
        }
    }
}
