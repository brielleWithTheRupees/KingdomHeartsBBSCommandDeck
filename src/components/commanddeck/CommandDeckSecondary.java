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
     * @requires s is in DOMAIN(this)
     */
    @Override
    public void fuse(CommandBuilder s) {
        int requiredLevel = 3;
        int requiredQuan = 2;

        // to fuse, the level must be 3 and there must be two pairs
        if (s.level() == requiredLevel && this.quantity(s) >= requiredQuan) {

            // remove two copies from this
            this.removeFromDeck(s);

            // create upgraded skill
            CommandBuilder upgradedSkill = this.upgrade(s);

            // put back
            this.addToDeck(upgradedSkill);

        }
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
