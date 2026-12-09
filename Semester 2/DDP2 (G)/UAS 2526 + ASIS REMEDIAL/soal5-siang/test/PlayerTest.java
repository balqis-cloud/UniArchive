import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class PlayerTest {

    // Test fixtures - instance variables for testing
    private Eights eights;
    private Player player;
    private Card spadesAce;
    private Card spades2;
    private Card clubAce;
    private Card clubEight;
    private Card clubKing;
    
    // For capturing console output
    private ByteArrayOutputStream outputStreamCaptor;
    private PrintStream originalOut;

    @Before
    public void setUp() {
        // Initialize test fixtures before each test
        eights = new Eights();
        player = new Player("Amir");
        
        // Initialize test cards
        spadesAce = new Card(1, 3);
        spades2 = new Card(2, 3);
        clubAce = new Card(1, 0);
        clubEight = new Card(8, 0);
        clubKing = new Card(13, 0);
        
        // Set up output capture for tests that check console output
        outputStreamCaptor = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @After
    public void tearDown() {
        // Restore original System.out after each test
        System.setOut(originalOut);
    }

    // Tests for basic player properties
    
    @Test
    public void testGetName() {
        assertEquals("Amir", player.getName());
    }

    @Test
    public void testGetHand() {
        assertEquals("Amir", player.getHand().getLabel());
    }

    // Tests for displayScore method
    
    @Test
    public void testDisplayScoreWithEmptyHand() throws IOException {
        player.displayScore();
        
        String output = outputStreamCaptor.toString();
        String[] linesOfOutput = output.split(System.getProperty("line.separator"));
        
        assertEquals(1, linesOfOutput.length);
        assertEquals("Amir has 0 points", linesOfOutput[0]);
    }

    // Tests for display method
    
    @Test
    public void testDisplayWithEmptyHand() throws IOException {
        player.display();

        String output = outputStreamCaptor.toString();
        String[] linesOfOutput = output.split(System.getProperty("line.separator"));

        assertEquals("Amir: ", linesOfOutput[0]);
    }

    @Test
    public void testDisplayWithCards() throws IOException {
        player.getHand().addCard(clubAce);
        player.display();

        String output = outputStreamCaptor.toString();
        String[] linesOfOutput = output.split(System.getProperty("line.separator"));

        assertEquals("Amir: ", linesOfOutput[0]);
    }

    // Tests for cardMatches method
    
    @Test
    public void testCardMatchesWithEight() {
        // Eight should match any card
        assertTrue(player.cardMatches(clubEight, clubAce));
        assertTrue(player.cardMatches(clubEight, spades2));
    }

    @Test
    public void testCardMatchesWithSameSuit() {
        // Cards with same suit should match
        assertTrue(player.cardMatches(spadesAce, spades2));
    }

    @Test
    public void testCardMatchesWithSameRank() {
        // Cards with same rank should match
        assertTrue(player.cardMatches(spadesAce, clubAce));
    }

    @Test
    public void testCardMatchesWithSameCard() {
        // Same card should match itself
        assertTrue(player.cardMatches(clubEight, clubEight));
    }

    @Test
    public void testCardNotMatches() {
        // Cards with different suit and rank should not match
        assertFalse(player.cardMatches(spades2, clubAce));
        assertFalse(player.cardMatches(clubAce, spades2));
    }

    // Tests for score method
    
    @Test
    public void testScoreWithRankBelowTen() {
        player.getHand().addCard(clubAce); // Ace has rank 1
        assertEquals(-1, player.score());
    }

    @Test
    public void testScoreWithRankAboveTen() {
        player.getHand().addCard(clubKing); // King has rank 13
        assertEquals(-10, player.score());
    }

    @Test
    public void testScoreWithRankEight() {
        player.getHand().addCard(clubEight); // Eight has special scoring
        assertEquals(-20, player.score());
    }

    // Tests for searchForMatch method
    
    @Test
    public void testSearchForMatchWhenMatchExists() {
        player.getHand().addCard(clubEight); // Eight matches any card
        Card match = (Card) player.searchForMatch(clubAce);
        assertNotNull(match);
        assertEquals(0, match.getSuit()); // Should return the eight (club suit = 0)
    }

    @Test
    public void testSearchForMatchWhenNoMatchExists() {
        player.getHand().addCard(spades2); // Different suit and rank from clubAce
        assertNull(player.searchForMatch(clubAce));
    }

    // Tests for drawForMatch method
    
    @Test
    public void testDrawForMatch() {
        player.getHand().addCard(spades2); // No initial match for clubAce
        
        Card drawnCard = (Card) player.drawForMatch(eights, clubAce);
        assertNotNull(drawnCard);
        assertTrue("Player should have at least one card after drawing", 
                   player.getHand().size() >= 1);
    }

    // Tests for play method
    
    @Test
    public void testPlayWithMatchingCard() {
        player.getHand().addCard(spades2); // Matches spadesAce by suit
        Card playedCard = (Card) player.play(eights, spadesAce);

        assertNotNull(playedCard);
        assertEquals(2, playedCard.getRank());
    }

    @Test
    public void testPlayWithoutMatchingCard() {
        player.getHand().addCard(spades2); // No match for clubAce
        Card playedCard = (Card) player.play(eights, clubAce);

        assertNotNull(playedCard);
        // Should draw cards until a match is found
    }
}
