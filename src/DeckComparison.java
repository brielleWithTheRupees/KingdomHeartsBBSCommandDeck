import components.commanddeck.CommandBuilder;
import components.commanddeck.CommandDeck;
import components.commanddeck.CommandDeck1L;

/** Second use case. */
/** Use case that compares two command decks. */
public final class DeckComparison {

    /** Constructor. */
    private DeckComparison() {
    }

    /** Determines whether two command decks are equal.
     * @param first
     *          the first command deck being compared
     * @param second
     *          the first command deck being compared
     * @return if decks are equal
     */
    public static boolean compareDecks(CommandDeck first, CommandDeck second) {
        return first.equals(second);
    }

    /** Displays the result of comparing two decks.
     * @param first
     *          the first command deck being compared
     * @param second
     *          the first command deck being compared
     */
    public static void displayComparison(CommandDeck first,
            CommandDeck second) {
        if (compareDecks(first, second)) {
            System.out.println("The decks are identical.");
        } else {
            System.out.println("The decks are different.");
        }
    }

}
