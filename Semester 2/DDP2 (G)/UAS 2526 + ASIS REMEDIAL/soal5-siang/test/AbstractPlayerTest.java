import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class AbstractPlayerTest {
    private TestPlayer testPlayer;
    private ByteArrayOutputStream outputStreamCaptor;
    private PrintStream originalOut;

    @Before
    public void setUp() {
        testPlayer = new TestPlayer("TestPlayer");
        // Capture System.out for testing display methods
        outputStreamCaptor = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @After
    public void tearDown() {
        // Restore original System.out
        System.setOut(originalOut);
    }

    @Test
    public void testConstructor() {
        assertNotNull("AbstractPlayer should be created", testPlayer);
        assertEquals("Player name should be set correctly", "TestPlayer", testPlayer.getName());
        assertNotNull("Player should have a hand", testPlayer.getHand());
        assertTrue("Player hand should be empty initially", testPlayer.getHand().isEmpty());
        assertEquals("Hand label should be player name", "TestPlayer", testPlayer.getHand().getLabel());
    }

    @Test
    public void testGetName() {
        assertEquals("getName should return correct name", "TestPlayer", testPlayer.getName());
    }

    @Test
    public void testGetHand() {
        Hand hand = testPlayer.getHand();
        assertNotNull("getHand should not return null", hand);
        assertTrue("Hand should be empty initially", hand.isEmpty());
        assertEquals("Hand should have correct label", "TestPlayer", hand.getLabel());
    }

    @Test
    public void testSearchForMatchWithMatchingCard() {
        // Add cards to player's hand
        Card matchingCard = new Card(5, 1); // rank 5, suit 1
        Card nonMatchingCard = new Card(8, 3); // rank 8, suit 3
        testPlayer.getHand().addCard(nonMatchingCard);
        testPlayer.getHand().addCard(matchingCard);
        
        // Search for match against a card with same rank
        Card prev = new Card(5, 2); // same rank, different suit
        AbstractCard found = testPlayer.searchForMatch(prev);
        
        assertNotNull("Should find matching card", found);
        assertEquals("Should return the matching card", matchingCard, found);
        assertEquals("Hand should have one less card", 1, testPlayer.getHand().size());
        assertEquals("Remaining card should be the non-matching one", 
                     nonMatchingCard, testPlayer.getHand().getCard(0));
    }

    @Test
    public void testSearchForMatchWithNoMatchingCard() {
        // Add non-matching card to player's hand
        Card nonMatchingCard = new Card(8, 3); // rank 8, suit 3
        testPlayer.getHand().addCard(nonMatchingCard);
        
        // Search for match against a card with different rank and suit
        Card prev = new Card(5, 1); // different rank and suit
        AbstractCard found = testPlayer.searchForMatch(prev);
        
        assertNull("Should not find matching card", found);
        assertEquals("Hand size should remain unchanged", 1, testPlayer.getHand().size());
    }

    @Test
    public void testPlayWithMatchingCardInHand() {
        // Add matching card to hand
        Card matchingCard = new Card(5, 1);
        testPlayer.getHand().addCard(matchingCard);
        
        // Create a mock game
        Eights eights = new Eights();
        Card prev = new Card(5, 2); // same rank
        
        // Play should return the matching card from hand
        AbstractCard played = testPlayer.play(eights, prev);
        
        assertNotNull("Should return a card", played);
        assertEquals("Should return the matching card", matchingCard, played);
        assertTrue("Hand should be empty after playing the card", testPlayer.getHand().isEmpty());
    }

    @Test
    public void testPlayWithNoMatchingCardInHand() {
        // Add non-matching card to hand
        Card nonMatchingCard = new Card(8, 3);
        testPlayer.getHand().addCard(nonMatchingCard);
        
        // Create a mock game
        Eights eights = new Eights();
        Card prev = new Card(5, 1); // different rank and suit
        
        int initialHandSize = testPlayer.getHand().size();
        
        // Play should call drawForMatch
        AbstractCard played = testPlayer.play(eights, prev);
        
        // Result depends on what drawForMatch returns
        if (played != null) {
            // A matching card was drawn
            assertTrue("Played card should match", testPlayer.cardMatches(played, prev));
        } else {
            // No matching card was drawn, hand should have more cards
            assertTrue("Hand should have more cards after drawing", 
                       testPlayer.getHand().size() > initialHandSize);
        }
    }

    @Test
    public void testDisplay() {
        // Test display method
        outputStreamCaptor.reset();
        
        // Add a card to hand
        testPlayer.getHand().addCard(new Card(5, 1));
        
        testPlayer.display();
        
        String output = outputStreamCaptor.toString();
        assertFalse("Display should produce output", output.trim().isEmpty());
        assertTrue("Display should contain player name", output.contains("TestPlayer"));
    }

    @Test
    public void testDisplayScore() {
        // Test displayScore method
        outputStreamCaptor.reset();
        
        testPlayer.displayScore();
        
        String output = outputStreamCaptor.toString();
        assertFalse("DisplayScore should produce output", output.trim().isEmpty());
        assertTrue("DisplayScore should contain player name", output.contains("TestPlayer"));
        assertTrue("DisplayScore should contain 'has'", output.contains("has"));
        assertTrue("DisplayScore should contain 'points'", output.contains("points"));
    }

    @Test
    public void testAbstractMethods() {
        // Test that abstract methods are implemented and work
        Card card1 = new Card(5, 1);
        Card card2 = new Card(5, 2); // same rank
        Card card3 = new Card(8, 1); // same suit
        Card card4 = new Card(10, 3); // different rank and suit
        
        // Test cardMatches
        assertTrue("Cards with same rank should match", testPlayer.cardMatches(card1, card2));
        assertTrue("Cards with same suit should match", testPlayer.cardMatches(card1, card3));
        assertFalse("Cards with different rank and suit should not match", 
                    testPlayer.cardMatches(card1, card4));
        
        // Test score with empty hand
        assertEquals("Score should be 0 for empty hand", 0, testPlayer.score());
        
        // Test score with cards
        testPlayer.getHand().addCard(card1); // rank 5
        testPlayer.getHand().addCard(card2); // rank 5
        assertEquals("Score should be sum of ranks", 10, testPlayer.score());
    }

    @Test
    public void testDrawForMatch() {
        // Test drawForMatch method
        Eights eights = new Eights();
        Card prev = new Card(5, 1);
        
        int initialHandSize = testPlayer.getHand().size();
        
        AbstractCard result = testPlayer.drawForMatch(eights, prev);
        
        if (result != null) {
            // A matching card was found
            assertTrue("Returned card should match", testPlayer.cardMatches(result, prev));
        } else {
            // No matching card found, should have been added to hand
            assertEquals("Hand size should increase", initialHandSize + 1, testPlayer.getHand().size());
        }
    }

    @Test
    public void testMultiplePlayersIndependence() {
        // Test that multiple AbstractPlayer instances are independent
        TestPlayer player1 = new TestPlayer("Player1");
        TestPlayer player2 = new TestPlayer("Player2");
        
        assertEquals("Player1 should have correct name", "Player1", player1.getName());
        assertEquals("Player2 should have correct name", "Player2", player2.getName());
        
        // Add card to player1
        player1.getHand().addCard(new Card(5, 1));
        
        assertEquals("Player1 should have 1 card", 1, player1.getHand().size());
        assertEquals("Player2 should have 0 cards", 0, player2.getHand().size());
        
        // Hands should be different objects
        assertNotSame("Players should have different hand objects", 
                      player1.getHand(), player2.getHand());
    }

    @Test
    public void testCardMatchesImplementation() {
        // Test the specific cardMatches implementation
        Card aceSpades = new Card(1, 0);    // Ace of Spades
        Card aceHearts = new Card(1, 1);    // Ace of Hearts (same rank)
        Card twoSpades = new Card(2, 0);    // Two of Spades (same suit)
        Card threeClubs = new Card(3, 2);   // Three of Clubs (different)
        
        assertTrue("Same rank should match", testPlayer.cardMatches(aceSpades, aceHearts));
        assertTrue("Same suit should match", testPlayer.cardMatches(aceSpades, twoSpades));
        assertFalse("Different rank and suit should not match", 
                    testPlayer.cardMatches(aceSpades, threeClubs));
    }
}
