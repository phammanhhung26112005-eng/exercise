package edu.kit.kastel.ai;

import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Fighter;
/**
 * Representiing an Ai behavior.
 * @author uoycg
 */
public interface AiBehavior {
    /**
     * Executes the behavior logic for the current action phase.
     * 
     * @param board board in
     * @param ai AI fighter
     */
    void execute(Board board, Fighter ai);
}