public class EvaluasiTilang {
    String pelatNomor;
    int kecepatanKendaraan;
    int batasKecepatan;
    JenisKendaraan jenisKendaraan;

    public EvaluasiTilang(String pelat, int kec, int batas, JenisKendaraan jenis) {
        this.pelatNomor = pelat;
        this.kecepatanKendaraan = kec;
        this.batasKecepatan = batas;
        this.jenisKendaraan = jenis;
    }

    public String cekSanksi() {
        int selisih = this.kecepatanKendaraan - this.batasKecepatan;
        
        if (selisih > 0 && selisih < 21) {
            if (this.jenisKendaraan == JenisKendaraan.MOTOR) {
                return "Tilang Ringan: Denda Rp100.000";
            } else if (this.jenisKendaraan == JenisKendaraan.MOBIL_PRIBADI) {
                return "Tilang Ringan: Denda Rp250.000";
            } else if (this.jenisKendaraan == JenisKendaraan.KENDARAAN_BERAT) {
                return "Tilang Berat: Denda Rp500.000";
            }
        }

        else if (selisih > 20) {
            if (this.jenisKendaraan == JenisKendaraan.MOTOR) {
                return "Tilang Berat: Denda Rp300.000";
            } else if (this.jenisKendaraan == JenisKendaraan.MOBIL_PRIBADI) {
                return "Tilang Berat: Denda Rp750.000";
            } else if (this.jenisKendaraan == JenisKendaraan.KENDARAAN_BERAT) {
                return "Tindak Pidana: Denda Rp2.000.000 dan Kendaraan Disita";
            }
        }

        return "Aman: Tidak ada pelanggaran.";
    }
}
