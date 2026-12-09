import static org.junit.Assert.*;
import org.junit.Test;

public class CardTest {

    // --- Constructor & Getters ---
    @Test
    public void testConstructorAndGetters() {
        Card c = new Card(5, 2);
        assertEquals(5, c.getRank());
        assertEquals(2, c.getSuit());
    }

    // --- toString ---
    @Test
    public void testToStringAceOfSpades() {
        Card c = new Card(1, 3);
        assertEquals("Ace of Spades", c.toString());
    }

    @Test
    public void testToStringKingOfHearts() {
        Card c = new Card(13, 2);
        assertEquals("King of Hearts", c.toString());
    }

    @Test
    public void testToStringSevenOfClubs() {
        Card c = new Card(7, 0);
        assertEquals("7 of Clubs", c.toString());
    }

    // --- equals ---
    @Test
    public void testEqualsSameCard() {
        Card c1 = new Card(10, 1);
        Card c2 = new Card(10, 1);
        assertTrue(c1.equals(c2));
    }

    @Test
    public void testEqualsDifferentRank() {
        Card c1 = new Card(10, 1);
        Card c2 = new Card(9, 1);
        assertFalse(c1.equals(c2));
    }

    @Test
    public void testEqualsDifferentSuit() {
        Card c1 = new Card(10, 1);
        Card c2 = new Card(10, 2);
        assertFalse(c1.equals(c2));
    }

    // --- compareTo (Ace-high as implemented) ---
    @Test
    public void testCompareToThisAceOtherNonAce() {
        Card ace = new Card(1, 0);   // Ace of Clubs
        Card king = new Card(13, 0); // King of Clubs
        // Ace should be higher → positive
        assertTrue(ace.compareTo(king) > 0);
    }

    @Test
    public void testCompareToThisNonAceOtherAce() {
        Card king = new Card(13, 0);
        Card ace = new Card(1, 0);
        // IMPORTANT: the code returns 1 when this is non-Ace and that is Ace,
        // making King > Ace here. This test verifies the actual behaviour.
        assertTrue(king.compareTo(ace) > 0);
    }

    @Test
    public void testCompareToBothAceSameSuit() {
        Card ace1 = new Card(1, 2);
        Card ace2 = new Card(1, 2);
        assertEquals(0, ace1.compareTo(ace2));
    }

    @Test
    public void testCompareToBothAceDifferentSuit() {
        Card aceClubs = new Card(1, 0);
        Card aceDiamonds = new Card(1, 1);
        // Suit order: Clubs < Diamonds → negative
        assertTrue(aceClubs.compareTo(aceDiamonds) < 0);
    }

    @Test
    public void testCompareToSameRankDifferentSuit() {
        Card c1 = new Card(5, 1); // 5 of Diamonds
        Card c2 = new Card(5, 3); // 5 of Spades
        assertTrue(c1.compareTo(c2) < 0); // Diamonds < Spades
    }

    @Test
    public void testCompareToSameSuitDifferentRank() {
        Card c1 = new Card(7, 2); // 7 of Hearts
        Card c2 = new Card(3, 2); // 3 of Hearts
        // After suit (same), rank comparison: 7 > 3 → positive
        assertTrue(c1.compareTo(c2) > 0);
    }

    @Test
    public void testCompareToEqualNonAce() {
        Card c1 = new Card(12, 3);
        Card c2 = new Card(12, 3);
        assertEquals(0, c1.compareTo(c2));
    }

    // --- position ---
    @Test
    public void testPositionAceClubs() {
        Card c = new Card(1, 0); // Ace of Clubs
        // suit * 13 + rank - 1 = 0*13 + 1 - 1 = 0
        assertEquals(0, c.position());
    }

    @Test
    public void testPositionKingSpades() {
        Card c = new Card(13, 3); // King of Spades
        // 3*13 + 13 - 1 = 39 + 12 = 51
        assertEquals(51, c.position());
    }

    @Test
    public void testPositionTenHearts() {
        Card c = new Card(10, 2); // 10 of Hearts
        // 2*13 + 10 - 1 = 26 + 9 = 35
        assertEquals(35, c.position());
    }

    @Test
    public void testPositionTwoDiamonds() {
        Card c = new Card(2, 1); // 2 of Diamonds
        // 1*13 + 2 - 1 = 13 + 1 = 14
        assertEquals(14, c.position());
    }
}