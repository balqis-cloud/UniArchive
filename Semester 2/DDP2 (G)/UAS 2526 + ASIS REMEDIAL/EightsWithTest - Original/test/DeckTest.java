import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class DeckTest {
    private Deck deck;

    @Before
    public void setUp() {
        deck = new Deck("Test Deck");
    }

    @Test
    public void testConstructor() {
        assertNotNull("Deck should be created", deck);
        assertEquals("Label should be set correctly", "Test Deck", deck.getLabel());
    }

    @Test
    public void testDeckSize() {
        // Standard deck should have 52 cards (4 suits * 13 ranks)
        assertEquals("Deck should have 52 cards", 52, deck.size());
    }

    @Test
    public void testDeckIsNotEmpty() {
        assertFalse("Deck should not be empty", deck.isEmpty());
    }

    @Test
    public void testInheritance() {
        // Test that Deck extends CardCollection
        assertTrue("Deck should extend CardCollection", deck instanceof CardCollection);
    }

    @Test
    public void testCardsAreCardInstances() {
        // Test that all cards in the deck are Card instances
        for (int i = 0; i < deck.size(); i++) {
            AbstractCard card = deck.getCard(i);
            assertTrue("All cards should be Card instances", card instanceof Card);
        }
    }

    @Test
    public void testAllSuitsPresent() {
        // Test that all 4 suits (0, 1, 2, 3) are present
        boolean[] suitsFound = new boolean[4];
        
        for (int i = 0; i < deck.size(); i++) {
            Card card = (Card) deck.getCard(i);
            int suit = card.getSuit();
            assertTrue("Suit should be between 0 and 3", suit >= 0 && suit <= 3);
            suitsFound[suit] = true;
        }
        
        for (int suit = 0; suit <= 3; suit++) {
            assertTrue("Suit " + suit + " should be present", suitsFound[suit]);
        }
    }

    @Test
    public void testAllRanksPresent() {
        // Test that all 13 ranks (1-13) are present for each suit
        boolean[][] ranksFound = new boolean[4][14]; // [suit][rank] (0-13, but using 1-13)
        
        for (int i = 0; i < deck.size(); i++) {
            Card card = (Card) deck.getCard(i);
            int suit = card.getSuit();
            int rank = card.getRank();
            assertTrue("Rank should be between 1 and 13", rank >= 1 && rank <= 13);
            ranksFound[suit][rank] = true;
        }
        
        // Check that all ranks are present for each suit
        for (int suit = 0; suit <= 3; suit++) {
            for (int rank = 1; rank <= 13; rank++) {
                assertTrue("Rank " + rank + " of suit " + suit + " should be present", 
                          ranksFound[suit][rank]);
            }
        }
    }

    @Test
    public void testCardCount() {
        // Test that each rank-suit combination appears exactly once
        int[] suitCounts = new int[4];
        int[] rankCounts = new int[14]; // 0-13, but using 1-13
        
        for (int i = 0; i < deck.size(); i++) {
            Card card = (Card) deck.getCard(i);
            suitCounts[card.getSuit()]++;
            rankCounts[card.getRank()]++;
        }
        
        // Each suit should have exactly 13 cards
        for (int suit = 0; suit <= 3; suit++) {
            assertEquals("Suit " + suit + " should have 13 cards", 13, suitCounts[suit]);
        }
        
        // Each rank should appear exactly 4 times (once per suit)
        for (int rank = 1; rank <= 13; rank++) {
            assertEquals("Rank " + rank + " should appear 4 times", 4, rankCounts[rank]);
        }
    }

    @Test
    public void testDeckOrder() {
        // Test that cards are created in the expected order
        // According to constructor: for suit 0-3, for rank 1-13
        int expectedIndex = 0;
        for (int suit = 0; suit <= 3; suit++) {
            for (int rank = 1; rank <= 13; rank++) {
                Card card = (Card) deck.getCard(expectedIndex);
                assertEquals("Card at index " + expectedIndex + " should have rank " + rank, 
                           rank, card.getRank());
                assertEquals("Card at index " + expectedIndex + " should have suit " + suit, 
                           suit, card.getSuit());
                expectedIndex++;
            }
        }
    }

    @Test
    public void testInheritedMethods() {
        // Test that inherited CardCollection methods work
        assertNotNull("toString should not return null", deck.toString());
        assertTrue("toString should contain label", deck.toString().contains("Test Deck"));
        
        // Test popCard
        AbstractCard poppedCard = deck.popCard();
        assertNotNull("Popped card should not be null", poppedCard);
        assertTrue("Popped card should be Card", poppedCard instanceof Card);
        assertEquals("Deck size should decrease after popping", 51, deck.size());
        
        // Test addCard
        deck.addCard(poppedCard);
        assertEquals("Deck size should return to 52 after adding back", 52, deck.size());
    }

    @Test
    public void testShuffle() {
        // Test shuffle method
        // Get the order before shuffle
        Card firstCard = (Card) deck.getCard(0);
        Card lastCard = (Card) deck.getCard(51);
        
        // Shuffle the deck
        deck.shuffle();
        
        // Size should remain the same
        assertEquals("Size should remain 52 after shuffle", 52, deck.size());
        
        // All cards should still be present (though order may change)
        // We can't test order change reliably due to randomness, 
        // but we can ensure all cards are still there
        int[] suitCounts = new int[4];
        int[] rankCounts = new int[14];
        
        for (int i = 0; i < deck.size(); i++) {
            Card card = (Card) deck.getCard(i);
            suitCounts[card.getSuit()]++;
            rankCounts[card.getRank()]++;
        }
        
        // Verify all suits and ranks are still present in correct quantities
        for (int suit = 0; suit <= 3; suit++) {
            assertEquals("Suit " + suit + " should still have 13 cards after shuffle", 
                        13, suitCounts[suit]);
        }
        for (int rank = 1; rank <= 13; rank++) {
            assertEquals("Rank " + rank + " should still appear 4 times after shuffle", 
                        4, rankCounts[rank]);
        }
    }

    @Test
    public void testDeal() {
        // Test dealing cards to another collection
        Hand hand = new Hand("Test Hand");
        
        // Deal 5 cards
        deck.deal(hand, 5);
        
        assertEquals("Deck should have 47 cards after dealing 5", 47, deck.size());
        assertEquals("Hand should have 5 cards after receiving", 5, hand.size());
        
        // All cards in hand should be Card instances
        for (int i = 0; i < hand.size(); i++) {
            assertTrue("Dealt cards should be Card instances", 
                      hand.getCard(i) instanceof Card);
        }
    }

    @Test
    public void testDealAll() {
        // Test dealing all cards
        Hand hand = new Hand("Test Hand");
        
        // Deal all cards
        deck.dealAll(hand);
        
        assertEquals("Deck should be empty after dealing all", 0, deck.size());
        assertEquals("Hand should have all 52 cards", 52, hand.size());
        assertTrue("Deck should be empty", deck.isEmpty());
        assertFalse("Hand should not be empty", hand.isEmpty());
    }

    @Test
    public void testMultipleDeckCreation() {
        // Test creating multiple decks with different labels
        Deck deck1 = new Deck("Deck 1");
        Deck deck2 = new Deck("Deck 2");
        
        assertEquals("Both decks should have same size", deck1.size(), deck2.size());
        assertEquals("Deck 1 should have correct label", "Deck 1", deck1.getLabel());
        assertEquals("Deck 2 should have correct label", "Deck 2", deck2.getLabel());
        
        // Decks should be independent
        deck1.popCard();
        assertEquals("Deck 1 should have 51 cards", 51, deck1.size());
        assertEquals("Deck 2 should still have 52 cards", 52, deck2.size());
    }

    @Test
    public void testSpecificCards() {
        // Test some specific cards that should exist
        boolean foundAceOfSpades = false;
        boolean foundKingOfHearts = false;
        
        for (int i = 0; i < deck.size(); i++) {
            Card card = (Card) deck.getCard(i);
            if (card.getRank() == 1 && card.getSuit() == 0) { // Ace of first suit
                foundAceOfSpades = true;
            }
            if (card.getRank() == 13 && card.getSuit() == 3) { // King of last suit
                foundKingOfHearts = true;
            }
        }
        
        assertTrue("Should contain Ace of first suit", foundAceOfSpades);
        assertTrue("Should contain King of last suit", foundKingOfHearts);
    }
}
