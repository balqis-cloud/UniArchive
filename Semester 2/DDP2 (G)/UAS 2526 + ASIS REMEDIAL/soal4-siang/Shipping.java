public abstract class Shipping{
    protected double weight;
    protected String status;

    public Shipping(double weight) {
        this.weight = weight;
        status = "PENDING";
    }

    public abstract double calculateAdditionalFee();

    public abstract void ship();

    public double getTotalCost() {
        return weight * 10000 + calculateAdditionalFee();
    }

    public String getStatus() {
        return status;
    }

    public String setStatus(String x) {
        status = x;
        return x;
    }
}