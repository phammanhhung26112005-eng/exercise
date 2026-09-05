package edu.kit.kastel.ai;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Board.FighterRole;
import edu.kit.kastel.model.card.AttackCard;
import edu.kit.kastel.model.card.CardType;
import edu.kit.kastel.model.Card;
import java.util.List;
/**
 * Represents the offensive strategy.
 * @author uoycg
 */
public class OffensiveStrategy implements AiBehavior {
    @Override
    public void execute(Board board, Fighter ai) {
        if (board.getFighter(FighterRole.ATTACKER) == ai) {
            executeAttackPhase(board, ai);
        } else {
            executeDefensePhase(board, ai);
        }
    }

    private void executeAttackPhase(Board board, Fighter ai) {
        Fighter player = board.getFighter(FighterRole.PLAYER);
        boolean isAiFourthActionAfPowerNap = board.getActionsSincePowerNap(ai) == 4;

        if (isAiFourthActionAfPowerNap && hasAttackCardAvailable(ai)) {
            Card bestCard = findBestAttackCard(ai, board);
            if (bestCard != null && ai.getCardCost() >= bestCard.getCardCost()) {
                bestCard.applyEffect(ai, player, board);
                ai.getHand().getCards().remove(bestCard);
                ai.dedectCardCosts(bestCard.getCardCost());
                board.setAiBehavior(new DefensiveStrategy());
                return;
            }
        }
        boolean isPowerNapActive = board.isPowerNapActive(ai);
        AttackCard targeAttackCard = findCardwithMinDamageAndCostGap(ai, 15, 6);
        if (!isPowerNapActive && targeAttackCard != null) {
            board.startPowerNap(ai);
            return;
        }
        Card effectCard = findValidEffectCard(ai, 20, 5);
        if (effectCard != null) {
            ai.getHand().getCards().remove(effectCard);
            effectCard.applyEffect(ai, player, board);
            ai.dedectCardCosts(effectCard.getCardCost());
            return;
        }
        if (ai.getHand().getCards().size() == 6) {
            Card smalestIndexCard = findPSmallestIdxPlayableCard(ai, board);
            if (smalestIndexCard != null) {
                ai.getHand().getCards().remove(smalestIndexCard);
                smalestIndexCard.applyEffect(ai, player, board);
                ai.dedectCardCosts(smalestIndexCard.getCardCost());
                return;
            }
        }
        aiBaseAttack(board, ai);
    }
    private void executeDefensePhase(Board board, Fighter ai) {
        Fighter player = board.getFighter(FighterRole.PLAYER);
        boolean isAiThirdActionAfPowerNap = board.getActionsSincePowerNap(ai) == 3;

        if (isAiThirdActionAfPowerNap && hasAttackCardAvailable(ai) && ai.getPosition().isAdvanced()) {
            try {
                ai.getPosition().applyMovement("f", player.getPosition());
            } catch (InvalidCommandArgumentException e) {
                System.err.println(e.getMessage());
            }
            return;
        }
        if (!ai.getPosition().isAdvanced()) {
            Card buffCard = findBestMachingBuffCard(ai, board);
            if (buffCard != null) {
                ai.getHand().getCards().remove(buffCard);
                buffCard.applyEffect(ai, player, board);
                ai.dedectCardCosts(buffCard.getCardCost());
            }
        }
    }
    private boolean hasAttackCardAvailable(Fighter ai) {
        for (Card card : ai.getHand().getCards()) {
            if (card.getCardType().isAttackType() && ai.getCardCost() >= card.getCardCost()) {
                return true;  
            }  
        }
        return false;
    }

