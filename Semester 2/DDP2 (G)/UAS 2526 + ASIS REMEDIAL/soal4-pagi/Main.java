public class Main {
    public static void main(String[] args){

        // SKENARIO 1 - Membayar dengan QRIS
        QRISPayment qris1 = new QRISPayment(100000.0);
        
        /**
         * Memanggil .pay() ini akan mencetak 
         * --- Memproses Pembayaran QRIS ---
         * Harga Barang: Rp100000.0
         * Biaya Admin (Flat): Rp200.0
         * Total Tagihan: Rp100200.0
         * Status Transaksi: SUCCESS
         */
        qris1.pay();

        // SKENARIO 2 - Membayar dengan Debit Card dan refund gagal karena belum membayar
        DebitCard debit1 = new DebitCard(100000.0);

        /**
         * Memanggil .refund() akan mencetak
         * Refund gagal. Status transaksi: PENDING
         */
        debit1.refund();

        // SKENARIO 3 - Pembayaran dengan Debit Card dan refund sukses karena sudah membayar
        DebitCard debit2 = new DebitCard(100000.0);

        /**
         * Memanggil .pay() ini akan mencetak
         * --- Memproses Pembayaran Kartu Debit ---
         * Harga Barang: Rp100000.0
         * Biaya Admin: Rp2000.0
         * Total Tagihan: Rp102000.0
         * Status Transaksi: SUCCESS
         */
        debit2.pay();
        
        /**
         * Memanggil .refund() ini akan mencetak
         * --- Proses Refund Kartu Debit ---
         * Refund berhasil! Uang sebesar Rp100000.0 dikembalikan.
         * Status Transaksi Terbaru: REFUNDED
         */
        debit2.refund();
    }
}
