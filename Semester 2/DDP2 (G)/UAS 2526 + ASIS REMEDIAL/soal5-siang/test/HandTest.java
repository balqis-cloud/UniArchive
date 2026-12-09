import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class HandTest {
    private Hand hand;
    private ByteArrayOutputStream outputStreamCaptor;
    private PrintStream originalOut;

    @Before
    public void setUp() {
        hand = new Hand("Test Hand");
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
        assertNotNull("Hand should be created", hand);
        assertEquals("Label should be set correctly", "Test Hand", hand.getLabel());
        assertTrue("Hand should be empty initially", hand.isEmpty());
        assertEquals("Size should be 0 initially", 0, hand.size());
    }

    @Test
    public void testInheritance() {
        // Test that Hand extends CardCollection
        assertTrue("Hand should extend CardCollection", hand instanceof CardCollection);
        
        // Test that all CardCollection methods are available
        assertNotNull("getLabel should work", hand.getLabel());
        assertTrue("isEmpty should work", hand.isEmpty());
        assertEquals("size should work", 0, hand.size());
    }

    @Test
    public void testDisplayEmptyHand() {
        // Test display with empty hand
        outputStreamCaptor.reset();
        hand.display();
        
        String output = outputStreamCaptor.toString();
        assertFalse("Display should produce output", output.trim().isEmpty());
        assertTrue("Output should contain label", output.contains("Test Hand"));
        
        // Should have label line and empty line at the end
        String[] lines = output.split("\n");
        assertTrue("Should have at least 2 lines", lines.length >= 2);
        assertTrue("First line should contain label", lines[0].contains("Test Hand"));
    }

    @Test
    public void testDisplayWithCards() {
        // Add some cards to hand
        Card card1 = new Card(5, 1); // 5 of suit 1
        Card card2 = new Card(10, 2); // 10 of suit 2
        hand.addCard(card1);
        hand.addCard(card2);
        
        outputStreamCaptor.reset();
        hand.display();
        
        String output = outputStreamCaptor.toString();
        assertFalse("Display should produce output", output.trim().isEmpty());
        assertTrue("Output should contain label", output.contains("Test Hand"));
        assertTrue("Output should contain card1 info", output.contains(card1.toString()));
        assertTrue("Output should contain card2 info", output.contains(card2.toString()));
    }


    @Test
    public void testDisplayFormat() {
        // Test the format of display output
        Card card1 = new Card(1, 0);
        Card card2 = new Card(13, 3);
        hand.addCard(card1);
        hand.addCard(card2);
        
        outputStreamCaptor.reset();
        hand.display();
        
        String output = outputStreamCaptor.toString();
        String[] lines = output.split("\n");
        
        // Should have: label line, card1 line, card2 line, empty line
        assertTrue("Should have at least 4 lines", lines.length >= 4);
        
        // First line should be the label with colon
        assertTrue("First line should contain label with colon", 
                   lines[0].contains("Test Hand") && lines[0].contains(":"));
        
        // Card lines should contain card information
        boolean foundCard1 = false, foundCard2 = false;
        for (String line : lines) {
            if (line.contains(card1.toString())) foundCard1 = true;
            if (line.contains(card2.toString())) foundCard2 = true;
        }
        assertTrue("Should display card1", foundCard1);
        assertTrue("Should display card2", foundCard2);
    }

    @Test
    public void testInheritedMethods() {
        // Test that all inherited CardCollection methods work properly
        
        // Test with empty hand
        assertTrue("isEmpty should return true for empty hand", hand.isEmpty());
        assertEquals("size should return 0 for empty hand", 0, hand.size());
        
        // Add cards and test
        Card card1 = new Card(5, 1);
        Card card2 = new Card(8, 2);
        
        hand.addCard(card1);
        assertEquals("Size should be 1 after adding one card", 1, hand.size());
        assertFalse("isEmpty should return false after adding card", hand.isEmpty());
        
        hand.addCard(card2);
        assertEquals("Size should be 2 after adding second card", 2, hand.size());
        
        // Test getCard
        assertEquals("getCard(0) should return first card", card1, hand.getCard(0));
        assertEquals("getCard(1) should return second card", card2, hand.getCard(1));
        
        // Test lastCard
        assertEquals("lastCard should return last added card", card2, hand.lastCard());
        
        // Test popCard
        AbstractCard poppedCard = hand.popCard();
        assertEquals("popCard should return last card", card2, poppedCard);
        assertEquals("Size should decrease after pop", 1, hand.size());
        
        // Test popCard with index
        AbstractCard poppedCard2 = hand.popCard(0);
        assertEquals("popCard(0) should return first card", card1, poppedCard2);
        assertEquals("Size should be 0 after popping all cards", 0, hand.size());
        assertTrue("Hand should be empty after popping all cards", hand.isEmpty());
    }

    @Test
    public void testToString() {
        // Test toString method (inherited)
        String str = hand.toString();
        assertNotNull("toString should not return null", str);
        assertTrue("toString should contain label", str.contains("Test Hand"));
        
        // Add cards and test toString
        hand.addCard(new Card(5, 1));
        hand.addCard(new Card(10, 2));
        
        String strWithCards = hand.toString();
        assertNotNull("toString should not return null", strWithCards);
        assertTrue("toString should contain label", strWithCards.contains("Test Hand"));
        // toString should show the cards in some format
        assertFalse("toString should be different with cards", str.equals(strWithCards));
    }

    @Test
    public void testShuffle() {
        // Test shuffle method (inherited)
        // Add multiple cards
        for (int i = 0; i < 10; i++) {
            hand.addCard(new Card(i + 1, i % 4));
        }
        
        // Get original order
        String originalOrder = hand.toString();
        
        // Shuffle
        hand.shuffle();
        
        // Size should remain the same
        assertEquals("Size should remain same after shuffle", 10, hand.size());
        
        // Note: shuffle is random, so we can't guarantee order changes
        // but we can ensure size and cards remain the same
        for (int i = 0; i < 10; i++) {
            AbstractCard card = hand.getCard(i);
            assertNotNull("All cards should still exist after shuffle", card);
        }
    }

    @Test
    public void testDeal() {
        // Test deal method (inherited)
        // Add cards to this hand
        for (int i = 0; i < 5; i++) {
            hand.addCard(new Card(i + 1, 0));
        }
        
        // Create another hand to deal to
        Hand otherHand = new Hand("Other Hand");
        
        // Deal 2 cards
        hand.deal(otherHand, 2);
        
        assertEquals("Source hand should have 3 cards after dealing 2", 3, hand.size());
        assertEquals("Target hand should have 2 cards after receiving", 2, otherHand.size());
    }

    @Test
    public void testMultipleHandsIndependence() {
        // Test that multiple Hand instances are independent
        Hand hand1 = new Hand("Hand 1");
        Hand hand2 = new Hand("Hand 2");
        
        hand1.addCard(new Card(5, 1));
        hand2.addCard(new Card(10, 2));
        
        assertEquals("Hand 1 should have 1 card", 1, hand1.size());
        assertEquals("Hand 2 should have 1 card", 1, hand2.size());
        
        // Cards should be different
        assertNotEquals("Hands should have different cards", 
                        hand1.getCard(0), hand2.getCard(0));
        
        // Labels should be different
        assertEquals("Hand 1 should have correct label", "Hand 1", hand1.getLabel());
        assertEquals("Hand 2 should have correct label", "Hand 2", hand2.getLabel());
    }
}
