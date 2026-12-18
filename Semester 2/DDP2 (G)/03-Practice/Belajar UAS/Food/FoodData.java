public class FoodData {
    private String nama;
    private int stokGudang;
    private int harga;
    private String[] kandunganBahan;

    public FoodData(String name, int stok, int price, String bahan1, String bahan2, String bahan3) {
        this.nama = name;
        this.stokGudang = stok;
        this.harga = price;
        this.kandunganBahan = new String[]{bahan1, bahan2, bahan3};
    }

    public String getNama() {
        return nama;
    }

    public int getStok() {
        return stokGudang;
    }

    public int getHarga() {
        return harga;
    }

    public String[] getIngredients() {
        return kandunganBahan;
    }

    public int totalHarga(int qty, int diskon) {
        int subtotal = harga * qty;
        return subtotal - (subtotal * diskon / 100);
    }

    public String checkAvail() {
        if (stokGudang > 0) return "tersedia";
        return "tidak tersedia";
    }

    public int cariKomposisi(int totalFound, int index, String bahanAlergen1, String bahanAlergen2) {
        if (index >= kandunganBahan.length) return totalFound;
        String bahan = kandunganBahan[index];
        if (bahan.equals(bahanAlergen1) || bahan.equals(bahanAlergen2)) {
            totalFound++;
        }
        return cariKomposisi(totalFound, index + 1, bahanAlergen1, bahanAlergen2);
    }

    public String pesanMakanan(String bahanAlergi1, String bahanAlergi2) {
        if (stokGudang > 0 && cariKomposisi(0, 0, bahanAlergi1, bahanAlergi2) < 2) {
            stokGudang--;
            return "Pembelian sukses!";
        }
        return "Pembelian gagal!";
    }
}