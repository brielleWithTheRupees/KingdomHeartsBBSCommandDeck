import components.commanddeck.CommandBuilder;
import components.commanddeck.CommandDeck;
import components.commanddeck.CommandDeck1L;

/** Second use case. */
public class EnemyDeck {

    /** Representation. */
    private CommandDeck deck;

    /** Constructor. */
    public EnemyDeck() {
        this.deck = new CommandDeck1L();
    }

    /** Adds an attack command to the enemy's deck. */
    public void addEnemyAttack() {
        this.deck.addToDeck(new CommandBuilder("FIRE", 1));
    }

    /** Removes an attack after the enemy uses it. */
    public void useEnemyAttack() {
        this.deck.removeFromDeck(new CommandBuilder("FIRE", 1));
    }

    /** Removes an attack after the enemy uses it. */
    public void formStrongEnemyAttack(CommandBuilder a) {
        this.deck.fuse(a);
    }

}
