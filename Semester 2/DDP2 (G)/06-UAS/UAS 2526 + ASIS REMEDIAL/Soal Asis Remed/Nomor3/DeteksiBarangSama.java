public class DeteksiBarangSama {
    private String[] keranjang1;
    private String[] keranjang2;

    public DeteksiBarangSama(String[] k1, String[] k2) {
        this.keranjang1 = k1;
        this.keranjang2 = k2;
    }

    public int hitungBarangSama() {
        int totalSama = 0;

        if (this.keranjang1 == null || this.keranjang2 == null) {
            return -1;
        }

        for (int i = 0; i < this.keranjang1.length; i++) {
            for (int j = 0; j < this.keranjang2.length; j++) {
                if (this.keranjang1[i].equals(this.keranjang2[j])) {
                    totalSama++;
                }
            }
        }
        return totalSama;
    }
}
