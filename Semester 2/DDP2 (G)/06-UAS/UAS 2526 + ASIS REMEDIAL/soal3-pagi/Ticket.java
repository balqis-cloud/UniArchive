public abstract class Ticket {
    private String movieName;
    private double basePrice;
    private String seatNumber;

    public Ticket(String movieName, double basePrice, String seatNumber) {
        this.movieName = movieName;
        this.basePrice = basePrice;
        this.seatNumber = seatNumber;
    }

    public String getMovieName() {
        return movieName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String seatNumber() {
        return seatNumber;
    }

    public abstract double getFinalPrice();

    public abstract String ticketType();
}
