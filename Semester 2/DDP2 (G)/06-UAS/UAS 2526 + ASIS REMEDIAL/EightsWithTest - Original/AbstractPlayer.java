public abstract class AbstractPlayer {
    private String name;
    private Hand hand;

    /**
     * Constructs a player with an empty hand.
     */
    public AbstractPlayer(String name) {
        this.name = name;
        this.hand = new Hand(name);
    }

    /**
     * Gets the player's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the player's hand.
     */
    public Hand getHand() {
        return hand;
    }

    /**
     * Removes and returns a legal card from the player's hand.
     */
    public AbstractCard play(CardPlay cardPlay, AbstractCard prev) {
        AbstractCard card = searchForMatch(prev);
        if (card == null) {
            card = drawForMatch(cardPlay, prev);
        }
        return card;
    }

    /**
     * Searches the player's hand for a matching card.
     */
    public AbstractCard searchForMatch(AbstractCard prev) {
        for (int i = 0; i < hand.size(); i++) {
            AbstractCard card = hand.getCard(i);
            if (cardMatches(card, prev)) {
                return hand.popCard(i);
            }
        }
        return null;
    }

    /**
     * Draws cards until a match is found.
     */
    public abstract AbstractCard drawForMatch(CardPlay cardPlay, AbstractCard prev);

    /**
     * Checks whether two cards match.
     */
    public abstract boolean cardMatches(AbstractCard card1, AbstractCard card2);

    /**
     * Calculates the player's score (penalty points).
     */
    public abstract int score();
    /**
     * Displays the player's hand.
     */
    public void display() {
        hand.display();
    }

    /**
     * Displays the player's name and score.
     */
    public void displayScore() {
        System.out.println(name + " has " + score() + " points");
    }
}
