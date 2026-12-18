public class Pasien {
    // deklarasikan semua instance variable
    private String id;
    private String nama;
    private int umur;
    private String penyakit;

    // konstruktor
    public Pasien(String id, String nama, int umur, String penyakit) {
        this.id = id;
        this.nama = nama;
        this.umur = umur;
        this.penyakit = penyakit;
    }

    // getter semua field, setter untuk penyakit dan umur
    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public String getPenyakit() {
        return penyakit;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public void setPenyakit(String penyakit) {
        this.penyakit = penyakit;
    }

    // override toString()
    @Override
    public String toString() {
        return nama + " (ID: " + id + ", umur: " + umur + ", penyakit: " + penyakit + ")";
    }
}