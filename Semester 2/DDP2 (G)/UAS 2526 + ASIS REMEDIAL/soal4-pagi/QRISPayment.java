public class QRISPayment extends Payment {
    private final double flatFee = 200.0;

    public QRISPayment(double amount){
        super(amount);
    }

    @Override
    public double calculateAdminFee() {
        return flatFee;
    }

    @Override
    public void pay(){
        setStatus("SUCCESS");

        System.out.printf("""
                \n--- Memproses Pembayaran QRIS ---
                Harga Barang: Rp%.1f
                Biaya Admin (Flat): Rp%.1f
                Total Tagihan: Rp%.1f
                Status Transaksi: %s
                """, getAmount(), calculateAdminFee(), getTotalBill(), getStatus());
    }
}