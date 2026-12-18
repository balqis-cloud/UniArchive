public class SistemPoin {
    String[] keranjangBelanja;
    String[] daftarBarangPromo;

    public SistemPoin(String[] kB, String[] dB) {
        this.keranjangBelanja = kB;
        this.daftarBarangPromo = dB;
    }

    public int hitungTotalPoinPromo() {
        int total = 0;

        if (this.keranjangBelanja == null || this.daftarBarangPromo == null) {
            return -1;
        }

        for (int i = 0 ; i < this.keranjangBelanja.length ; i++) {
            for (int j = 0 ; j < this.daftarBarangPromo.length ; j++){
                if (this.keranjangBelanja[i].equals(this.daftarBarangPromo[j])) {
                    total += 10;
                }
            }
        }

        return total;
    }
}
