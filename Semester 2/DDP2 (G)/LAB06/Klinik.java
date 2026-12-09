import java.util.ArrayList;

public class Klinik {
    private ArrayList<Pasien> daftarPasien = new ArrayList<>();

    // TODO 3: daftarkanPasien — lempar IdDuplikatException jika ID sudah ada
    public void daftarkanPasien(Pasien p) throws IdDuplikatException {
        for (Pasien existing : daftarPasien) {
            if (existing.getId().equals(p.getId())) {
                throw new IdDuplikatException(p.getId());
            }
        }
        daftarPasien.add(p);
        System.out.println("[KLINIK] Pasien terdaftar: " + p);
    }

    // TODO 4: cariPasien — lempar PasienTidakDitemukanException jika tidak ada
    public Pasien cariPasien(String id) throws PasienTidakDitemukanException {
        for (Pasien p : daftarPasien) {
            if (p.getId().equals(id)) {
                return p; 
            }
        }
        throw new PasienTidakDitemukanException(id);
    }

    public int getTotalPasien() { 
        return daftarPasien.size(); 
    }
}
