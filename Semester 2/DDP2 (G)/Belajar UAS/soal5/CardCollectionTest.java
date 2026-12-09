import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;
import java.util.Random;

public class CardCollectionTest {

    private CardCollection collection;
    private Card card1, card2, card3, card4;

    @Before
    public void setUp() {
        collection = new CardCollection("Hand");
        card1 = new Card(1, 0);  // Ace of Clubs
        card2 = new Card(10, 1); // 10 of Diamonds
        card3 = new Card(13, 2); // King of Hearts
        card4 = new Card(7, 3);  // 7 of Spades
    }

    // --- Constructor & Label ---
    @Test
    public void testConstructorAndLabel() {
        assertEquals("Hand", collection.getLabel());
        assertTrue(collection.isEmpty());
        assertEquals(0, collection.size());
    }

    // --- addCard & size & isEmpty ---
    @Test
    public void testAddCardIncreasesSize() {
        collection.addCard(card1);
        assertEquals(1, collection.size());
        assertFalse(collection.isEmpty());

        collection.addCard(card2);
        assertEquals(2, collection.size());
    }

    // --- getCard ---
    @Test
    public void testGetCard() {
        collection.addCard(card1);
        collection.addCard(card2);
        assertEquals(card1, collection.getCard(0));
        assertEquals(card2, collection.getCard(1));
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testGetCardOutOfBounds() {
        collection.addCard(card1);
        collection.getCard(1); // throws exception
    }

    // --- lastCard ---
    @Test
    public void testLastCard() {
        collection.addCard(card1);
        collection.addCard(card2);
        assertEquals(card2, collection.lastCard());
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testLastCardEmpty() {
        collection.lastCard(); // throws exception
    }

    // --- popCard(int) ---
    @Test
    public void testPopCardByIndex() {
        collection.addCard(card1);
        collection.addCard(card2);
        collection.addCard(card3);

        Card popped = collection.popCard(1);
        assertEquals(card2, popped);
        assertEquals(2, collection.size());
        assertEquals(card1, collection.getCard(0));
        assertEquals(card3, collection.getCard(1));
    }

    @Test
    public void testPopCardByIndexFirst() {
        collection.addCard(card1);
        collection.addCard(card2);
        Card popped = collection.popCard(0);
        assertEquals(card1, popped);
        assertEquals(1, collection.size());
        assertEquals(card2, collection.getCard(0));
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testPopCardEmpty() {
        collection.popCard(0);
    }

    // --- popCard() (last element) ---
    @Test
    public void testPopCardLast() {
        collection.addCard(card1);
        collection.addCard(card2);
        Card popped = collection.popCard();
        assertEquals(card2, popped);
        assertEquals(1, collection.size());
        assertEquals(card1, collection.lastCard());
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testPopCardLastEmpty() {
        collection.popCard();
    }

    // --- swapCards ---
    @Test
    public void testSwapCards() {
        collection.addCard(card1);
        collection.addCard(card2);
        collection.addCard(card3);
        collection.swapCards(0, 2);
        assertEquals(card3, collection.getCard(0));
        assertEquals(card2, collection.getCard(1));
        assertEquals(card1, collection.getCard(2));
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testSwapCardsOutOfBounds() {
        collection.addCard(card1);
        collection.swapCards(0, 1);
    }

    // --- shuffle ---
    @Test
    public void testShuffleDoesNotLoseCards() {
        // Create a deck of 52 cards
        CardCollection deck = new CardCollection("Deck");
        for (int suit = 0; suit < 4; suit++) {
            for (int rank = 1; rank <= 13; rank++) {
                deck.addCard(new Card(rank, suit));
            }
        }
        ArrayList<Card> originalOrder = new ArrayList<>();
        for (int i = 0; i < deck.size(); i++) {
            originalOrder.add(deck.getCard(i));
        }

        deck.shuffle();

        // Check size unchanged
        assertEquals(52, deck.size());

        // Check all cards still present (order may differ)
        for (Card c : originalOrder) {
            boolean found = false;
            for (int i = 0; i < deck.size(); i++) {
                if (deck.getCard(i).equals(c)) {
                    found = true;
                    break;
                }
            }
            assertTrue("Card lost after shuffle: " + c, found);
        }
    }

    // --- deal ---
    @Test
    public void testDeal() {
        CardCollection hand = new CardCollection("Hand");
        collection.addCard(card1);
        collection.addCard(card2);
        collection.addCard(card3);

        collection.deal(hand, 2);

        assertEquals(1, collection.size());
        assertEquals(card1, collection.getCard(0)); // first card remains

        assertEquals(2, hand.size());
        // dealt cards: last two (popCard() removes from end)
        assertEquals(card3, hand.getCard(0)); // first dealt = old last
        assertEquals(card2, hand.getCard(1)); // second dealt = old second last
    }

    @Test
    public void testDealAll() {
        CardCollection hand = new CardCollection("Hand");
        collection.addCard(card1);
        collection.addCard(card2);

        collection.dealAll(hand);

        assertTrue(collection.isEmpty());
        assertEquals(2, hand.size());
        assertEquals(card2, hand.getCard(0));
        assertEquals(card1, hand.getCard(1));
    }

    // --- toString ---
    @Test
    public void testToString() {
        collection.addCard(card1);
        collection.addCard(card2);
        String str = collection.toString();
        assertTrue(str.startsWith("Hand: "));
        assertTrue(str.contains(card1.toString()));
        assertTrue(str.contains(card2.toString()));
    }

    @Test
    public void testToStringEmpty() {
        assertEquals("Hand: []", collection.toString());
    }
}