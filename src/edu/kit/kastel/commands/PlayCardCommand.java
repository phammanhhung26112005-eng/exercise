package edu.kit.kastel.commands;


import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Board.FighterRole;
import edu.kit.kastel.model.Card;
import edu.kit.kastel.model.card.CardType;

/**
 * Implements play card command.
 * @author uoycg
 */
public class PlayCardCommand extends Command {
    private static final String COMMAND_NAME = " ";
    private static final String COMMAND_REGEX = "[a-zA-Z0-9\\-]+";
    /**
     * creates new play card command object.
     * @param cmHandler command handler
     * @param board board instance
     */
    public PlayCardCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        if (commandArguments.length != 1) {
            throw new InvalidCommandArgumentException("ERROR: Invalid argument");
        }
        String cardName = commandArguments[0];

        Fighter player = board.getFighter(FighterRole.PLAYER);
        Card cardToPlay = board.getCardManager().getCardInHand(player, cardName);
        if (cardToPlay == null) {
            throw new InvalidCommandArgumentException("ERROR: Card not found.");
        }

        boolean isAttackingPhase = board.isPlayerAttacking();
        validateCardForPhase(cardToPlay, isAttackingPhase);

        if (cardToPlay.getCardCost() > player.getCardCost()) {
            throw new InvalidCommandArgumentException("ERROR: Not enough card costs.");
        }
        player.dedectCardCosts(cardToPlay.getCardCost());

        int cardIndex = player.getHand().getCards().indexOf(cardToPlay);
        player.playCard(cardIndex);

        Fighter user = isAttackingPhase ? board.getFighter(FighterRole.ATTACKER) : board.getFighter(FighterRole.DEFENDER);
        Fighter target = isAttackingPhase ? board.getFighter(FighterRole.DEFENDER) : board.getFighter(FighterRole.ATTACKER);

        cardToPlay.applyEffect(user, target, board);

        System.out.println("OK.");
        if (!isAttackingPhase) {
            cmHandler.setLastExecutedDefenseCard(cardToPlay);
        } else {
            cmHandler.setLastExecutedCard(cardToPlay);
        }
    }
    private void validateCardForPhase(Card card, boolean isAttackingPhase) throws InvalidCommandArgumentException {
        CardType type = card.getCardType();

        if (isAttackingPhase && !type.isAttackType() && !type.isEffectType()) {
            throw new InvalidCommandArgumentException("ERROR: Card cannot be played in the attacking phase.");
        } else {
            if (!type.isDefenseType() && !type.isEffectType()) {
                throw new InvalidCommandArgumentException("ERROR: Card cannot be played in the defending phase.");
            }
        }
    }
    
}
