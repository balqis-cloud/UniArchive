/**
 * A player in a game of crazy eights.
 */
public class Player extends AbstractPlayer{

    /**
     * Constructs a player with an empty hand.
     */
    public Player(String name) {
       super(name);
    }

    /**
     * Draws cards until a match is found.
     */
    public AbstractCard drawForMatch(CardPlay cardPlay, AbstractCard prev) {
        while (true) {
            Eights eights = (Eights) cardPlay;
            Card card = (Card) eights.drawCard();
            System.out.println(this.getName() + " draws " + card);
            if (cardMatches(card, prev)) {
                return card;
            }
            this.getHand().addCard((Card)card);
        }
    }

    /**
     * Checks whether two cards match.
     */
    public boolean cardMatches(AbstractCard card1, AbstractCard card2) {
        return card1.getSuit() == card2.getSuit()
            || card1.getRank() == card2.getRank()
            || card1.getRank() == 8;
    }

    /**
     * Calculates the player's score (penalty points).
     */
    public int score() {
        int sum = 0;
        for (int i = 0; i <  this.getHand().size(); i++) {
            Card card = (Card) this.getHand().getCard(i);
            int rank = card.getRank();
            if (rank == 8) {
                sum -= 20;
            } else if (rank > 10) {
                sum -= 10;
            } else {
                sum -= rank;
            }
        }
        return sum;
    }

}
