import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class SistemKlinikTest {

    private Dokter drSarah;
    private Pasien p1, p2, p3;

    @Before
    public void setUp() {
        drSarah = new Dokter("Dr. Sarah");

        p1 = new Pasien("Rini", "RM-001");
        p2 = new Pasien("Tono", "RM-002");
        p3 = new Pasien("Lina", "RM-003");
    }

    @Test
    public void testInisialisasiObjek() {
        assertEquals("Dr. Sarah", drSarah.getNama());
        assertEquals(0, drSarah.getJumlahPasien());

        assertEquals("Rini", p1.getNama());
        assertEquals("RM-001", p1.getNomorRM());
        assertNull(p1.getDokterPenanggung());
    }

    @Test
    public void testPendaftaranSukses() {
        String respon = p1.daftarKeDokter(drSarah);

        assertEquals("Pendaftaran sukses! Dr. Sarah sekarang menangani Rini.", respon);
        assertEquals(drSarah, p1.getDokterPenanggung());
        assertEquals(1, drSarah.getJumlahPasien());
    }

    @Test
    public void testPendaftaranGagal_SudahPunyaDokter() {
        p1.daftarKeDokter(drSarah);

        String respon = p1.daftarKeDokter(drSarah);

        assertEquals("Pendaftaran gagal! Rini sudah terdaftar ke dokter penanggung.", respon);
        assertEquals(1, drSarah.getJumlahPasien());
    }
}