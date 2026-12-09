/**
 * Concrete implementation of AbstractPlayer for testing purposes.
 */
public class TestPlayer extends AbstractPlayer {
    public TestPlayer(String name) {
        super(name);
    }

    @Override
    public AbstractCard drawForMatch(CardPlay cardPlay, AbstractCard prev) {
        // Simple test implementation - just draw one card
        AbstractCard card = cardPlay.drawCard();
        if (cardMatches(card, prev)) {
            return card;
        } else {
            getHand().addCard(card);
            return null;
        }
    }

    @Override
    public boolean cardMatches(AbstractCard card1, AbstractCard card2) {
        // Simple test implementation - match by rank or suit
        return card1.getRank() == card2.getRank() || card1.getSuit() == card2.getSuit();
    }

    @Override
    public int score() {
        // Simple test implementation - sum of ranks
        int sum = 0;
        for (int i = 0; i < getHand().size(); i++) {
            sum += getHand().getCard(i).getRank();
        }
        return sum;
    }
}
