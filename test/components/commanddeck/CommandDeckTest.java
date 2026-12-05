package components.commanddeck;

import org.junit.Test;

public class CommandDeckTest {

    @Test
    public void testFuse() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("CURA", 1));
        a.addToDeck(new CommandBuilder("CURAGA", 2));
        a.addToDeck(new CommandBuilder("CURE", 3));



    }
}
