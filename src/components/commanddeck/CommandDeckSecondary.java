package components.commanddeck;

/** Secondary class. */
public abstract class CommandDeckSecondary implements CommandDeck {

    /**
     * Fuses two of the same skills contained in {@code this}, into a stronger skill.
     *
     * @param s
     *      the name of a skill pair that exists in {@code this}
     *
     * @ensures |this| = |#this| - 1
     */
    @Override
    public void fuse(CommandBuilder s) {

    }

    /**
     * Reports the level of the skill.
     *
     * @param s
     *      the name of a skill pair that exist in {@code this}
     *
     * @requires s is in DOMAIN(this)
     * @return level of skill
     */
    @Override
    public int level(CommandBuilder s) {
        return 0;
    }

    /**
     * Reports the level of the skill.
     *
     * @param s
     *      the name of a skill pair that is to be upgraded
     *
     * @return a new skill
     */
    @Override
    public CommandBuilder upgrade(CommandBuilder s) {

        return s;
    }

}
