import java.io.*;
import java.util.*;

public class priorityQueue {

    private static InputReader in;
    private static PrintWriter out;

    // ================= INTERNSHIP =================
    // Satu lowongan internship punya minimum skill (x) dan monthly allowance (y).
    // Kita simpen dalam PriorityQueue supaya lowongan dengan x paling kecil
    // selalu ada di paling depan (mirip contoh PriorityQueue<Course> di modul).
    static class Internship {
        long x; // minimum skill
        long y; // monthly allowance

        Internship(long x, long y) {
            this.x = x;
            this.y = y;
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        InputStream inputStream = System.in;
        in = new InputReader(inputStream);

        OutputStream outputStream = System.out;
        out = new PrintWriter(outputStream);

        int N = in.nextInteger(); // jumlah lowongan internship
        int Q = in.nextInteger(); // jumlah query (skill score yang mau dicek)

        // PriorityQueue internship, urut berdasarkan x (minimum skill) paling kecil.
        // Jadi tiap kali kita poll(), yang keluar itu lowongan dengan syarat
        // skill paling rendah yang belum "dibuka".
        PriorityQueue<Internship> pq = new PriorityQueue<>(
                (a, b) -> Long.compare(a.x, b.x)
        );

        for (int i = 0; i < N; i++) {
            long x = in.nextLong();
            long y = in.nextLong();
            pq.add(new Internship(x, y));
        }

        long[] S = new long[Q];
        for (int i = 0; i < Q; i++) {
            S[i] = in.nextLong();
        }

        // Nah ini bagian pentingnya: kita mau proses skill score dari yang
        // PALING KECIL dahulu, biar tiap lowongan cukup "dibuka" (di-poll dari
        // PriorityQueue) sekali doang seumur hidup program.
        //
        // Tapi jawaban tetep harus di-print sesuai urutan S ASLINYA (urutan
        // input), jadi kita gak boleh langsung sort array S. Solusinya: kita
        // bikin array index (order[]), terus yang kita sort itu index-nya,
        // bukan nilai S-nya. Jadi order[] nyimpen "urutan pemrosesan", tapi
        // kita tetep tau index asli di array S buat nyimpen jawabannya nanti.
        Integer[] order = new Integer[Q];
        for (int i = 0; i < Q; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Long.compare(S[a], S[b]));

        long[] answer = new long[Q];
        long maxAllowance = -1; // -1 berarti belum ada internship yang bisa dilamar

        // Loop ini jalan sesuai urutan order[] (yaitu dari s terkecil ke terbesar),
        // BUKAN dari index 0 ke Q-1.
        for (int idx : order) {
            long s = S[idx];

            // Buka (poll) semua internship yang syaratnya udah kepenuhi sama s.
            // Karena s diproses menaik, begitu suatu lowongan udah kepoll di sini,
            // dia GAK BAKAL perlu dipoll lagi buat query berikutnya (soalnya query
            // berikutnya s-nya pasti >= s sekarang, jadi pasti eligible juga).
            // Makanya total poll() di keseluruhan program itu maksimal N kali,
            // bukan N kali PER query.
            while (!pq.isEmpty() && pq.peek().x <= s) {
                Internship top = pq.poll();
                if (top.y > maxAllowance) {
                    maxAllowance = top.y;
                }
            }

            // maxAllowance ini nilai yang keeping ke-update terus tiap kali ada
            // lowongan baru yang kebuka. Jadi begitu sampe di titik ini,
            // maxAllowance udah otomatis jadi jawaban buat s sekarang.
            answer[idx] = maxAllowance;
        }

        // Baru di sini kita print jawabannya SESUAI URUTAN ASLI (0 sampe Q-1),
        // makanya tadi kita simpen ke answer[idx], bukan langsung di-print
        // pas lagi di dalem loop order.
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Q; i++) {
            sb.append(answer[i]);
            if (i != Q - 1) sb.append(' ');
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