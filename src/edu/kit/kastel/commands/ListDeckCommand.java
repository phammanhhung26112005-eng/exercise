package edu.kit.kastel.commands;

import edu.kit.kastel.exception.InvalidCommandArgumentException;
import edu.kit.kastel.model.Board;
import edu.kit.kastel.model.Fighter;
import edu.kit.kastel.model.card.AttackCard;
import edu.kit.kastel.model.card.CardType;
import edu.kit.kastel.model.card.DefenseCard;
import edu.kit.kastel.model.card.EffectCard;
import edu.kit.kastel.model.Card;

import java.util.List;
/**
 * Implements list deck command.
 * @author uoycg
 */
public class ListDeckCommand extends Command {
    private static final String COMMAND_NAME = "list deck";
    private static final String COMMAND_REGEX = "list deck \\S+";
    /**
     * creates new list deck command.
     * @param cmHandler command handler 
     * @param board board instance
     */
    public ListDeckCommand(CommandHandler cmHandler, Board board) {
        super(COMMAND_NAME, COMMAND_REGEX, cmHandler, board);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCommandArgumentException {
        String name = commandArguments[0];

        Fighter fighter = board.getFighterManager().getFighterInList(name);
        if (fighter == null) {
            throw new InvalidCommandArgumentException("ERROR: Figher unknow.");
        }
        List<Card> cards = board.getFighterManager().getDeckCards(name);
        if (cards.isEmpty()) {
            System.out.printf("No deck for %s.%n", name);
            return;
        }

        System.out.printf("Deck for %s - %d cards:%n", name, cards.size());
        for (Card card : cards) {
            int index = board.getCardManager().getAllCards().indexOf(card);
            String formattedIndex = String.format("%03d", index);
            String formattedName = String.format("%-12s", card.getName());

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
