import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class EightsTest {
    private Eights eights;
    private ByteArrayOutputStream outputStreamCaptor;
    private PrintStream originalOut;

    @Before
    public void setUp() {
        eights = new Eights();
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
        // Test that constructor initializes the game properly
        assertNotNull(eights);
        assertFalse(eights.isDone()); // Game should not be done initially
    }

    @Test
    public void testIsNotDone() {
        // Test when game is not done (both players have cards)
        assertFalse(eights.isDone());
    }

    @Test
    public void testIsDoneWhenPlayerHandEmpty() {
        // Get players using accessor methods
        Player playerOne = eights.getPlayerOne();
        
        // Make player one's hand empty to test isDone
        while (!playerOne.getHand().isEmpty()) {
            playerOne.getHand().popCard();
        }
        assertTrue("Game should be done when a player's hand is empty", eights.isDone());
    }

    @Test
    public void testDrawCard() {
        // Test drawing a card from the draw pile
        AbstractCard card = eights.drawCard();
        assertNotNull("Drew card should not be null", card);
        assertTrue("Drew card should be instance of Card", card instanceof Card);
    }

    @Test
    public void testDrawCardWithReshuffle() {
        // First, ensure there are cards in discard pile for reshuffle
        Hand discardPile = eights.getDiscardPile();
        Hand drawPile = eights.getDrawPile();
        
        // Move some cards to discard pile to ensure reshuffle has cards to work with
        while (drawPile.size() > 5) {
            discardPile.addCard(drawPile.popCard());
        }
        
        // Now empty the remaining draw pile
        while (!drawPile.isEmpty()) {
            eights.drawCard();
        }
        
        // Drawing another card should trigger reshuffle
        AbstractCard card = eights.drawCard();
        assertNotNull("Card should be drawn even after reshuffle", card);
    }

    @Test
    public void testReshuffle() {
        // Get discard and draw piles
        Hand discardPile = eights.getDiscardPile();
        Hand drawPile = eights.getDrawPile();
        
        // Move cards to discard pile (leave at least one in discard for reshuffle)
        while (drawPile.size() > 1) {
            discardPile.addCard(drawPile.popCard());
        }
        
        // Test reshuffle
        eights.reshuffle();
        
        // After reshuffle, discard pile should have only 1 card (the top card)
        assertEquals("Discard pile should have exactly 1 card after reshuffle", 
                     1, discardPile.size());
        // Draw pile should have cards (the ones that were reshuffled)
        assertTrue("Draw pile should have cards after reshuffle", 
                   drawPile.size() > 0);
    }

    @Test
    public void testNextPlayer() {
        Player playerOne = eights.getPlayerOne();
        Player playerTwo = eights.getPlayerTwo();
        
        // Test switching from player one to player two
        Player next = eights.nextPlayer(playerOne);
        assertEquals("Next player after player one should be player two", 
                     playerTwo, next);
        
        // Test switching from player two to player one
        next = eights.nextPlayer(playerTwo);
        assertEquals("Next player after player two should be player one", 
                     playerOne, next);
    }

    @Test
    public void testTakeTurn() {
        Player playerOne = eights.getPlayerOne();
        Hand playerOneHandBefore = playerOne.getHand();
        int initialHandSize = playerOneHandBefore.size();
        
        // Test taking a turn
        eights.takeTurn(playerOne);
        
        // After taking a turn, the hand size should change
        int finalHandSize = playerOneHandBefore.size();
        assertTrue("Hand size should change after taking a turn", 
                   finalHandSize != initialHandSize);
        
        // Check that output was produced
        String output = outputStreamCaptor.toString();
        assertTrue("Should print player name and card played", 
                   output.contains("plays"));
    }

    @Test
    public void testDisplayState() {
        // Test the displayState method by capturing output
        
        try {
            // Clear the output captor to start fresh
            outputStreamCaptor.reset();
            
            // Call displayState
            eights.displayState();
            
            // Verify the output contains expected elements
            String output = outputStreamCaptor.toString();
            
            // Check that player names appear in output (from player.display())
            assertTrue("Output should contain player one's name", 
                       output.contains("Allen"));
            assertTrue("Output should contain player two's name", 
                       output.contains("Chris"));
            
            // Check that discard pile information appears
            assertTrue("Output should contain discard pile information", 
                       output.contains("Discards"));
            
            // Check that draw pile size information appears
            assertTrue("Output should contain draw pile size information", 
                       output.contains("Draw pile:") && output.contains("cards"));
            
            // Verify the format of draw pile output
            Hand drawPile = eights.getDrawPile();
            String expectedDrawPileText = "Draw pile: " + drawPile.size() + " cards";
            assertTrue("Output should contain correct draw pile size", 
                       output.contains(expectedDrawPileText));
            
        } finally {
            // No cleanup needed since Scanner was removed
        }
    }

    @Test
    public void testDisplayStateOutputFormat() {
        // Test that displayState produces output in the expected format
        
        try {
            // Clear output buffer
            outputStreamCaptor.reset();
            
            // Call displayState
            eights.displayState();
            
            String output = outputStreamCaptor.toString();
            
            // Verify that output is not empty
            assertFalse("displayState should produce output", output.trim().isEmpty());
            
            // Verify that all three display calls produce output
            // The output should contain information from:
            // 1. one.display() - Player Allen's hand
            // 2. two.display() - Player Chris's hand  
            // 3. discardPile.display() - Discard pile contents
            // 4. Draw pile size information
            
            String[] lines = output.split("\n");
            assertTrue("Output should have multiple lines", lines.length > 3);
            
            // Check for specific components
            boolean hasPlayerOneInfo = false;
            boolean hasPlayerTwoInfo = false;
            boolean hasDiscardInfo = false;
            boolean hasDrawPileInfo = false;
            
            for (String line : lines) {
                if (line.contains("Allen")) hasPlayerOneInfo = true;
                if (line.contains("Chris")) hasPlayerTwoInfo = true;
                if (line.contains("Discards")) hasDiscardInfo = true;
                if (line.contains("Draw pile:")) hasDrawPileInfo = true;
            }
            
            assertTrue("Output should contain player one information", hasPlayerOneInfo);
            assertTrue("Output should contain player two information", hasPlayerTwoInfo);
            assertTrue("Output should contain discard pile information", hasDiscardInfo);
            assertTrue("Output should contain draw pile information", hasDrawPileInfo);
            
        } finally {
            // No cleanup needed since Scanner was removed
        }
    }

    @Test
    public void testDisplayStateWithDifferentGameStates() {
        // Test displayState with different game states
        
        try {
            // Test with modified game state
            Hand drawPile = eights.getDrawPile();
            Hand discardPile = eights.getDiscardPile();
            
            // Add a card to discard pile to change state
            if (!drawPile.isEmpty()) {
                discardPile.addCard(drawPile.popCard());
            }
            
            outputStreamCaptor.reset();
            eights.displayState();
            
            String output = outputStreamCaptor.toString();
            
            // Verify output reflects the current state
            assertFalse("displayState should produce output", output.trim().isEmpty());
            
            // Check that the current draw pile size is reflected
            assertTrue("Output should show current draw pile size", 
                       output.contains("Draw pile: " + drawPile.size() + " cards"));
            
        } finally {
            // No cleanup needed since Scanner was removed
        }
    }

    @Test
    public void testGameInitialization() {
        // Test that all necessary components are initialized
        assertNotNull("Player one should be initialized", eights.getPlayerOne());
        assertNotNull("Player two should be initialized", eights.getPlayerTwo());
        assertNotNull("Draw pile should be initialized", eights.getDrawPile());
        assertNotNull("Discard pile should be initialized", eights.getDiscardPile());
        
        // Test initial state
        assertFalse("Game should not be done initially", eights.isDone());
        
        // Test that players have cards
        assertTrue("Player one should have cards", eights.getPlayerOne().getHand().size() > 0);
        assertTrue("Player two should have cards", eights.getPlayerTwo().getHand().size() > 0);
        
        // Test that discard pile has exactly one card initially
        assertEquals("Discard pile should have exactly 1 card initially", 
                     1, eights.getDiscardPile().size());
    }

    // Tests for playGame method
    
    @Test
    public void testPlayGameCompletesWhenPlayerWins() {
        // Create a scenario where one player will win quickly
        Player playerOne = eights.getPlayerOne();
        Player playerTwo = eights.getPlayerTwo();
        
        // Empty player one's hand to create a winning condition
        while (playerOne.getHand().size() > 1) {
            playerOne.getHand().popCard();
        }
        
        try {
            // Clear output buffer
            outputStreamCaptor.reset();
            
            // Run the game
            eights.playGame();
            
            // Verify game completed (one player should have empty hand)
            assertTrue("Game should be done after playGame completes", eights.isDone());
            assertTrue("At least one player should have empty hand", 
                       playerOne.getHand().isEmpty() || playerTwo.getHand().isEmpty());
            
            // Verify output contains game elements
            String output = outputStreamCaptor.toString();
            assertTrue("Output should contain player names", 
                       output.contains("Allen") || output.contains("Chris"));
            assertTrue("Output should contain 'plays' indicating turns were taken", 
                       output.contains("plays"));
            
        } finally {
            // No cleanup needed since Scanner was removed
        }
    }
    
    @Test
    public void testPlayGameDisplaysFinalScores() {
        // Create a scenario where the game will end quickly
        Player playerOne = eights.getPlayerOne();
        
        // Make sure player one will win by having only one card
        while (playerOne.getHand().size() > 1) {
            playerOne.getHand().popCard();
        }
        
        try {
            outputStreamCaptor.reset();
            eights.playGame();
            
            String output = outputStreamCaptor.toString();
            
            // Verify that final scores are displayed
            // The displayScore method should be called for both players
            assertTrue("Output should contain score information", 
                       output.contains("score") || output.contains("Allen") && output.contains("Chris"));
            
        } finally {
            // No cleanup needed since Scanner was removed
        }
    }
    
    @Test
    public void testPlayGameAlternatesPlayers() {
        // Create a controlled game scenario
        Player playerOne = eights.getPlayerOne();
        Player playerTwo = eights.getPlayerTwo();
        
        // Reduce hand sizes to make game finish faster
        while (playerOne.getHand().size() > 2) {
            playerOne.getHand().popCard();
        }
        while (playerTwo.getHand().size() > 3) {
            playerTwo.getHand().popCard();
        }
        
        try {
            outputStreamCaptor.reset();
            eights.playGame();
            
            String output = outputStreamCaptor.toString();
            
            // Both players should have played (indicated by seeing both names in output)
            assertTrue("Both players should have taken turns", 
                       output.contains("Allen plays") && output.contains("Chris plays"));
            
        } finally {
            // No cleanup needed since Scanner was removed
        }
    }
    
    @Test
    public void testPlayGameWithEmptyHandWinsImmediately() {
        // Test edge case where a player starts with empty hand
        Player playerOne = eights.getPlayerOne();
        
        // Empty player one's hand completely
        while (!playerOne.getHand().isEmpty()) {
            playerOne.getHand().popCard();
        }
        
        try {
            outputStreamCaptor.reset();
            eights.playGame();
            
            // Game should be done immediately
            assertTrue("Game should be done when player has empty hand", eights.isDone());
            assertTrue("Player one should have empty hand", playerOne.getHand().isEmpty());
            
            String output = outputStreamCaptor.toString();
            // Should display final scores without any turns being taken
            assertFalse("No turns should be taken when game is already done", 
                        output.contains("plays"));
            
        } finally {
            // No cleanup needed since Scanner was removed
        }
    }
    
    @Test
    public void testPlayGameGameStateProgression() {
        // Test that the game state changes during play
        Player playerOne = eights.getPlayerOne();
        Player playerTwo = eights.getPlayerTwo();
        Hand discardPile = eights.getDiscardPile();
        
        // Record initial state
        int initialPlayerOneHandSize = playerOne.getHand().size();
        int initialPlayerTwoHandSize = playerTwo.getHand().size();
        int initialDiscardPileSize = discardPile.size();
        
        // Reduce hand sizes to make game finish reasonably quickly
        while (playerOne.getHand().size() > 2) {
            playerOne.getHand().popCard();
        }
        
        try {
            outputStreamCaptor.reset();
            eights.playGame();
            
            // Verify game state has changed
            int finalDiscardPileSize = discardPile.size();
            assertTrue("Discard pile should have more cards after game", 
                       finalDiscardPileSize > initialDiscardPileSize);
            
            // At least one player should have a different hand size (winner has empty hand)
            boolean handSizeChanged = (playerOne.getHand().size() != initialPlayerOneHandSize) ||
                                    (playerTwo.getHand().size() != initialPlayerTwoHandSize);
            assertTrue("At least one player's hand size should change", handSizeChanged);
            
        } finally {
            // No cleanup needed since Scanner was removed
        }
    }
    
    @Test
    public void testPlayGameProducesExpectedOutput() {
        // Test that playGame produces the expected types of output
        Player playerOne = eights.getPlayerOne();
        
        // Set up for a quick game
        while (playerOne.getHand().size() > 1) {
            playerOne.getHand().popCard();
        }
        
        try {
            outputStreamCaptor.reset();
            eights.playGame();
            
            String output = outputStreamCaptor.toString();
            
            // Verify different types of expected output
            assertTrue("Output should contain player names", 
                       output.contains("Allen") && output.contains("Chris"));
            assertTrue("Output should contain discard pile info", 
                       output.contains("Discards"));
            assertTrue("Output should contain draw pile info", 
                       output.contains("Draw pile:"));
            
            // Output should be substantial (not just empty or minimal)
            assertTrue("Output should be substantial", output.length() > 100);
            
        } finally {
            // No cleanup needed since Scanner was removed
        }
    }
}
