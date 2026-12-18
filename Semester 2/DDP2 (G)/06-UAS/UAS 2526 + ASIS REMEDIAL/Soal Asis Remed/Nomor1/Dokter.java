public class Dokter {
    private String nama;
    private int jumlahPasien;

    public Dokter(String nama) {
        this.nama = nama;
        jumlahPasien = 0;
    }

    public String getNama() {
        return nama;
    }

    public int getJumlahPasien() {
        return jumlahPasien;
    }

    public void tambahPasien() {
        jumlahPasien++;
    }
}
