public class DebitCard extends Payment implements Refundable {
    private double adminFeePercent = 0.02;

    public DebitCard(double amount) {
        super(amount);
    }

    @Override
    public double calculateAdminFee() {
        return adminFeePercent * amount;
    }

    @Override
    public void pay() {
        setStatus("SUCCESS");

        System.out.printf("""
                \n--- Memproses Pembayaran QRIS ---
                Harga Barang: Rp%.1f
                Biaya Admin: Rp%.1f
                Total Tagihan: Rp%.1f
                Status Transaksi: %s
                """, getAmount(), calculateAdminFee(), getTotalBill(), getStatus());
    }

    public void refund() {
        if (getStatus().equals("SUCCESS")) {
            setStatus("REFUNDED");

            System.out.printf("""
                    \n--- Proses Refund Kartu Debit ---
                    Refund berhasil! Uang sebesar Rp%.1f dikembalikan.
                    Status Transaksi Terbaru: %s
                    """, getAmount(), getStatus());

        } else {    
            System.out.printf("""
                    \nRefund gagal. Status transaksi: %s
                    """, getStatus());
        }
    }
}
