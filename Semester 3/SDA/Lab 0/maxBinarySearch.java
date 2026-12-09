import java.io.*;
import java.util.*;

public class maxBinarySearch {

    private static InputReader in;
    private static PrintWriter out;

    // ================= INTERNSHIP =================
    // Class buat nyimpen 1 lowongan internship.
    // x = minimum skill yang dibutuhin, y = allowance bulanan yang ditawarin.
    static class Internship {
        long x;
        long y;

        Internship(long x, long y) {
            this.x = x;
            this.y = y;
        }
    }

    // ================= BINARY SEARCH =================
    // Fungsi ini nyari index TERAKHIR (paling kanan) dari array yang udah di-sort
    // by x, di mana arr[index].x <= minim.
    //
    // Kenapa harus yang paling kanan? Soalnya array-nya udah keurut ascending,
    // jadi makin ke kanan index-nya, makin banyak lowongan yang "eligible" ke-cover.
    // Nanti index ini bakal dipake buat akses prefix_max, jadi harus yang paling
    // jauh biar prefix_max-nya nyakup semua kandidat yang valid.
    //
    // Kalo gak ada satupun yang eligible (semua x > minim), return -1.
    static int binarySearch(Internship[] arr, long minim) {
        int low = 0, high = arr.length - 1;
        int result = -1; // -1 = belum ketemu kandidat yang valid

        while (low <= high) {
            int mid = low + (high - low) / 2; // biar gak overflow, jangan (low+high)/2

            if (arr[mid].x <= minim) {
                // mid ini valid (eligible), tapi mungkin masih ada yang lebih
                // kanan lagi yang juga valid. Makanya disimpen dulu ke result,
                // terus lanjut geser low ke kanan buat nyari yang lebih jauh.
                result = mid;
                low = mid + 1;
            } else {
                // mid gak valid, berarti mid dan semua di kanannya juga gak
                // mungkin valid (karena array udah sorted). Geser high ke kiri.
                high = mid - 1;
            }
        }

        return result;
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        InputStream inputStream = System.in;
        in = new InputReader(inputStream);

        OutputStream outputStream = System.out;
        out = new PrintWriter(outputStream);

        int N = in.nextInteger(); // jumlah lowongan internship
        int Q = in.nextInteger(); // jumlah query (skill score yang mau dicek)

        Internship[] intern = new Internship[N];
        for (int i = 0; i < N; i++) {
            long x = in.nextLong();
            long y = in.nextLong();
            intern[i] = new Internship(x, y);
        }

        long[] S = new long[Q];
        for (int j = 0; j < Q; j++) {
            S[j] = in.nextLong();
        }

        // Sort dulu semua internship berdasarkan x (minimum skill), ascending.
        // Ini WAJIB sebelum binary search, soalnya binary search cuma jalan bener
        // di array yang udah keurut.
        Arrays.sort(intern, (a, b) -> Long.compare(a.x, b.x));

        // Bikin prefix max array dari y (allowance), berdasarkan urutan intern
        // yang udah ke-sort tadi.
        //
        // prefix_max[k] itu artinya: allowance MAKSIMUM di antara intern[0]
        // sampe intern[k]. Jadi kalo kita tau "batas index eligible" dari binary
        // search, kita tinggal langsung ambil prefix_max di index itu, GAK perlu
        // scan ulang buat cari max-nya. Ini yang bikin query jadi O(log N) doang,
        // bukan O(N) tiap query.
        long[] prefix_max = new long[intern.length];
        prefix_max[0] = intern[0].y; // basis: index 0 max-nya ya dirinya sendiri
        for (int k = 1; k < intern.length; k++) {
            prefix_max[k] = Math.max(prefix_max[k - 1], intern[k].y);
        }

        // Proses tiap query.
        // Query di sini GAK PERLU diurutkan kayak di versi PriorityQueue,
        // soalnya prefix_max udah lengkap dari awal, jadi tiap query bisa
        // "loncat" langsung ke index manapun pake binary search, independen
        // dari query lainnya.
        StringBuilder sb = new StringBuilder();
        for (int l = 0; l < Q; l++) {
            // Cari index terakhir yang x-nya <= S[l]
            int idx = binarySearch(intern, S[l]);

            // Kalo idx == -1, artinya gak ada lowongan yang bisa dilamar
            // dengan skill segini, jadi jawabannya -1.
            // Kalo ada, tinggal ambil dari prefix_max, gak perlu ngitung ulang.
            long ans = (idx == -1) ? -1 : prefix_max[idx];

            sb.append(ans);
            if (l != Q - 1) sb.append(' '); // spasi antar jawaban, kecuali yang terakhir
        }
        out.println(sb);

        out.close();
    }

    // ================= FAST IO ================= 
    static class InputReader {

        public BufferedReader reader;
        public StringTokenizer tokenizer;

        public InputReader(InputStream stream) {
            reader = new BufferedReader(new InputStreamReader(stream), 32768);
        }

        public String next() {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                try {
                    tokenizer = new StringTokenizer(reader.readLine());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return tokenizer.nextToken();
        }

        public int nextInteger() {
            return Integer.parseInt(next());
        }

        public long nextLong() {
            return Long.parseLong(next());
        }
    }
}