import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.*;

public class EightsTest {

    // Test subclass to expose internal state for testing
    private static class TestableEights extends Eights {
        public TestableEights() { super(); }

        public Player getPlayerOne() { return one; }
        public Player getPlayerTwo() { return two; }
        public Hand getDrawPile() { return drawPile; }
        public Hand getDiscardPile() { return discardPile; }
        public void setDrawPile(Hand pile) { this.drawPile = pile; }
        public void setDiscardPile(Hand pile) { this.discardPile = pile; }
        public void setPlayerOne(Player p) { this.one = p; }
        public void setPlayerTwo(Player p) { this.two = p; }
    }

    private TestableEights game;

    @Before
    public void setUp() {
        game = new TestableEights();
    }

    // --- Initial state ---
    @Test
    public void testInitialHandSizes() {
        assertEquals(5, game.getPlayerOne().getHand().size());
        assertEquals(5, game.getPlayerTwo().getHand().size());
    }

    @Test
    public void testInitialDiscardPileHasOneCard() {
        assertEquals(1, game.getDiscardPile().size());
    }

    @Test
    public void testRemainingDeckBecomesDrawPile() {
        // 52 cards - 5 (player1) - 5 (player2) - 1 (discard) = 41
        assertEquals(41, game.getDrawPile().size());
    }

    // --- isDone ---
    @Test
    public void testIsDoneWhenBothHandsNotEmpty() {
        assertFalse(game.isDone());
    }

    @Test
    public void testIsDoneWhenPlayerOneEmpty() {
        game.getPlayerOne().getHand().dealAll(new Hand("trash"));
        assertTrue(game.isDone());
    }

    @Test
    public void testIsDoneWhenPlayerTwoEmpty() {
        game.getPlayerTwo().getHand().dealAll(new Hand("trash"));
        assertTrue(game.isDone());
    }

    // --- reshuffle ---
    @Test
    public void testReshufflePreservesTopDiscard() {
        Card topDiscard = game.getDiscardPile().lastCard();
        game.reshuffle();
        assertEquals(topDiscard, game.getDiscardPile().lastCard());
        // discard pile should now have only that one card
        assertEquals(1, game.getDiscardPile().size());
    }

    @Test
    public void testReshuffleMovesCardsToDrawPile() {
        // move some discard cards first
        game.getDrawPile().deal(game.getDiscardPile(), 5); // now discard has 6 cards
        Card top = game.getDiscardPile().lastCard();
        game.reshuffle();
        // top card still in discard
        assertEquals(top, game.getDiscardPile().lastCard());
        // draw pile got all but that one card
        // original draw: 41 - 5 = 36 cards, after reshuffle: 36 + 5 = 41 again
        assertEquals(41, game.getDrawPile().size());
    }

    // --- drawCard ---
    @Test
    public void testDrawCardRemovesFromDrawPile() {
        int initial = game.getDrawPile().size();
        Card drawn = game.drawCard();
        assertNotNull(drawn);
        assertEquals(initial - 1, game.getDrawPile().size());
    }

    @Test
    public void testDrawCardWhenDrawPileEmptyTriggersReshuffle() {
        // make draw pile empty by moving all to discard (keep one as top)
        Hand draw = game.getDrawPile();
        draw.dealAll(game.getDiscardPile());  // draw empty now
        assertTrue(draw.isEmpty());

        // drawCard should reshuffle and still return a card
        Card drawn = game.drawCard();
        assertNotNull(drawn);
        // after reshuffle, draw pile is not empty (except if game over, but here not)
        assertFalse(game.getDrawPile().isEmpty());
    }

    // --- nextPlayer ---
    @Test
    public void testNextPlayerSwitchesCorrectly() {
        Player one = game.getPlayerOne();
        Player two = game.getPlayerTwo();
        assertEquals(two, game.nextPlayer(one));
        assertEquals(one, game.nextPlayer(two));
    }

// --- takeTurn ---
@Test
public void testTakeTurn() {
    // Redirect System.out to capture output
    ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    PrintStream originalOut = System.out;
    System.setOut(new PrintStream(outContent));
    try {
        // Prepare a controlled player that always returns an Eight of Spades
        Player mockPlayer = new Player("TestPlayer") {
            @Override
            public Card play(Eights eights, Card prev) {
                // ignore prev and return a fixed card
                return new Card(8, 3);
            }
        };

        // Set up discard pile top card (needed by takeTurn)
        Hand discard = game.getDiscardPile();
        // Ensure discard has at least one card
        Card top = discard.lastCard();

        // Execute takeTurn
        game.takeTurn(mockPlayer);

        // Verify the card was added to discard pile
        Card newTop = discard.lastCard();
        assertEquals(8, newTop.getRank());
        assertEquals(3, newTop.getSuit());
        // Verify output
        String output = outContent.toString();
        assertTrue(output.contains("TestPlayer plays Eight of Spades"));
    } finally {
        System.setOut(originalOut);
    }
}

// --- displayState ---
@Test
public void testDisplayState() {
    // Prepare a Scanner with a single newline to satisfy in.nextLine()
    Scanner mockScanner = new Scanner("dummy\n");
    // Replace the game's scanner with our mock
    game.in = mockScanner;

    // Capture System.out
    ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    PrintStream originalOut = System.out;
    System.setOut(new PrintStream(outContent));
    try {
        game.displayState();
        String output = outContent.toString();

        // Check that player hands are shown
        assertTrue(output.contains("Allen:"));
        assertTrue(output.contains("Chris:"));
        // Check discard pile is displayed
        assertTrue(output.contains("Discards:"));
        // Check draw pile size
        assertTrue(output.contains("Draw pile: ") && output.contains(" cards"));
    } finally {
        System.setOut(originalOut);
        mockScanner.close();
    }
}

// --- playGame with controlled finish (optional but greatly boosts coverage) ---
@Test
public void testPlayGameFinishes() {
    // This test makes the game end after one player's turn
    // by making Player One's hand empty after the first turn.
    // We override isDone() in the test instance to force a quick end.

    Eights shortGame = new Eights() {
        private int turns = 0;
        @Override
        public boolean isDone() {
            // End after two turns (to let both players display score)
            return turns >= 2;
        }

        @Override
        public void takeTurn(Player player) {
            // Simulate taking a turn without actual user interaction
            // Just fake it by adding an eight to discard and increment turns
            discardPile.addCard(new Card(8, 0));
            System.out.println(player.getName() + " plays Eight of Clubs\n");
            turns++;
        }

        @Override
        public void displayState() {
            // Minimal output to avoid scanner blocking
            System.out.println("State (skipped)");
        }
    };

    ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    PrintStream originalOut = System.out;
    System.setOut(new PrintStream(outContent));
    try {
        shortGame.playGame();
        String output = outContent.toString();
        // Check that both players' scores are printed at the end
        assertTrue(output.contains("Allen has"));
        assertTrue(output.contains("Chris has"));
    } finally {
        System.setOut(originalOut);
    }
}
}