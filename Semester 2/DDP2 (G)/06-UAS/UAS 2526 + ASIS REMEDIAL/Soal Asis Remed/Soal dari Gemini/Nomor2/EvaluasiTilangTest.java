import static org.junit.Assert.*;
import org.junit.Test;

public class EvaluasiTilangTest {

    @Test
    public void testAman() {
        EvaluasiTilang t = new EvaluasiTilang("B 1234 CD", 80, 100, JenisKendaraan.MOBIL_PRIBADI);
        assertEquals("Aman: Tidak ada pelanggaran.", t.cekSanksi());
    }

    @Test
    public void testPelanggaranRinganMotor() {
        EvaluasiTilang t = new EvaluasiTilang("D 5678 EF", 70, 60, JenisKendaraan.MOTOR); // Selisih 10
        assertEquals("Tilang Ringan: Denda Rp100.000", t.cekSanksi());
    }

    @Test
    public void testPelanggaranRinganKendaraanBerat() {
        EvaluasiTilang t = new EvaluasiTilang("H 9012 IJ", 90, 80, JenisKendaraan.KENDARAAN_BERAT); // Selisih 10
        assertEquals("Tilang Berat: Denda Rp500.000", t.cekSanksi());
    }

    @Test
    public void testPelanggaranEkstremMobil() {
        EvaluasiTilang t = new EvaluasiTilang("B 1111 AA", 150, 100, JenisKendaraan.MOBIL_PRIBADI); // Selisih 50
        assertEquals("Tilang Berat: Denda Rp750.000", t.cekSanksi());
    }

    @Test
    public void testTindakPidanaKendaraanBerat() {
        EvaluasiTilang t = new EvaluasiTilang("B 2222 BB", 110, 80, JenisKendaraan.KENDARAAN_BERAT); // Selisih 30
        assertEquals("Tindak Pidana: Denda Rp2.000.000 dan Kendaraan Disita", t.cekSanksi());
    }
}