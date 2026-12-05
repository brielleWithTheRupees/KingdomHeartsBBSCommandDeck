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
     * @requires s.level() == 3 and quantity(s) >= 2
     */
    @Override
    public void fuse(CommandBuilder s) {
        final int requiredLevel = 3;
        int requiredQuan = 2;

        // to fuse, the level must be 3 and there must be two pairs
        if (s.level() == requiredLevel && this.quantity(s) >= requiredQuan) {

            // remove two copies from this
            this.removePairFromDeck(s);

            // create upgraded skill
            String upgradedSkillName = this.upgrade(s);

            CommandBuilder upgradedSkill = new CommandBuilder(upgradedSkillName, 0);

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
        return s.level();
    }

    /**
     * Reports the level of the skill.
     *
     * @param s
     *      the skill pair that is to be upgraded
     *
     * @return a new skill
     */
    @Override
    public String upgrade(CommandBuilder s) {

        // skil progression
        switch (s.name()) {
            case "CURE":
               return "CURA";
            case "CURA":
                return "CURAGA";
            case "FIRE":
                return "FIRA";
            case "FIRA":
                return "FIRAGA";
            case "THUNDER":
                return "THUNDARA";
            case "THUNDARA":
                return "THUNDAGA";
            default:
                throw new IllegalArgumentException("Unknown skill: " + s.name());
        }

    }

    /**
     * Turns this into a string representation of the model.
    */
    @Override
    public String toString() {

        // representation {(CURE, 1): 3}
        StringBuilder rep = new StringBuilder("{");
        int count = 0;

        for (CommandBuilder skill : this) {
            rep.append("(");
            rep.append(skill.name());
            rep.append(", ");
            rep.append(skill.level());
            rep.append("): ");
            rep.append(this.quantity(skill));

            count++;

            if (count < this.numOfSkills()) {
                rep.append(", ");
            }
        }

        rep.append("}");
        return rep.toString();
    }

    /**
     *  Measures the equality of two objects.
    */
    @Override
    public boolean equals(Object obj) {

        if (obj == null) {
            return false;
        }

        if (!(obj instanceof CommandDeck)) {
            return false;
        }

        CommandDeck q = (CommandDeck) obj;
        
        if (this.numOfSkills() != q.numOfSkills()) {
            return false;
        }

        for (CommandBuilder skill : this) {
            if (!q.contains(skill)) {
                return false;
            }

            if (this.quantity(skill) != q.quantity(skill)) {
                return false;
            }
        }

        return true;
    }

    /**
     * @return the hash code
    */
    @Override
    public int hashCode() {
        return this.numOfSkills();
    }


}
