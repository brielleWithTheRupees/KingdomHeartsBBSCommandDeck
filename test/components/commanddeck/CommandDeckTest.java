package components.commanddeck;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Class for test cases. */
public class CommandDeckTest {

    /** Test for remove pair. */
    @Test
    public void testRemoveOneSkill() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("CURA", 1));
        a.addToDeck(new CommandBuilder("CURAGA", 2));
        a.addToDeck(new CommandBuilder("CURE", 3));

        CommandDeck expected = new CommandDeck1L();
        expected.addToDeck(new CommandBuilder("CURE", 3));
        expected.addToDeck(new CommandBuilder("CURA", 1));
        expected.addToDeck(new CommandBuilder("CURAGA", 2));

        a.removeFromDeck(new CommandBuilder("CURE", 3));
        assertEquals(expected, a);
    }

    /** Test for remove pair. */
    @Test
    public void testRemoveTwoSkill() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("CURA", 1));
        a.addToDeck(new CommandBuilder("CURAGA", 2));
        a.addToDeck(new CommandBuilder("CURE", 3));

        CommandDeck expected = new CommandDeck1L();
        expected.addToDeck(new CommandBuilder("CURA", 1));
        expected.addToDeck(new CommandBuilder("CURAGA", 2));

        // lets completely get rid of CURE
        a.removeFromDeck(new CommandBuilder("CURE", 3));
        a.removeFromDeck(new CommandBuilder("CURE", 3));

        assertEquals(expected, a);
    }

    /** Test for removing one pair quantityt > 4. */
    @Test
    public void testRemoveOnePair() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("CURA", 1));
        a.addToDeck(new CommandBuilder("CURAGA", 2));
        a.addToDeck(new CommandBuilder("CURE", 3));

        CommandDeck expected = new CommandDeck1L();
        expected.addToDeck(new CommandBuilder("CURA", 1));
        expected.addToDeck(new CommandBuilder("CURAGA", 2));

        a.removePairFromDeck(new CommandBuilder("CURE", 3));
        assertEquals(expected, a);
    }

    /** Test for remove pair wiht skill quanbity of 3. */
    @Test
    public void testRemovePairSameSkill() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("CURE", 3));

        CommandDeck expected = new CommandDeck1L();
        expected.addToDeck(new CommandBuilder("CURE", 3));

        // lets completely get rid of CURE
        a.removePairFromDeck(new CommandBuilder("CURE", 3));

        assertEquals(expected, a);
    }

    /** Test for remove pair resulting in empty deck. */
    @Test
    public void testRemovePairEmpty() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("CURE", 3));

        CommandDeck expected = new CommandDeck1L();

        // lets completely get rid of CURE
        a.removePairFromDeck(new CommandBuilder("CURE", 3));

        assertEquals(expected, a);
    }

}
