package components.commanddeck;

import java.util.Iterator;

import components.standard.Standard;

/** Command Deck Kernel interface. */
public interface CommandDeckKernel extends Standard<CommandDeck>,
Iterable<CommandBuilder> {

    /**
     * Adds {@code skill} to the end of {@code this}. If {@code skill} is already in
     * {@code this}. updates the existing entry
     *
     * @param skill
     *          the new skill to be added
     * @updates this
     * @ensures {@code this = #this union <skill>}
     */
    void addToDeck(CommandBuilder skill);

    /**
     * Removes a pair of {@code skill} from {@code this}.
     *
     * @param skill
     *          the new skill to be added
     *
     * @updates this
     * @return the skill pair removed
     * @updates this
     * @requires skill is in DOMAIN(this)
     * @requires quantity of skill >= 2
     * @ensures {@code this = #this \ <skill>}
     */
    CommandBuilder removePairFromDeck(CommandBuilder skill);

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
    CommandBuilder removeFromDeck(CommandBuilder skill);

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
    int quantity(CommandBuilder s);

    /**
     * Reports the number of unique skills in {@code this}.
     *
     * @return the size of {@code this}
     * @ensures length = |this|
     */
    int numOfSkills();

    /**
     * Reports whether skill exists in this.
     *
     * @param skill
     *            the skill to check
     * @return whether skill exists in this
     * @ensures contains = (skill is in DOMAIN(this))
     */
    boolean contains(CommandBuilder skill);

    /**
     * @return iterator of type CommandBuilder
     */
    @Override
    Iterator<CommandBuilder> iterator();

}
