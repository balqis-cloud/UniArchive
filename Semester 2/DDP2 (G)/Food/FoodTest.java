import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class FoodTest {
    FoodData FoodData1;
    FoodData FoodData2;
    FoodData FoodData3;

    @Before
    public void Setup() {
        FoodData1 = new FoodData("Nasi Uduk",  3, 10000, "nasi",    "santan", "telur");
        FoodData2 = new FoodData("Jus Mangga", 0,  5000, "air",     "mangga", "susu");
        FoodData3 = new FoodData("Ketoprak",   2,  5000, "ketupat", "kacang", "kecap");
    }

    // ===== GETTER TEST =====

    @Test
    public void getterTest() {
        // getNama
        assertEquals("Nasi Uduk",  FoodData1.getNama());
        assertEquals("Jus Mangga", FoodData2.getNama());
        assertEquals("Ketoprak",   FoodData3.getNama());

        // getStok
        assertEquals(3, FoodData1.getStok());
        assertEquals(0, FoodData2.getStok());
        assertEquals(2, FoodData3.getStok());

        // getHarga
        assertEquals(10000, FoodData1.getHarga());
        assertEquals(5000,  FoodData2.getHarga());
        assertEquals(5000,  FoodData3.getHarga());

        // getIngredients
        assertArrayEquals(new String[]{"nasi", "santan", "telur"},       FoodData1.getIngredients());
        assertArrayEquals(new String[]{"air", "mangga", "susu"},         FoodData2.getIngredients());
        assertArrayEquals(new String[]{"ketupat", "kacang", "kecap"},    FoodData3.getIngredients());
    }

    // ===== TOTAL HARGA TEST =====

    @Test
    public void totalHargaTest() {
        // qty=2, diskon=50%: (10000*2) - (20000*50/100) = 20000 - 10000 = 10000
        assertEquals(10000, FoodData1.totalHarga(2, 50));

        // qty=1, diskon=0%: 5000*1 - 0 = 5000
        assertEquals(5000, FoodData2.totalHarga(1, 0));

        // qty=3, diskon=100%: (5000*3) - (15000*100/100) = 0
        assertEquals(0, FoodData3.totalHarga(3, 100));

        // qty=1, diskon=10%: 10000 - 1000 = 9000
        assertEquals(9000, FoodData1.totalHarga(1, 10));
    }

    // ===== CHECK AVAIL TEST =====

    @Test
    public void checkAvailTest() {
        // Stok > 0 → tersedia
        assertEquals("tersedia",       FoodData1.checkAvail());
        assertEquals("tersedia",       FoodData3.checkAvail());

        // Stok = 0 → tidak tersedia
        assertEquals("tidak tersedia", FoodData2.checkAvail());
    }

    // ===== CARI KOMPOSISI TEST =====

    @Test
    public void cariKomposisiTest() {
        // Tidak ada alergen cocok
        assertEquals(0, FoodData1.cariKomposisi(0, 0, "ayam", "gula"));

        // Satu alergen cocok
        assertEquals(1, FoodData1.cariKomposisi(0, 0, "nasi", "gula"));

        // Dua alergen cocok
        assertEquals(2, FoodData1.cariKomposisi(0, 0, "nasi", "telur"));

        // Mulai dari index tengah
        assertEquals(1, FoodData1.cariKomposisi(0, 1, "santan", "gula"));

        // Index sudah habis → kembalikan totalFound
        assertEquals(3, FoodData1.cariKomposisi(3, 3, "nasi", "telur"));
    }

    // ===== PESAN MAKANAN TEST =====

    @Test
    public void pesanMakananTest() {
        // Stok ada, 0 alergen cocok → sukses, stok berkurang
        assertEquals("Pembelian sukses!", FoodData1.pesanMakanan("ayam", "gula"));
        assertEquals(2, FoodData1.getStok()); // Stok berkurang dari 3 → 2

        // Stok ada, 1 alergen cocok → sukses (< 2)
        assertEquals("Pembelian sukses!", FoodData1.pesanMakanan("nasi", "gula"));
        assertEquals(1, FoodData1.getStok());

        // Stok ada, 2 alergen cocok → gagal
        assertEquals("Pembelian gagal!", FoodData3.pesanMakanan("kacang", "kecap"));
        assertEquals(2, FoodData3.getStok()); // Stok tidak berkurang

        // Stok = 0 → gagal
        assertEquals("Pembelian gagal!", FoodData2.pesanMakanan("air", "gula"));
        assertEquals(0, FoodData2.getStok()); // Stok tetap 0

        // Stok habis setelah beberapa pemesanan
        FoodData3.pesanMakanan("x", "y"); // stok 2→1
        FoodData3.pesanMakanan("x", "y"); // stok 1→0
        assertEquals("Pembelian gagal!", FoodData3.pesanMakanan("x", "y")); // stok 0 → gagal
    }
}