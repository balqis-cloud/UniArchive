public class EvaluasiPelamar {
    private String nama;
    private double nilaiTes;
    private int usia;
    private int pengalamanKerja;
    private JalurLulusan jalurLulusan;

    public EvaluasiPelamar(String nama, double nilaiTes, int usia, int pengalaman, JalurLulusan jalur) {
        this.nama = nama;
        this.nilaiTes = nilaiTes;
        this.usia = usia;
        this.pengalamanKerja = pengalaman;
        this.jalurLulusan = jalur;
    }

    public String cekStatusLamaran() {
        if (this.usia < 20 || this.usia >35) {
            return "Lamaran ditolak: Usia tidak memenuhi syarat.";
        }

        if (this.jalurLulusan == JalurLulusan.BOOTCAMP && this.nilaiTes >= 70 && this.pengalamanKerja > 2 ) {
            return "Selamat! Lolos sebagai Junior Developer.";
        }

        if (this.nilaiTes >= 90) {
            if (this.pengalamanKerja > 0) {
                return "Selamat! Lolos sebagai Senior Developer.";
            } else {
                return "Lolos sebagai Management Trainee.";
            }
        } else if (this.nilaiTes < 90 && this.nilaiTes >= 80) {
            if (this.pengalamanKerja > 0) {
                return "Lolos sebagai Mid-Level Developer.";
            } else {
                return "Lamaran ditolak: Syarat pengalaman tidak terpenuhi untuk nilai di bawah 90.";
            }
        }

        return "Lamaran ditolak: Tidak memenuhi standar nilai atau kualifikasi fast-track.";
    }
}