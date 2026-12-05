package components.commanddeck;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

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

        CommandBuilder removed = a.removeFromDeck(new CommandBuilder("CURE", 3));

        assertEquals(expected, a);
        assertEquals(new CommandBuilder("CURE", 3), removed);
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
        expected.addToDeck(new CommandBuilder("CURE", 3));

        // lets completely get rid of CURE
        a.removeFromDeck(new CommandBuilder("CURE", 3));
        a.removeFromDeck(new CommandBuilder("CURAGA", 2));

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

    /* Test for  addToDeck */

   /** Test adding a skill to an empty deck. */
    @Test
    public void testAddToEmptyDeck() {
        CommandDeck a = new CommandDeck1L();
        CommandBuilder skill = new CommandBuilder("CURE", 3);
        a.addToDeck(skill);

        assertTrue(a.contains(skill));
        assertEquals(1, a.quantity(skill));
        assertEquals(1, a.numOfSkills());
    }

    /** Test adding a duplicate skill. */
    @Test
    public void testAddExistingSkill() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("CURE", 3));

        assertEquals(2, a.quantity(new CommandBuilder("CURE", 3)));
        assertEquals(1, a.numOfSkills());
    }

    /** Test adding a different skill to a nonempty deck. */
    @Test
    public void testAddDifferentSkill() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("FIRE", 2));

        assertEquals(1, a.quantity(new CommandBuilder("CURE", 3)));
        assertEquals(1, a.quantity(new CommandBuilder("FIRE", 2)));
        assertEquals(2, a.numOfSkills());
    }

    /** Test adding skills with the same name but different levels. */
    @Test
    public void testAddDifferentLevel() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 1));
        a.addToDeck(new CommandBuilder("CURE", 3));

        assertEquals(1, a.quantity(new CommandBuilder("CURE", 1)));
        assertEquals(1, a.quantity(new CommandBuilder("CURE", 3)));
        assertEquals(2, a.numOfSkills());
    }

    /* Quantity Tests */

    /** Test quanity on skill with two separate levels. */
    @Test
    public void testQuantity1() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 1));
        a.addToDeck(new CommandBuilder("CURE", 3));

        assertEquals(1, a.quantity(new CommandBuilder("CURE", 1)));
        assertEquals(1, a.quantity(new CommandBuilder("CURE", 3)));

    }

    /* Contains Tests */

    /** Test contains on a skill that exist. */
    @Test
    public void testContainsTrue() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 1));

        boolean result = a.contains(new CommandBuilder("CURE", 1));
        assertEquals(true, result);

    }

    /** Test contains on a skill that DNE. */
    @Test
    public void testContainsFalse() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 1));

        boolean result = a.contains(new CommandBuilder("FIRE", 1));
        assertEquals(false, result);
    }

    /* Fuse Tests */

    /** Test fuse for valid levels. */
    @Test
    public void testFuse1() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("CURA", 3));
        a.addToDeck(new CommandBuilder("CURE", 3));

        CommandDeck expected = new CommandDeck1L();
        expected.addToDeck(new CommandBuilder("CURA", 3));
        expected.addToDeck(new CommandBuilder("CURA", 1));

        a.fuse(new CommandBuilder("CURE", 3));

        assertEquals(expected, a);
    }

    /** Test fuse with invalid skill level. */
    @Test
    public void testFuseInvalid() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 2));
        a.addToDeck(new CommandBuilder("CURA", 3));
        a.addToDeck(new CommandBuilder("CURE", 2));

        CommandDeck expected = new CommandDeck1L();
        expected.addToDeck(new CommandBuilder("CURE", 2));
        expected.addToDeck(new CommandBuilder("CURA", 3));
        expected.addToDeck(new CommandBuilder("CURE", 2));

        a.fuse(new CommandBuilder("CURE", 2));

        assertEquals(expected, a);
    }

    /* Test Level */

    /** Test skill reporting. */
    @Test
    public void testLevel() {
        CommandDeck a = new CommandDeck1L();
        CommandBuilder skill = new CommandBuilder ("CURE", 3);
        a.addToDeck(skill);
        assertEquals(3, a.level(skill));
    }

    /* Tests for upgrade */

    /** Test upgrading cure skills. */
    @Test
    public void testUpgradeCure() {
        CommandDeck a = new CommandDeck1L();

        assertEquals("CURA",
                a.upgrade(new CommandBuilder("CURE", 3)));
        assertEquals("CURAGA",
                a.upgrade(new CommandBuilder("CURA", 3)));
    }

    /** Test upgrading cure skills. */
    @Test
    public void testUpgradeFire() {
        CommandDeck a = new CommandDeck1L();

        assertEquals("FIRA",
                a.upgrade(new CommandBuilder("FIRE", 3)));
        assertEquals("FIRAGA",
                a.upgrade(new CommandBuilder("FIRA", 3)));
    }

    /** Test upgrading thunder skills. */
    @Test
    public void testUpgradeThunder() {
        CommandDeck a = new CommandDeck1L();

        assertEquals("THUNDARA",
                a.upgrade(new CommandBuilder("THUNDER", 3)));
        assertEquals("THUNDAGA",
                a.upgrade(new CommandBuilder("THUNDARA", 3)));
    }

    /** Test toString on an empty deck. */
    @Test
    public void testToStringEmpty() {
        CommandDeck a = new CommandDeck1L();

        assertEquals("{}", a.toString());
    }

    /** Test toString with unique skill. */
    @Test
    public void testToStringOneSkill() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("CURE", 3));

        assertEquals("{(CURE, 3): 2}", a.toString());
    }

    /** Test toString with multiple unique skills. */
    @Test
    public void testToStringMultipleSkills() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("FIRE", 1));

        String result = a.toString();

        assertTrue(result.equals("{(CURE, 3): 1, (FIRE, 1): 1}")
                || result.equals("{(FIRE, 1): 1, (CURE, 3): 1}"));
    }


    /* Equals tests */

    /** Test equuality between empty decks. */
    @Test public void testEqualsEmpty() {
        CommandDeck a = new CommandDeck1L();
        CommandDeck b = new CommandDeck1L();

        assertEquals(a, b);
    }

    /** Test equuality between empty decks. */
    @Test public void testEqualsIdentical() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE",3 ));
        a.addToDeck(new CommandBuilder("FIRE",1));

        CommandDeck b = new CommandDeck1L();
        b.addToDeck(new CommandBuilder("FIRE",1));
        b.addToDeck(new CommandBuilder("CURE",3));

        assertEquals(a, b);
        assertEquals(b, a);
    }

    /** Test equlity with different quantity same skill. */
    @Test
    public void testEqualsDifferentQuantity() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE",3 ));
        a.addToDeck(new CommandBuilder("CURE",3));

        CommandDeck b = new CommandDeck1L();
        b.addToDeck(new CommandBuilder("CURE",3));

        assertFalse(a.equals(b));
    }

    /** Test equality with different deck sizes. */
    @Test
    public void testEqualsDifferentSizes() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("CURE", 3));

        CommandDeck b = new CommandDeck1L();

        assertFalse(a.equals(b));
    }

    /** Test transferFrom between two nonempty decks. */
    @Test
    public void testTransferFromNonEmpty() {
        CommandDeck a = new CommandDeck1L();
        a.addToDeck(new CommandBuilder("FIRE", 1));

        CommandDeck b = new CommandDeck1L();
        b.addToDeck(new CommandBuilder("CURE", 3));
        b.addToDeck(new CommandBuilder("CURE", 3));

        CommandDeck expected = new CommandDeck1L();
        expected.addToDeck(new CommandBuilder("CURE", 3));
        expected.addToDeck(new CommandBuilder("CURE", 3));

        a.transferFrom(b);

        assertEquals(expected, a);
        assertEquals(0, b.numOfSkills());
    }

    /** Test transferFrom with an empty destination. */
    @Test
    public void testTransferFromEmptyDestination() {
        CommandDeck a = new CommandDeck1L();
        CommandDeck b = new CommandDeck1L();

        CommandBuilder skill = new CommandBuilder("CURE", 3);
        b.addToDeck(skill);

        a.transferFrom(b);

        assertEquals(1, a.numOfSkills());
        assertTrue(a.contains(skill));
        assertEquals(1, a.quantity(skill));
        assertEquals(0, b.numOfSkills());
    }

    /** Test newInstance on empty deck. */
    @Test
    public void testNewInstance() {
        CommandDeck a = new CommandDeck1L();
        CommandDeck b = a.newInstance();

        assertEquals(0, b.numOfSkills());
        assertEquals(a.getClass(), b.getClass());
    }

    /** Test newInstance on a nonempty deck. */
    @Test
    public void testNewInstanceNonEmpty() {
        CommandDeck a = new CommandDeck1L();

        a.addToDeck(new CommandBuilder("CURE", 3));

        CommandDeck b = a.newInstance();

        assertEquals(0, b.numOfSkills());
        assertEquals(1, a.numOfSkills());
        assertEquals(a.getClass(), b.getClass());
    }

    /** Test clearing an empty deck. */
    @Test
    public void testClearEmpty() {
        CommandDeck a = new CommandDeck1L();
        a.clear();

        assertEquals(0, a.numOfSkills());
    }

    /** Test clearing a deck with multiple skills. */
    @Test
    public void testClearMultipleSkills() {
        CommandDeck a = new CommandDeck1L();

        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("CURE", 3));
        a.addToDeck(new CommandBuilder("FIRE", 1));
        a.addToDeck(new CommandBuilder("THUNDER", 2));
        a.clear();

        CommandDeck expected = new CommandDeck1L();

        assertEquals(expected, a);
        assertEquals(0, a.numOfSkills());
    }

}

