package edu.kit.kastel.commands;
import java.util.List;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Card;
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.Board.FighterRole;
import edu.kit.kastel.model.card.AttackCard;
import edu.kit.kastel.model.card.EffectCard;
import edu.kit.kastel.model.card.DefenseCard;
import edu.kit.kastel.model.card.CardType;
/**
 * Implements Hand command.
 * @author uoycg
 */
public class HandCommand extends Command {
    private static final String COMMAND_NAME = "hand";
    private static final String COMMAND_REGEX = "hand";
    /**
     * Creates a new hand command object.
     * @param cmhandler command Handler
     * @param board board instance
     */
    public HandCommand(CommandHandler cmhandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmhandler, board);
    }
    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        if (commandArguments.length > 0) {
            throw new InvalidCommandArgumentException("ERROR: The hand command takes no argument");
        }
        Fighter player = board.getFighter(FighterRole.PLAYER);
        List<Card> handCards = player.getHand().getCards();

        if (handCards.isEmpty()) {
            System.out.println("-- no cards --");
            return;
        }

        for (Card card : handCards) {
            String paddedName = String.format("%-10s", card.getName());
            String paddedCost = String.format("%2d", card.getCardCost());

            String typeSpec = switch (card) {
                case AttackCard attackCard -> {
                    CardType type = attackCard.getCardType();
                    yield switch (type) {
                        case MELEE, DISTANCE -> type.getKey() + " D:" + attackCard.getDamage();
                        default -> type.getKey();
                    };
                }
                case EffectCard effectCard -> {
                    CardType type = effectCard.getCardType();
                    yield switch (type) {
                        case DAMAGE -> type.getKey()  + " " + effectCard.getValue();
                        default -> type.getKey();
                    };
                }
                case DefenseCard defenseCard -> defenseCard.getCardType().getKey();
                default -> "";
            };
            System.out.println(paddedName + " " + paddedCost + " " + typeSpec);
        }
    }
}
