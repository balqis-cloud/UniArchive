public class RegularShipping extends Shipping {
    private final double insuranceFee = 5000.0;
    
    public RegularShipping(double weight) {
        super(weight);
    }

    @Override
    public double calculateAdditionalFee() {
        return insuranceFee;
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

    public void trackStatus() {
        if (getStatus().equals("SHIPPED")) {
            System.out.printf("""
                \nTracking Resi: Paket sedang dalam perjalanan bersama kurir.
                """);
        } else {
            System.out.printf("""
                \nTracking Resi: Gagal melacak, paket masih di gudang asal.
                """);
        }
    }
}
