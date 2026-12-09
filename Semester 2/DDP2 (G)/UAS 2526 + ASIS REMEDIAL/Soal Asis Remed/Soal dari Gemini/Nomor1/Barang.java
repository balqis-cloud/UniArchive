public class Barang {
    private String kodeBarang;
    String namaBarang;
    Gudang lokasiGudang;

    public Barang(String kode, String nama) {
        this.kodeBarang = kode;
        this.namaBarang = nama;
        lokasiGudang = null;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public Gudang getLokasiGudang() {
        return lokasiGudang;
    }

    public String simpanKeGudang(Gudang g) {
        if (lokasiGudang != null) {
            return "Gagal! " + getNamaBarang() + " sudah berada di dalam gudang.";
        } 

        if (g.getJumlahBarangSaatIni() == g.getKapasitas()) {
            return "Gagal! Kapasitas " + g.getNama() + " sudah penuh.";
        }

        g.tambahBarang();
        lokasiGudang = g;
        return "Sukses! " + getNamaBarang() + " dimasukkan ke " + g.getNama() + ".";
    }
}
