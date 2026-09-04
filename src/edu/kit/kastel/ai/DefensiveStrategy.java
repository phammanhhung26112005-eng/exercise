package edu.kit.kastel.ai;

import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Board.FighterRole;
import edu.kit.kastel.model.Card;
/**
 * Represents the defensive strategy for the Ai fighter.
 * @author uoycg
 */
public class DefensiveStrategy implements AiBehavior {
    private int totalAttackCardsDamage = 0;
    /**
     * Executes the defensive strategy.
     * @param board
     * @param ai
     */
    @Override
    public void execute(Board board, Fighter ai) {
        if (board.getFighter(FighterRole.ATTACKER) == ai) {
            executeAttackPhase(board, ai);
        } else {
            executeDefensePhase(board, ai);
        }
    }
    private void executeAttackPhase(Board board, Fighter ai) {
        if (this.totalAttackCardsDamage >= 15) {
            OffensiveStrategy newStrategy = new OffensiveStrategy();
            board.setAiBehavior(newStrategy);
            newStrategy.execute(board, ai);
            return;
        }

        Card effectCard = findValidCardEffectCard(ai, 20, 5, true);
        if (effectCard != null) {
            ai.getHand().getCards().remove(effectCard);
            effectCard.applyEffect(ai, board.getFighter(FighterRole.PLAYER), board);
            ai.dedectCardCosts(effectCard.getCardCost());
        } else {
            aiBaseAttack(board, ai);
        }
    }
    private void executeDefensePhase(Board board, Fighter ai) {
        Fighter player = board.getFighter(FighterRole.PLAYER);
        boolean isAiFourthActionAfPowerNap = board.getActionsSincePowerNap(player) == 4;
        if (isAiFourthActionAfPowerNap && board.getCurrentTurn() >= 5) {
            Card defenseCard = findBestDefenseCard(ai, board);
            if (defenseCard != null) {
                defenseCard.applyEffect(ai, player, board);
                ai.getHand().getCards().remove(defenseCard);
                ai.dedectCardCosts(defenseCard.getCardCost());
                return;
            }
        }
        if (ai.getPosition().isAdvanced()) {
            ai.getPosition().setAdvanced(false);
            return;
        }
        Card effectCard = findValidCardEffectCard(ai, 20, 6, false);
        if (effectCard != null) {
            effectCard.applyEffect(ai, player, board);
            ai.getHand().getCards().remove(effectCard);
            ai.dedectCardCosts(effectCard.getCardCost());
        }

    }

    private Card findValidCardEffectCard(Fighter ai, int costThreshold, int remainingThreshold, boolean isMinCost) {
        for (Card card : ai.getHand().getCards()) {
            if (!card.getCardType().isEffectType() || ai.getCardCost() < card.getCardCost()) {
                continue;
            }

            int remaining = ai.getCardCost() - card.getCardCost();
            boolean costCondition = isMinCost ? (ai.getCardCost() >= costThreshold) : (ai.getCardCost() < costThreshold);
            if (costCondition && remaining >= remainingThreshold) {
                return card;
            }
        }
        return null;
    }
    private void aiBaseAttack(Board board, Fighter ai) {
        Fighter player = board.getFighter(FighterRole.PLAYER);
        int phases = board.isPowerNapActive(ai) ? 4 : 3;

        player.receiveRawDamage(phases);
        ai.updateCardcost(phases, true);
    }
    private Card findBestDefenseCard(Fighter ai, Board board) {
        Card bestCard = null;
        for (Card card : ai.getHand().getCards()) {
            if  (card.getCardType().isDefenseType() && ai.getCardCost() >= card.getCardCost()
                    && (bestCard == null || card.getIndex(board.getCardManager().getAllCards()) 
                    < bestCard.getIndex(board.getCardManager().getAllCards()))) {
                bestCard = card;
            }
        }
        return bestCard;
    }
    /**
     * add attack card Damage to total attack cards damage.
     * @param damage the amount of damage to add
     */
    public void addAttackCardDamage(int damage) {
        this.totalAttackCardsDamage += damage;
    }
}
