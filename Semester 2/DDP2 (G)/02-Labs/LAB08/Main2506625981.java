import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// ========== Abstract Class Barang ==========
abstract class Barang {
    private String kodeBarang;
    private String nama;
    private double berat;
    private int stok;
    private double harga;

    public Barang(String kodeBarang, String nama, double berat, int stok, double harga) {
        this.kodeBarang = kodeBarang;
        this.nama = nama;
        this.berat = berat;
        this.stok = stok;
        this.harga = harga;
    }

    public String getKodeBarang() { return kodeBarang; }
    public String getNama() { return nama; }
    public double getBerat() { return berat; }
    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }
    public double getHarga() { return harga; }

    @Override
    public String toString() {
        return String.format("[%s] %s | Berat: %.2f kg | Stok: %d | Harga: Rp%,.2f",
                kodeBarang, nama, berat, stok, harga);
    }
}

// ========== Subclass Elektronik ==========
class Elektronik extends Barang {
    public Elektronik(String kodeBarang, String nama, double berat, int stok, double harga) {
        super(kodeBarang, nama, berat, stok, harga);
    }
}

// ========== Subclass Furnitur ==========
class Furnitur extends Barang {
    public Furnitur(String kodeBarang, String nama, double berat, int stok, double harga) {
        super(kodeBarang, nama, berat, stok, harga);
    }
}

// ========== Generic Class Gudang ==========
class Gudang<T extends Barang> {
    private String namaGudang;
    private int kapasitas;
    private List<T> daftarBarang;

    public Gudang(String namaGudang, int kapasitas) {
        this.namaGudang = namaGudang;
        this.kapasitas = kapasitas;
        this.daftarBarang = new ArrayList<>();
    }

    public boolean tambahBarang(T barang) {
        if (daftarBarang.size() >= kapasitas) {
            System.out.println("Gagal menambahkan " + barang.getNama() +
                               ": Gudang '" + namaGudang + "' sudah penuh!");
            return false;
        }

        boolean kodeSudahAda = daftarBarang.stream()
                .anyMatch(b -> b.getKodeBarang().equals(barang.getKodeBarang()));

        if (kodeSudahAda) {
            System.out.println("Gagal menambahkan " + barang.getNama() +
                               ": Kode barang '" + barang.getKodeBarang() + "' sudah ada!");
            return false;
        }

        daftarBarang.add(barang);
        System.out.println("Berhasil menambahkan " + barang.getNama() +
                           " ke Gudang '" + namaGudang + "'");
        return true;
    }

    public List<T> cariBarang(String keyword) {
        return daftarBarang.stream()
                .filter(b -> b.getNama().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public void tampilkanIsi() {
        System.out.println("\n===== Gudang: " + namaGudang +
                           " (Kapasitas: " + kapasitas +
                           ", Terisi: " + daftarBarang.size() + ") =====");
        if (daftarBarang.isEmpty()) {
            System.out.println("(kosong)");
        } else {
            daftarBarang.forEach(System.out::println);
        }
    }

    public double totalNilaiInventori() {
        return daftarBarang.stream()
                .mapToDouble(b -> b.getHarga() * b.getStok())
                .sum();
    }

    public int getJumlahBarang() { return daftarBarang.size(); }
    public List<T> getDaftarBarang() { return new ArrayList<>(daftarBarang); }
}

// ========== Main Class ==========
public class Main2506625981 {
    public static void main(String[] args) {
        Gudang<Elektronik> gudangElektronik = new Gudang<>("Elektronik A", 3);
        Gudang<Furnitur> gudangFurnitur = new Gudang<>("Furnitur B", 2);

        gudangElektronik.tambahBarang(new Elektronik("E001", "Laptop Asus Vivobook", 1.8, 10, 12_500_000));
        gudangElektronik.tambahBarang(new Elektronik("E002", "Monitor Samsung 24\"", 3.5, 5, 2_800_000));
        gudangElektronik.tambahBarang(new Elektronik("E003", "Keyboard Mechanical", 0.9, 20, 950_000));
        gudangElektronik.tambahBarang(new Elektronik("E004", "Mouse Wireless", 0.2, 15, 350_000)); // gagal penuh
        gudangElektronik.tambahBarang(new Elektronik("E002", "Monitor Curved", 4.0, 2, 4_000_000)); // gagal duplikat

        gudangElektronik.tampilkanIsi();

        System.out.println("\n--- Pencarian 'asus' di Gudang Elektronik ---");
        List<Elektronik> hasilCari = gudangElektronik.cariBarang("asus");
        if (hasilCari.isEmpty()) {
            System.out.println("Tidak ditemukan.");
        } else {
            hasilCari.forEach(System.out::println);
        }

        System.out.printf("%nTotal nilai inventori: Rp%,.2f%n", gudangElektronik.totalNilaiInventori());

        gudangFurnitur.tambahBarang(new Furnitur("F001", "Meja Kayu Jati", 25.0, 3, 2_200_000));
        gudangFurnitur.tambahBarang(new Furnitur("F002", "Kursi Ergonomis", 8.0, 8, 1_500_000));
        gudangFurnitur.tampilkanIsi();
    }
}