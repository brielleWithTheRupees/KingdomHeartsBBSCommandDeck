import components.standard.Standard;

/** Command Deck Kernel interface. */
public interface CommandDeckKernel extends Standard<CommandDeck> {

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
     * Removes {@code skill} from {@code this} {@code quanitity} times.
     * @param skill
     *          the new skill to be added
     * @param amount
     *          the number of skills to be removed
     *
     * @updates this
     * @return the skill removed
     * @updates this
     * @requires skill is in DOMAIN(this)
     * @ensures {@code this = #this \ <skill>}
     */
    CommandBuilder removeFromDeck(CommandBuilder skill, int amount);

    /**
     * Reports the quantity associated with {@code s} in {@code this}.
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
     * Upgrades the skill depending on the name.
     * @param s
     *      the skill to be upgraded
     *
     *  @return upgraded skill
     */
    CommandBuilder upgrade(CommandBuilder s);

}
