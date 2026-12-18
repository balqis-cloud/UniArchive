import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.LinkedList;
import java.util.Queue;

public class PlayerTest {

    // --- Test double for Eights: controls drawCard() ---
    private class TestEights extends Eights {
        private Queue<Card> drawQueue = new LinkedList<>();

        public void enqueueDraw(Card card) {
            drawQueue.add(card);
        }

        @Override
        public Card drawCard() {
            if (drawQueue.isEmpty()) {
                throw new IllegalStateException("No more cards queued in test double");
            }
            return drawQueue.poll();
        }
    }

    private Player player;
    private Hand hand;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUp() {
        player = new Player("Alice");
        hand = player.getHand();
        System.setOut(new PrintStream(outContent));
    }

    @After
    public void restoreStream() {
        System.setOut(originalOut);
    }

    // --- Constructor & basic accessors ---
    @Test
    public void testConstructor() {
        assertEquals("Alice", player.getName());
        assertNotNull(player.getHand());
        assertEquals("Alice", player.getHand().getLabel());
        assertTrue(player.getHand().isEmpty());
    }

    @Test
    public void testGetName() {
        assertEquals("Alice", player.getName());
    }

    @Test
    public void testGetHand() {
        assertSame(hand, player.getHand());
    }

    // --- cardMatches (static) ---
    @Test
    public void testCardMatchesBySuit() {
        Card c1 = new Card(3, 2); // 3 of Hearts
        Card c2 = new Card(7, 2); // 7 of Hearts
        assertTrue(Player.cardMatches(c1, c2));
    }

    @Test
    public void testCardMatchesByRank() {
        Card c1 = new Card(5, 0); // 5 of Clubs
        Card c2 = new Card(5, 3); // 5 of Spades
        assertTrue(Player.cardMatches(c1, c2));
    }

    @Test
    public void testCardMatchesEight() {
        Card eight = new Card(8, 1); // 8 of Diamonds
        Card any = new Card(2, 2);   // 2 of Hearts
        assertTrue(Player.cardMatches(eight, any));   // eight played
        assertTrue(Player.cardMatches(any, eight));   // eight is top
    }

    @Test
    public void testCardMatchesNoMatch() {
        Card c1 = new Card(4, 0); // 4 of Clubs
        Card c2 = new Card(9, 1); // 9 of Diamonds
        assertFalse(Player.cardMatches(c1, c2));
    }

    // --- searchForMatch ---
    @Test
    public void testSearchForMatchFindsFirstMatch() {
        Card top = new Card(5, 2); // 5 of Hearts
        hand.addCard(new Card(3, 1));  // no match
        hand.addCard(new Card(5, 3));  // rank match
        hand.addCard(new Card(7, 2));  // suit match
        Card result = player.searchForMatch(top);
        assertNotNull(result);
        assertEquals(5, result.getRank());
        assertEquals(3, result.getSuit());
        // Should have removed the matching card
        assertEquals(2, hand.size());
        assertEquals(3, hand.getCard(0).getRank()); // first card still there
        assertEquals(7, hand.getCard(1).getRank()); // the suit match is still there
    }

    @Test
    public void testSearchForMatchNoMatch() {
        Card top = new Card(10, 0);
        hand.addCard(new Card(2, 1));
        hand.addCard(new Card(3, 2));
        assertNull(player.searchForMatch(top));
        assertEquals(2, hand.size()); // hand unchanged
    }

    @Test
    public void testSearchForMatchEightAlwaysMatches() {
        Card top = new Card(4, 3);
        hand.addCard(new Card(8, 0)); // eight
        Card result = player.searchForMatch(top);
        assertNotNull(result);
        assertEquals(8, result.getRank());
        assertTrue(hand.isEmpty());
    }

    // --- drawForMatch (using TestEights) ---
    @Test
    public void testDrawForMatchDrawsUntilMatch() {
        TestEights eights = new TestEights();
        Card top = new Card(2, 0);
        // Queue cards: first no match, then a match
        eights.enqueueDraw(new Card(3, 1));   // no match
        eights.enqueueDraw(new Card(4, 2));   // no match
        eights.enqueueDraw(new Card(2, 3));   // rank match (2)

        Card result = player.drawForMatch(eights, top);
        assertEquals(2, result.getRank());
        assertEquals(3, result.getSuit());
        // Non-matching cards should be added to hand
        assertEquals(2, hand.size());
        assertEquals(3, hand.getCard(0).getRank());
        assertEquals(4, hand.getCard(1).getRank());
        // Output should show draws
        String output = outContent.toString();
        assertTrue(output.contains("Alice draws " + new Card(3, 1)));
        assertTrue(output.contains("Alice draws " + new Card(4, 2)));
        assertTrue(output.contains("Alice draws " + new Card(2, 3)));
    }

    // --- play (uses searchForMatch and drawForMatch) ---
    @Test
    public void testPlayWhenMatchInHand() {
        TestEights eights = new TestEights();
        Card top = new Card(7, 1); // 7 of Diamonds
        hand.addCard(new Card(7, 2)); // match by rank
        Card played = player.play(eights, top);
        assertEquals(7, played.getRank());
        assertEquals(2, played.getSuit());
        assertTrue(hand.isEmpty());
    }

    @Test
    public void testPlayDrawsWhenNoMatch() {
        TestEights eights = new TestEights();
        Card top = new Card(11, 2); // Jack of Hearts
        // hand empty – no match
        eights.enqueueDraw(new Card(8, 0)); // eight, always matches
        Card played = player.play(eights, top);
        assertEquals(8, played.getRank());
        assertEquals(0, played.getSuit());
        assertTrue(hand.isEmpty()); // eight not added to hand because it was played immediately
    }

    // --- score ---
    @Test
    public void testScoreNumericCards() {
        hand.addCard(new Card(3, 0));
        hand.addCard(new Card(7, 1));
        // score = -(3+7) = -10
        assertEquals(-10, player.score());
    }

    @Test
    public void testScoreFaceCards() {
        hand.addCard(new Card(11, 2)); // Jack = -10
        hand.addCard(new Card(12, 3)); // Queen = -10
        hand.addCard(new Card(13, 0)); // King = -10
        assertEquals(-30, player.score());
    }

    @Test
    public void testScoreEights() {
        hand.addCard(new Card(8, 1)); // -20
        hand.addCard(new Card(8, 3)); // -20
        assertEquals(-40, player.score());
    }

    @Test
    public void testScoreMixed() {
        hand.addCard(new Card(2, 0));  // -2
        hand.addCard(new Card(11, 1)); // -10
        hand.addCard(new Card(8, 2));  // -20
        assertEquals(-32, player.score());
    }

    @Test
    public void testScoreEmptyHand() {
        assertEquals(0, player.score());
    }

    // --- display ---
    @Test
    public void testDisplay() {
        hand.addCard(new Card(1, 3)); // Ace of Spades
        hand.addCard(new Card(10, 0)); // 10 of Clubs
        player.display();
        String output = outContent.toString();
        assertTrue(output.contains("Alice:"));
        assertTrue(output.contains("Ace of Spades"));
        assertTrue(output.contains("10 of Clubs"));
    }

    // --- displayScore ---
    @Test
    public void testDisplayScore() {
        hand.addCard(new Card(8, 0)); // -20
        player.displayScore();
        assertEquals("Alice has -20 points" + System.lineSeparator(), outContent.toString());
    }
}