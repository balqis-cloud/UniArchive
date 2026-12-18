public class Gudang {
    private String namaGudang;
    int kapasitasMaksimal;
    int jumlahBarangSaatIni;

    public Gudang(String nama, int kapasitas) {
        this.namaGudang = nama;
        this.kapasitasMaksimal = kapasitas;
        jumlahBarangSaatIni = 0;
    }

    public String getNama() {
        return namaGudang;
    }

    public int getKapasitas() {
        return kapasitasMaksimal;
    }

    public int getJumlahBarangSaatIni() {
        return jumlahBarangSaatIni;
    }

    public void tambahBarang() {
        jumlahBarangSaatIni++;
    }
}
