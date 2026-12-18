import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LogistikTest {
    private Gudang gudangA;
    private Barang b1, b2, b3;

    @Before
    public void setUp() {
        gudangA = new Gudang("Gudang Utara", 2); // Kapasitas cuma 2
        b1 = new Barang("BRG1", "Laptop");
        b2 = new Barang("BRG2", "Monitor");
        b3 = new Barang("BRG3", "Keyboard");
    }

    @Test
    public void testSimpanSukses() {
        assertEquals("Sukses! Laptop dimasukkan ke Gudang Utara.", b1.simpanKeGudang(gudangA));
        assertEquals(gudangA, b1.getLokasiGudang());
        assertEquals(1, gudangA.getJumlahBarangSaatIni());
    }

    @Test
    public void testGagalKarenaSudahDisimpan() {
        b1.simpanKeGudang(gudangA);
        Gudang gudangB = new Gudang("Gudang Selatan", 5);
        assertEquals("Gagal! Laptop sudah berada di dalam gudang.", b1.simpanKeGudang(gudangB));
    }

    @Test
    public void testGagalKarenaGudangPenuh() {
        b1.simpanKeGudang(gudangA);
        b2.simpanKeGudang(gudangA); // GudangA sekarang penuh (kapasitas 2)
        assertEquals("Gagal! Kapasitas Gudang Utara sudah penuh.", b3.simpanKeGudang(gudangA));
        assertEquals(2, gudangA.getJumlahBarangSaatIni());
        assertNull(b3.getLokasiGudang());
    }
}