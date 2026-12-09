/**
 * Concrete implementation of AbstractCard for testing purposes.
 */
public class TestCard extends AbstractCard {
    public TestCard(int rank, int suit) {
        super(rank, suit);
    }

    @Override
    public String toString() {
        return "TestCard(" + getRank() + "," + getSuit() + ")";
    }

    @Override
    public int compareTo(AbstractCard other) {
        return Integer.compare(this.position(), other.position());
    }
}
