public class MusicSubscription extends Subscription {
    private final double taxPercent = 0.05;
    
    public MusicSubscription(double basePrice) {
        super(basePrice);
    }

    @Override
    public double calculateTax() {
        return basePrice * taxPercent;
    }

    @Override
    public void activate() {
        status = "ACTIVE";
        System.out.println("Langganan Musik diaktifkan.");
    }
}
