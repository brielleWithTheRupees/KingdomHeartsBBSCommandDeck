import components.commanddeck.CommandBuilder;
import components.commanddeck.CommandDeck;
import components.commanddeck.CommandDeck1L;

/** Use case that simulates drawing cards as PLAYER  from a deck. */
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

    /** adds attack card to deck. */
    public void addAttackCard() {
        this.deck.addToDeck(new CommandBuilder("THUNDER", 1));
    }

}
