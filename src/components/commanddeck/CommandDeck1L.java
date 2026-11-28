package components.commanddeck;

import java.util.HashMap;
import java.util.Map;

/**
 * {@code CommandDeck} represented as a {@code Map} with implementations of
 * primary methods.
 *
 * @convention <pre>
 * [all characters of $this.rep are '0' through '9']  and
 * [$this.rep does not start with '0']
 * </pre>
 * @correspondence <pre>
 * this = [if $this.rep = "" then 0
 *         else the decimal number whose ordinary depiction is $this.rep]
 * </pre>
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
        this.deck = new HashMap<>();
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
    public CommandBuilder removeFromDeck(CommandBuilder skill) {
        // need to assert staments that the value for this key is greater than or equal to 2 and that the key exists
        int quantity = this.deck.get(skill);

        // we remove two pairs from this, if the wuanity is greater than 2 for that skill, subtract 2 from the value and leave it
        // if it is == 0 after removing too, remove the skill completely from the map
        int skillsLeft = quantity - 2;
        if (skillsLeft > 0) {
            this.deck.replace(skill, skillsLeft);
        } else if (skillsLeft == 0) {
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
        return this.deck.get(s);
    }

    /**
     * Reports the number of unique skills in {@code this}.
     *
     * @return the size of {@code this}
     * @ensures length = |this|
     */
    @Override
    public int numOfSkills() {
        return this.deck.size();
    }

    /**
     *
     * @param index
     * @return skill at specified index
     */
    @Override
    public CommandBuilder skillAt(int index) {
        int currentIndex = 0;
        CommandBuilder foundSkill = null;

        for (CommandBuilder skill : this.deck.keySet()) {
            if (currentIndex == index) {
                return skill;
            }
            currentIndex++;
        }
       throw new IndexOutOfBoundsException();
    }


    /*
     * Standard methods ---------------------------------------------------------
     */

    @Override
    public final void clear() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'clear'");
    }

    @Override
    public final CommandDeck newInstance() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException(
                "Unimplemented method 'newInstance'");
    }

    @Override
    public final void transferFrom(CommandDeck arg0) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'transferFrom'");
    }


}
