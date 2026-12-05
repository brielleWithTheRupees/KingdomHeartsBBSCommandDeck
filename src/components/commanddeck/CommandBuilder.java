package components.commanddeck;
/** Class for CommandBuilder. */
public class CommandBuilder {

    /**
    * @param name
    *      the name of the skill
    * @param level
    *      the level of the skill
    *
    */
    record Command(String name, int level) { }

    /**
    * @param name
    *      the name of the skill
    * @param level
    *      the level of the skill
    *
    */
    private final Command command;

    /**
    * @param name
    *      the name of the skill
    * @param level
    *      the level of the skill
    *
    */
    public CommandBuilder(String name, int level) {
        this.command = new Command(name, level);
    }

    /**
     * @return level of skill
     */
    public final int level() {
        return this.command.level();
    }

    /**
     * @return name of skill
     */
    public final String name() {
        return this.command.name();
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }

        if (!(obj instanceof CommandBuilder)) {
            return false;
        }

        CommandBuilder other = (CommandBuilder) obj;

        return this.command.equals(other.command);
    }

    @Override
    public final int hashCode() {
        return this.command.hashCode();
    }

}
