public class Main {
    public static void main(String[] args) {
        Pasien p1 = new Pasien("P001", "Budi Santoso", 34, "flu");
        Pasien p2 = new Pasien("P002", "Sari Dewi", 8, "demam");
        Pasien p3 = new Pasien("P003", "Hendra", 67, "hipertensi");
        System.out.println("[KLINIK] Pasien terdaftar: " + p1);
        System.out.println("[KLINIK] Pasien terdaftar: " + p2);
        System.out.println("[KLINIK] Pasien terdaftar: " + p3);

        Klinik klinik = new Klinik();
        
        // TODO 5a: daftarkan p1, p2, p3 (gunakan try-catch)
        /* your code here */
        
        // TODO 5b: cari pasien ID "P002" — harus ditemukan
        /* your code here */
        
        // TODO 5c: cari pasien ID "P999" — harus melempar exception
        /* your code here */
    }
}