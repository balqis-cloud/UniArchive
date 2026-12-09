public abstract class Payment{
    protected double amount;
    protected String status;

    public Payment(double amount) {
        this.amount = amount;
        status = "PENDING";
    }

    public abstract double calculateAdminFee();

    public abstract void pay();

    public double getAmount() {
        return amount;
    }

    public double getTotalBill() {
        return amount + calculateAdminFee();
    }

    public String getStatus() {
        return status;
    }

    public String setStatus(String x) {
        status = x;
        return x;
    }
}