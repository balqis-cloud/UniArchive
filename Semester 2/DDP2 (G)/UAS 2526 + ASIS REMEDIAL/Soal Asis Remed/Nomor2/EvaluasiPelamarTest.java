import static org.junit.Assert.*;
import org.junit.Test;

public class EvaluasiPelamarTest {

    @Test
    public void testUsiaTidakValid() {
        EvaluasiPelamar p = new EvaluasiPelamar("Andi", 95.0, 19, 1, JalurLulusan.SARJANA);
        assertEquals("Lamaran ditolak: Usia tidak memenuhi syarat.", p.cekStatusLamaran());
    }

    @Test
    public void testJalurFastTrackBerhasil() {
        // Bootcamp, nilai 75 (di bawah 80 tapi >= 70), pengalaman 3 (> 2)
        EvaluasiPelamar p = new EvaluasiPelamar("Budi", 75.0, 25, 3, JalurLulusan.BOOTCAMP);
        assertEquals("Selamat! Lolos sebagai Junior Developer.", p.cekStatusLamaran());
    }

    @Test
    public void testJalurFastTrackGagal_PengalamanKurang() {
        EvaluasiPelamar p = new EvaluasiPelamar("Citra", 75.0, 24, 2, JalurLulusan.BOOTCAMP);
        assertEquals("Lamaran ditolak: Tidak memenuhi standar nilai atau kualifikasi fast-track.", p.cekStatusLamaran());
    }

    @Test
    public void testSeniorDeveloper() {
        // Nilai >= 90, ada pengalaman
        EvaluasiPelamar p = new EvaluasiPelamar("Dina", 92.0, 28, 2, JalurLulusan.S2);
        assertEquals("Selamat! Lolos sebagai Senior Developer.", p.cekStatusLamaran());
    }

    @Test
    public void testManagementTrainee() {
        // Nilai >= 90, TIDAK ada pengalaman (0)
        EvaluasiPelamar p = new EvaluasiPelamar("Eko", 91.0, 22, 0, JalurLulusan.SARJANA);
        assertEquals("Lolos sebagai Management Trainee.", p.cekStatusLamaran());
    }

    @Test
    public void testMidLevelDeveloper() {
        // Nilai 80 - 89.9, ada pengalaman
        EvaluasiPelamar p = new EvaluasiPelamar("Fani", 85.0, 26, 1, JalurLulusan.SARJANA);
        assertEquals("Lolos sebagai Mid-Level Developer.", p.cekStatusLamaran());
    }

    @Test
    public void testDitolakSyaratPengalaman() {
        // Nilai 80 - 89.9, TIDAK ada pengalaman
        EvaluasiPelamar p = new EvaluasiPelamar("Gilang", 88.0, 23, 0, JalurLulusan.BOOTCAMP);
        assertEquals("Lamaran ditolak: Syarat pengalaman tidak terpenuhi untuk nilai di bawah 90.", p.cekStatusLamaran());
    }
}