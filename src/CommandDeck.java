import components.standard.Standard;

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
     * Checks if the skill {@code s} exists as a pair in {@code this}.
     *
     * @param s
     *      the name of a skill pair that exists in {@code this}
     *
     * @return true iff {@code this} contains 2 or more skills of {@code s}
     */
    boolean hasSkillPair(CommandBuilder s);


}
