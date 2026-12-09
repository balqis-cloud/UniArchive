public abstract class AbstractCard implements Comparable<AbstractCard>{
    private final int rank;
    private final int suit;

    public AbstractCard(int rank, int suit){
        this.rank = rank;
        this.suit = suit;
    }
     /**
     * Returns true if the given card has the same
     * rank AND same suit; otherwise returns false.
     */
    public boolean equals(Card that) {
        return this.rank == that.getRank()
            && this.suit == that.getSuit();
    }

    /**
     * Gets the card's rank.
     */
    public int getRank() {
        return this.rank;
    }

    /**
     * Gets the card's suit.
     */
    public int getSuit() {
        return this.suit;
    }

    /**
     * Returns the card's index in a sorted deck of 52 cards.
     */
    public int position() {
        return this.suit * 13 + this.rank - 1;
    }

    public abstract String toString();


}
