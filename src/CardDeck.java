import components.commanddeck.CommandBuilder;
import components.commanddeck.CommandDeck;
import components.commanddeck.CommandDeck1L;

/** Use case that simulates drawing cards from a deck. */
public class CardDeck {

    /** Representation. */
    private CommandDeck deck;

    /** Constuctor. */
    public CardDeck() {
        this.deck = new CommandDeck1L();
    }

    /** Draws a card from a standard deck. */
    public void drawExistingCard() {
        this.deck.removeFromDeck(new CommandBuilder("FIRE", 1));
    }

    /** Removes a kinown playing card from a standard deck. */
    public void removeFromDeckCard() {
        this.deck.removeFromDeck(new CommandBuilder("FIRE", 1));
    }

}
