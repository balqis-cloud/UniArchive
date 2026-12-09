import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class HandTest {

    private Hand hand;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUp() {
        hand = new Hand("Player Hand");
        System.setOut(new PrintStream(outContent));
    }

    @After
    public void restoreStream() {
        System.setOut(originalOut);
    }

    @Test
    public void testConstructorAndLabel() {
        assertEquals("Player Hand", hand.getLabel());
        assertTrue(hand.isEmpty());
        assertEquals(0, hand.size());
    }

    @Test
    public void testDisplayEmptyHand() {
        hand.display();
        String output = outContent.toString();
        assertTrue(output.contains("Player Hand:"));
        // empty hand should have no card lines, just the label and blank line
        assertEquals("Player Hand: \n\n", output); // after label + space + newline, then blank line
    }

    @Test
    public void testDisplayWithCards() {
        hand.addCard(new Card(1, 0)); // Ace of Clubs
        hand.addCard(new Card(10, 2)); // 10 of Hearts
        hand.display();
        String output = outContent.toString();
        assertTrue(output.contains("Player Hand:"));
        assertTrue(output.contains("Ace of Clubs"));
        assertTrue(output.contains("10 of Hearts"));
        // Check format: label + ": " then newline, then each card on own line, then blank line
        String[] lines = output.split(System.lineSeparator());
        assertEquals("Player Hand: ", lines[0]);
        assertEquals("Ace of Clubs", lines[1]);
        assertEquals("10 of Hearts", lines[2]);
        assertEquals("", lines[3]); // final blank line
    }

    @Test
    public void testHandInheritsCardCollectionMethods() {
        // Quick check that inherited methods work correctly
        Card c = new Card(5, 1);
        hand.addCard(c);
        assertEquals(1, hand.size());
        assertFalse(hand.isEmpty());
        assertEquals(c, hand.getCard(0));
        assertEquals(c, hand.lastCard());
        assertEquals(c, hand.popCard());
        assertTrue(hand.isEmpty());
    }
}