package components.commanddeck;

/**
 * CommandDeck interface.
 */
public interface CommandDeck extends CommandDeckKernel {

    /**
     * Fuses two of the same skills contained in {@code this}, into a stronger skill.
     *
     * @param s
     *      the name of a skill pair that exists in {@code this}
     *
     * @ensures |this| = |#this| - 1
     */
    void fuse(CommandBuilder s);

    /**
     * Reports the level of the skill.
     *
     * @param s
     *      the name of a skill pair that exist in {@code this}
     *
     * @requires s is in DOMAIN(this)
     * @return level of skill
     */
    int level(CommandBuilder s);

    /**
     * Reports the level of the skill.
     *
     * @param s
     *      the name of a skill pair that is to be upgraded
     *
     * @return the new skill name
     */
    String upgrade(CommandBuilder s);

    /**
     *  Measures the equality of two objects.
    */
    @Override
    boolean equals(Object obj);

    /**
     * Turns this into a string representation of the model.
    */
    @Override
    String toString();

    /**
     * @return the hash code
    */
    @Override
    int hashCode();

}
