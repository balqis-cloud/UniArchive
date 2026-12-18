public class SistemKlinik {

    public static void main(String[] args) {
        Dokter dr1 = new Dokter("Dr. Sarah");
        Dokter dr2 = new Dokter("Dr. Kevin");

        Pasien p1 = new Pasien("Rini", "RM-001");
        Pasien p2 = new Pasien("Tono", "RM-002");
        Pasien p3 = new Pasien("Lina", "RM-003");

        System.out.println("=== Sistem Pendaftaran Pasien Klinik ===");

        System.out.println(p1.daftarKeDokter(dr1));
        System.out.println(p2.daftarKeDokter(dr2));
        System.out.println(p1.daftarKeDokter(dr2));
    }
}