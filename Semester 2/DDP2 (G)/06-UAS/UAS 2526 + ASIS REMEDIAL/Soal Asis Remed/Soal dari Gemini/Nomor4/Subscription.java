public abstract class Subscription {
    protected double basePrice;
    protected String status;

    public Subscription(double basePrice) {
        this.basePrice = basePrice;
        status = "INACTIVE";
    }

    public abstract double calculateTax();

    public abstract void activate();

    public double getTotalBill() {
        return basePrice + calculateTax();
    }

    public String getStatus() {
        return status;
    }
}
