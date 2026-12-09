import static org.junit.Assert.*;
import org.junit.Test;

public class DeckTest {

    @Test
    public void testDeckSize() {
        Deck deck = new Deck("Standard Deck");
        assertEquals("Deck should contain 52 cards", 52, deck.size());
    }

    @Test
    public void testDeckLabel() {
        Deck deck = new Deck("My Deck");
        assertEquals("My Deck", deck.getLabel());
    }

    @Test
    public void testFirstAndLastCard() {
        Deck deck = new Deck("Test");
        // First card should be Ace of Clubs (suit 0, rank 1)
        Card first = deck.getCard(0);
        assertEquals(1, first.getRank());
        assertEquals(0, first.getSuit());
        assertEquals("Ace of Clubs", first.toString());

        // Last card should be King of Spades (suit 3, rank 13)
        Card last = deck.getCard(51);
        assertEquals(13, last.getRank());
        assertEquals(3, last.getSuit());
        assertEquals("King of Spades", last.toString());
    }

    @Test
    public void testDeckContainsAllCards() {
        Deck deck = new Deck("Full Deck");
        boolean[][] found = new boolean[4][14]; // suits 0-3, ranks 1-13

        for (int i = 0; i < deck.size(); i++) {
            Card c = deck.getCard(i);
            found[c.getSuit()][c.getRank()] = true;
        }

        for (int suit = 0; suit < 4; suit++) {
            for (int rank = 1; rank <= 13; rank++) {
                assertTrue("Missing: " + Card.RANKS[rank] + " of " + Card.SUITS[suit],
                           found[suit][rank]);
            }
        }
    }

    @Test
    public void testDeckOrder() {
        Deck deck = new Deck("Ordered");
        // Cards should be in sequential order: suit 0 rank 1..13, suit 1 rank 1..13, etc.
        int index = 0;
        for (int suit = 0; suit < 4; suit++) {
            for (int rank = 1; rank <= 13; rank++) {
                Card c = deck.getCard(index);
                assertEquals("Wrong suit at index " + index, suit, c.getSuit());
                assertEquals("Wrong rank at index " + index, rank, c.getRank());
                index++;
            }
        }
    }
}