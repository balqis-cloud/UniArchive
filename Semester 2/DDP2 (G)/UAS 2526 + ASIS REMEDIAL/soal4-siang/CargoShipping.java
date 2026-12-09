public class CargoShipping extends Shipping {
    private final double extraFeeRate = 0.05;

    public CargoShipping(double weight) {
        super(weight);
    }

    @Override
    public double calculateAdditionalFee() {
        return weight * 10000 * extraFeeRate;
    }

    @Override
    public void ship() {
        setStatus("SHIPPED");

        System.out.printf("""
                \n--- Memproses Pengiriman dengan Pengiriman Regular ---
                Berat Barang: %.1f
                Biaya Tambahan: Rp%.1f
                Total Biaya: Rp%.1f
                Status Pengiriman: %s
                """, weight, calculateAdditionalFee(), getTotalCost(), getStatus());
    }
}