    private Card findBestAttackCard(Fighter ai, Board board) {
        Card bestCard = null;
        int maxDamage = -1;
        for (Card card : ai.getHand().getCards()) {
            if (ai.getCardCost() >= card.getCardCost()
                && card instanceof AttackCard attackCard) {
                int damage = attackCard.getDamage();
                int index = card.getIndex(board.getCardManager().getAllCards());
                if (damage > maxDamage 
                            || (damage == maxDamage 
                                && (bestCard == null || index < bestCard.getIndex(board.getCardManager().getAllCards())))) {
                    maxDamage = damage;
                    bestCard = card;
                }
            }
        }
        return bestCard;
    }
    private AttackCard findCardwithMinDamageAndCostGap(Fighter ai, int minDamage, int maxCostGap) {
        for (Card card : ai.getHand().getCards()) {
            if (card instanceof AttackCard attackCard && attackCard.getDamage() >= minDamage) {
                int costGap = attackCard.getCardCost() - ai.getCardCost();
                if (costGap <= maxCostGap) {
                    return attackCard;
                }
            }
        }
        return null;
    }

    private Card findValidEffectCard(Fighter ai, int costThreshold, int remainingThreshold) {
        for (Card card : ai.getHand().getCards()) {
            if (card.getCardType().isEffectType() && ai.getCardCost() >= costThreshold
                && ai.getCardCost() >= card.getCardCost()) {
                int remaining = ai.getCardCost() - card.getCardCost();
                if (remaining >= remainingThreshold) {
                    return card;
                }
            }
        }
        return null;
    }
    private Card findPSmallestIdxPlayableCard(Fighter ai, Board board) {
        Card bestCard = null;
        int smallesIdx = Integer.MAX_VALUE;
        List<Card> allCards = board.getCardManager().getAllCards();
        for (Card card : ai.getHand().getCards()) {
            if (ai.getCardCost() >= card.getCardCost() && !card.getCardType().isDefenseType()) {
                int idx = card.getIndex(allCards);
                if (idx < smallesIdx) {
                    smallesIdx = idx;
                    bestCard = card;

                }
            }
        }
        return bestCard;
    }
    private Card findBestMachingBuffCard(Fighter ai, Board board) {
        Card strongestCard =  findBestAttackCard(ai, board);
        if (strongestCard == null) {
            return null;
        }
        List<Card> allCards = board.getCardManager().getAllCards();
        CardType preferredType = getPreferredEffectType(strongestCard);
        if (preferredType != null) {
            Card preferredCard = findCardByTypeAndMinIdx(ai, allCards, preferredType);
            if (preferredCard != null) {
                return preferredCard;
            }
        }
        return findAnyBuffCardByMinIdx(ai, allCards);
    } 
    private CardType getPreferredEffectType(Card strongestCard) {
        if (strongestCard.getCardType() == CardType.DISTANCE) {
            return CardType.ENERGY_BUFF;
        }
        if (strongestCard.getCardType() == CardType.MELEE) {
            return CardType.POWER_BUFF;
        }
        return null;
    }
    private Card findCardByTypeAndMinIdx(Fighter ai, List<Card> allCards, CardType type) {
        Card bestCard = null;
        int smallestIdx = Integer.MAX_VALUE;
        for (Card card : ai.getHand().getCards()) {
            if (card.getCardType() == type && ai.getCardCost() >= card.getCardCost()) {
                int idx = card.getIndex(allCards);
                if (idx < smallestIdx) {
                    smallestIdx = idx;
                    bestCard = card;
                }
            }
        }
        return bestCard;
    }
    private Card findAnyBuffCardByMinIdx(Fighter ai, List<Card> allCards) {
        Card bestCard = null;
        int smallestIdx = Integer.MAX_VALUE;
        for (Card card : ai.getHand().getCards()) {
            if ((card.getCardType() == CardType.ENERGY_BUFF || card.getCardType() == CardType.POWER_BUFF)
                && ai.getCardCost() >= card.getCardCost()) {
                int idx = card.getIndex(allCards);
                if (idx < smallestIdx) {
                    smallestIdx = idx;
                    bestCard = card;
                }
            }
        }
        return bestCard;
    }
    private void aiBaseAttack(Board board, Fighter ai) {
        Fighter player = board.getFighter(FighterRole.PLAYER);
        int phases = board.isPowerNapActive(ai) ? 4 : 3;
        player.receiveRawDamage(phases);
        ai.updateCardcost(phases, true);
    }
}
