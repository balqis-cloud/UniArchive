public class AntrianDokter {
    private String namaDokter;
    private String namaPasien;    
    private Pasien[] antrian;
    private int jumlah;

    public AntrianDokter(String namaDokter, int kapasitas) {
        this.namaDokter = namaDokter;
        this.antrian = new Pasien[kapasitas]; 
        this.jumlah = 0;
    }

    public void tambahPasien(Pasien p) throws AntrianPenuhException {
        if (jumlah >= antrian.length) {
            throw new AntrianPenuhException(namaDokter, p.getNama());
        }
    }

    public int getSlotTersedia() {
        return antrian.length - jumlah;
    }

    public void printInfo() {
        System.out.println("[ANTRIAN] Dokter " + namaDokter + 
                           " — slot tersedia: " + getSlotTersedia());
    }

    public int getJumlah() { return jumlah; }
}