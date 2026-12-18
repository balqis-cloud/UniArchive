/**
 * A standard playing card.
 */
public class Card extends AbstractCard{

    public static String[] RANKS = {
        null, "Ace", "2", "3", "4", "5", "6", "7",
        "8", "9", "10", "Jack", "Queen", "King"};

    public static String[] SUITS = {
        "Clubs", "Diamonds", "Hearts", "Spades"};


    /**
     * Constructs a card of the given rank and suit.
     */
    public Card(int rank, int suit) {
        super(rank, suit);
    }

    /**
     * Returns a negative integer if this card comes before
     * the given card, zero if the two cards are equal, or
     * a positive integer if this card comes after the card.
     */
    @Override
    public int compareTo(AbstractCard that) {
        if (this.getRank() < that.getRank()) {
            return -1;
        }
        if (this.getRank() > that.getRank()) {
            return 1;
        }
        if (this.getSuit() < that.getSuit()) {
            return -1;
        }
        if (this.getSuit() > that.getSuit()) {
            return 1;
        }
        return 0;
    }

    /**
     * Returns a string representation of the card.
     */
    public String toString() {
        return RANKS[this.getRank()] + " of " + SUITS[this.getSuit()];
    }

}
