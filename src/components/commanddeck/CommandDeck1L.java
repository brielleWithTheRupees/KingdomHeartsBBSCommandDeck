package components.commanddeck;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * {@code CommandDeck} represented as a {java.util.Map} with implementations of
 * primary methods.
 *
 * @convention <pre>
 * Skills are only considered max level if if it 3.
 * <K> is CommandBuilder skill object and <V> is the quantity of that specific skill
 * </pre>
 * @correspondence
 * this = [value of $this]
 *
 *
 * @author Azariah Evans
 */
public class CommandDeck1L extends CommandDeckSecondary {

    /**
     * Private members.
     */
    private Map<CommandBuilder, Integer> deck;

    /**
     * Creator of initial representation.
     */
    private void createNewRep() {
        // create string object
        this.deck = new HashMap<CommandBuilder, Integer>();
    }

    /*
     * Constructors -----------------------------------------------------------
     */

    /**
     * No-argument constructor.
     */
    public CommandDeck1L() {
        this.createNewRep();
    }

    /*
     * Standard methods ---------------------------------------------------------
     */

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final CommandDeck newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public final void transferFrom(CommandDeck arg0) {
        assert arg0 != null : "Violation of: source is not null";
        assert arg0 != this : "Violation of: source is not this";
        assert arg0 instanceof CommandDeck1L
        : "Violation of: source is of dynamic type Map1L<?,?>";

        /*
         * This cast cannot fail since the assert above would have stopped
         * execution in that case: source must be of dynamic type Map2<?,?>, and
         * the ?,? must be K,V or the call would not have compiled.
         */
        CommandDeck1L localSource =
        (CommandDeck1L) arg0;
        this.deck = localSource.deck;
        localSource.createNewRep();
    }

    /*
     * Kernel methods ---------------------------------------------------------
     */

    /**
     * Adds {@code skill} to the end of {@code this}. If {@code skill} is already in
     * {@code this}. updates the existing entry
     *
     * @param skill
     *          the new skill to be added
     * @updates this
     * @ensures {@code this = #this union <skill>}
     */
    @Override
    public void addToDeck(CommandBuilder skill) {
        assert skill != null : "Violation of: skill is not null";

        if (this.deck.containsKey(skill)) {
            int currentQuantity = this.deck.get(skill);
            this.deck.put(skill, currentQuantity + 1);
        } else {
            this.deck.put(skill, 1); // create new entry for a skill
        }
    }

    /**
     * Removes a pair of {@code skill} from {@code this}.
     *
     * @param skill
     *          the new skill to be added
     *
     * @updates this
     * @return the skill removed
     * @updates this
     * @requires skill is in DOMAIN(this)
     * @requires quantity of skill >= 2
     * @ensures {@code this = #this \ <skill>}
     */
    @Override
    public CommandBuilder removePairFromDeck(CommandBuilder skill) {
        assert skill != null : "Violation of: key is not null";
        assert this.contains(skill) : "Violation of: skill exists";
        assert this.quantity(skill) >= 2 : "Violation of: skill quantity < 2";
        assert this.numOfSkills() > 0 : "Violation of: this has more than 1 skill";

        /*  we remove two pairs from this, if the wuanity is greater than 2 for
        that skill, subtract 2 from the value and leave it. if it is == 0 after
        removing too, remove the skill completely from the map.
        */
        int quantity = this.deck.get(skill);
        int skillsLeft = quantity - 2;

        if (quantity > 2) {
            this.deck.replace(skill, skillsLeft);
        } else {
            this.deck.remove(skill);
        }

        return skill;
    }

    /**
     * Removes a single {@code skill} from {@code this}.
     *
     * @param skill
     *          the new skill to be added
     *
     * @updates this
     * @return the skill pair removed
     * @updates this
     * @requires skill is in DOMAIN(this)
     * @requires quantity of skill > 0
     * @ensures {@code this = #this \ <skill>}
     */
    @Override
    public CommandBuilder removeFromDeck(CommandBuilder skill) {
        assert skill != null : "Violation of: key is not null";
        assert this.contains(skill) : "Violation of: skill exists";
        assert this.quantity(skill) > 0 : "Violation of: skill quantity < 2";
        assert this.numOfSkills() > 0 : "Violation of: this has more than 1 skill";

        /*  we remove one skill from this */
        int quantity = this.deck.get(skill);
        int skillsLeft = quantity - 1;

        if (skillsLeft > 0) {
            this.deck.replace(skill, skillsLeft);
        } else {
            this.deck.remove(skill);
        }

        return skill;
    }

    /**
     * Reports the quantity associated with {@code s} in {@code this}.
     * Similar to value in Map.
     *
     * @param s
     *            the name of a skill pair that exists in {@code this}
     * @return the quantity associated with skill
     *
     * @requires key is in DOMAIN(this)
     * @ensures (skill, quantity) is in this
     */
    @Override
    public int quantity(CommandBuilder s) {
        return this.deck.get(s); // ONLY counts how many of that skill there are
    }

    /**
     * Reports the number of unique skills in {@code this}.
     *
     * @return the size of {@code this}
     * @ensures length = |this|
     */
    @Override
    public int numOfSkills() {
        return this.deck.size(); // returns amount of unique skills
    }

    /**
     * Reports whether skill exists in this.
     *
     * @param skill
     *            the skill to check
     * @return whether skill exists in this
     * @ensures contains = (skill is in DOMAIN(this))
     */
    @Override
    public boolean contains(CommandBuilder skill) {
        return this.deck.containsKey(skill);
    }

    /**
     * @return iterator of type CommandBuilder
     */
    @Override
    public Iterator<CommandBuilder> iterator() {
        return this.deck.keySet().iterator();
    }

}
