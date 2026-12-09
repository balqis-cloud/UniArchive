public class Main {
    public static void main(String[] args){

        // SKENARIO 1 - Mengirim dengan Regular
        RegularShipping paketReg1 = new RegularShipping(3);
        
        /**
         * Memanggil .ship() ini akan mencetak 
         * --- Memproses Pengiriman dengan Pengiriman Regular ---
         * Berat Barang: 3.0
         * Biaya Tambahan: Rp5000.0
         * Total Biaya: Rp35000.0
         * Status Pengiriman: SHIPPED
         */
        paketReg1.ship();

        /**
         * Memanggil .trackStatus() ini akan mencetak 
         * Tracking Resi: Paket sedang dalam perjalanan bersama kurir.
         */
        paketReg1.trackStatus();

        // SKENARIO 2 - Pengiriman dengan Regular
        RegularShipping paketReg2 = new RegularShipping(3);
        
        /**
         * Memanggil .trackStatus() ini akan mencetak pesan berikut karena barang belum dikirim
         * Tracking Resi: Gagal melacak, paket masih di gudang asal.
         */
        paketReg2.trackStatus();

        // SKENARIO 3 - Pengiriman dengan Cargo
        CargoShipping paketCargo = new CargoShipping(3);
        
        /**
         * Memanggil .ship() ini akan mencetak 
         * --- Memproses Pengiriman dengan Pengiriman Cargo ---
         * Berat Barang: 3.0
         * Biaya Tambahan: Rp1500.0
         * Total Biaya: Rp31500.0
         * Status Pengiriman: SHIPPED
         */
        paketCargo.ship();        
    }
}
