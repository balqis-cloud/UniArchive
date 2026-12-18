import static org.junit.Assert.*;

import org.junit.Test;

public class AbstractCardTest {

    @Test
    public void testConstructor() {
        TestCard card = new TestCard(5, 2);
        assertNotNull("Card should be created", card);
        assertEquals("Rank should be set correctly", 5, card.getRank());
        assertEquals("Suit should be set correctly", 2, card.getSuit());
    }

    @Test
    public void testGetRank() {
        TestCard card = new TestCard(10, 1);
        assertEquals("getRank should return correct rank", 10, card.getRank());
    }

    @Test
    public void testGetSuit() {
        TestCard card = new TestCard(7, 3);
        assertEquals("getSuit should return correct suit", 3, card.getSuit());
    }

    @Test
    public void testEqualsWithSameCard() {
        TestCard card1 = new TestCard(5, 2);
        Card card2 = new Card(5, 2); // Note: equals method takes Card parameter
        
        assertTrue("Cards with same rank and suit should be equal", card1.equals(card2));
    }

    @Test
    public void testEqualsWithDifferentRank() {
        TestCard card1 = new TestCard(5, 2);
        Card card2 = new Card(8, 2); // different rank, same suit
        
        assertFalse("Cards with different rank should not be equal", card1.equals(card2));
    }

    @Test
    public void testEqualsWithDifferentSuit() {
        TestCard card1 = new TestCard(5, 2);
        Card card2 = new Card(5, 3); // same rank, different suit
        
        assertFalse("Cards with different suit should not be equal", card1.equals(card2));
    }

    @Test
    public void testEqualsWithDifferentRankAndSuit() {
        TestCard card1 = new TestCard(5, 2);
        Card card2 = new Card(8, 3); // different rank and suit
        
        assertFalse("Cards with different rank and suit should not be equal", card1.equals(card2));
    }

    @Test
    public void testPosition() {
        // Test position calculation: suit * 13 + rank - 1
        
        // First card of first suit (rank 1, suit 0)
        TestCard card1 = new TestCard(1, 0);
        assertEquals("Position of rank 1, suit 0 should be 0", 0, card1.position());
        
        // Last card of first suit (rank 13, suit 0)
        TestCard card2 = new TestCard(13, 0);
        assertEquals("Position of rank 13, suit 0 should be 12", 12, card2.position());
        
        // First card of second suit (rank 1, suit 1)
        TestCard card3 = new TestCard(1, 1);
        assertEquals("Position of rank 1, suit 1 should be 13", 13, card3.position());
        
        // Random card (rank 7, suit 2)
        TestCard card4 = new TestCard(7, 2);
        int expectedPosition = 2 * 13 + 7 - 1; // 26 + 6 = 32
        assertEquals("Position of rank 7, suit 2 should be 32", 32, card4.position());
        
        // Last card (rank 13, suit 3)
        TestCard card5 = new TestCard(13, 3);
        assertEquals("Position of rank 13, suit 3 should be 51", 51, card5.position());
    }

    @Test
    public void testPositionBoundaries() {
        // Test boundary cases for position
        
        // Minimum position (rank 1, suit 0)
        TestCard minCard = new TestCard(1, 0);
        assertEquals("Minimum position should be 0", 0, minCard.position());
        
        // Maximum position for standard deck (rank 13, suit 3)
        TestCard maxCard = new TestCard(13, 3);
        assertEquals("Maximum position should be 51", 51, maxCard.position());
    }

    @Test
    public void testComparableInterface() {
        // Test that AbstractCard implements Comparable
        TestCard card = new TestCard(5, 2);
        assertTrue("AbstractCard should implement Comparable", card instanceof Comparable);
    }

    @Test
    public void testCompareTo() {
        // Test compareTo implementation
        TestCard card1 = new TestCard(5, 1);  // position: 1*13 + 5 - 1 = 17
        TestCard card2 = new TestCard(10, 1); // position: 1*13 + 10 - 1 = 22
        TestCard card3 = new TestCard(5, 1);  // same as card1
        
        assertTrue("Card with smaller position should compare as less", 
                   card1.compareTo(card2) < 0);
        assertTrue("Card with larger position should compare as greater", 
                   card2.compareTo(card1) > 0);
        assertEquals("Cards with same position should compare as equal", 
                     0, card1.compareTo(card3));
    }

    @Test
    public void testToString() {
        // Test that toString is abstract and can be implemented
        TestCard card = new TestCard(7, 2);
        String str = card.toString();
        
        assertNotNull("toString should not return null", str);
        assertEquals("toString should return expected format", 
                     "TestCard(7,2)", str);
    }

    @Test
    public void testImmutability() {
        // Test that rank and suit are final (immutable)
        TestCard card = new TestCard(5, 2);
        
        // Values should remain constant
        assertEquals("Rank should remain constant", 5, card.getRank());
        assertEquals("Suit should remain constant", 2, card.getSuit());
        assertEquals("Position should remain constant", 30, card.position()); // 2*13 + 5 - 1 = 26 + 4 = 30
        
        // Calling methods multiple times should return same values
        assertEquals("getRank should be consistent", card.getRank(), card.getRank());
        assertEquals("getSuit should be consistent", card.getSuit(), card.getSuit());
        assertEquals("position should be consistent", card.position(), card.position());
    }

    @Test
    public void testEqualsWithRealCard() {
        // Test equals method with actual Card instances
        TestCard testCard = new TestCard(8, 3);
        Card realCard = new Card(8, 3);
        Card differentCard = new Card(8, 2);
        
        assertTrue("Should be equal to Card with same rank and suit", 
                   testCard.equals(realCard));
        assertFalse("Should not be equal to Card with different suit", 
                    testCard.equals(differentCard));
    }

    @Test
    public void testPositionCalculationWithVariousCards() {
        // Test position calculation with various rank/suit combinations
        int[][] testCases = {
            {1, 0, 0},    // rank 1, suit 0 -> position 0
            {13, 0, 12},  // rank 13, suit 0 -> position 12
            {1, 1, 13},   // rank 1, suit 1 -> position 13
            {5, 2, 30},   // rank 5, suit 2 -> position 30 (2*13 + 5 - 1)
            {13, 3, 51}   // rank 13, suit 3 -> position 51
        };
        
        for (int[] testCase : testCases) {
            int rank = testCase[0];
            int suit = testCase[1];
            int expectedPosition = testCase[2];
            
            TestCard card = new TestCard(rank, suit);
            assertEquals("Position for rank " + rank + ", suit " + suit + " should be " + expectedPosition,
                        expectedPosition, card.position());
        }
    }
}
