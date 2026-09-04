package edu.kit.kastel.commands;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Card;
import edu.kit.kastel.model.card.AttackCard;
import edu.kit.kastel.model.card.DefenseCard;
import edu.kit.kastel.model.card.EffectCard;
import edu.kit.kastel.model.card.CardType;
import java.util.List;
/**
 * Implements the list card command.
 * @author uoycg
 */
public class ListCardCommand extends Command {
    private static final String COMMAND_NAME = "list card";
    private static final String COMMAND_REGEX = "list card";
    /**
     * Creates a new list card command object.
     * @param cmHandler command handler
     * @param board board instance
     */
    public ListCardCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        List<Card> cards = board.getCardManager().getAllCards();
        if (cards == null || cards.isEmpty()) {
            throw new InvalidCommandArgumentException("ERROR: No cards defined.");
        }
        for (int i = 0; i < cards.size(); i++) {
            Card card = cards.get(i);
            String formattedIndex = String.format("%03d", i);
            String formattedName  = String.format("%-12s", card.getName());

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
                        case DAMAGE -> type.getKey() + " " + effectCard.getValue();
                        default -> type.getKey();
                    };
                }
                case DefenseCard defenseCard -> defenseCard.getCardType().getKey();
                default -> "";
            };

            System.out.printf("%s %s %s Acc:%d CC:%d%n",
                formattedIndex,
                formattedName,
                typeSpec,
                card.getAccuracy(),
                card.getCardCost());
        }
    }
}
