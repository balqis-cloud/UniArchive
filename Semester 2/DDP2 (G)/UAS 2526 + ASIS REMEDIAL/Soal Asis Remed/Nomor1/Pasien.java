public class Pasien {
    private String nama;
    private String nomorRM;
    private Dokter dokterPenanggung;

    public Pasien(String nama, String nomorRM) {
        this.nama = nama;
        this.nomorRM = nomorRM;
    }

    public String getNama() {
        return this.nama;
    }

    public String getNomorRM() {
        return this.nomorRM;
    }

    public Dokter getDokterPenanggung() {
        return dokterPenanggung;
    }

    public String daftarKeDokter(Dokter d) {
        if (dokterPenanggung != null) {
            return "Pendaftaran gagal! " + getNama() + " sudah terdaftar ke dokter penanggung.";
        } 

        d.tambahPasien();
        dokterPenanggung = d;
        return "Pendaftaran sukses! " + d.getNama() + " sekarang menangani " + getNama() + ".";
    }
}
