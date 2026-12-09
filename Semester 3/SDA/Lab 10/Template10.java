import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Template10 {
    private static InputReader in;
    private static PrintWriter out;

    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static void visit(int u, boolean[] inMST, List<List<Edge>> adj, PriorityQueue<Edge> pq) {
        inMST[u] = true;
        for (Edge e : adj.get(u)) {
            if (!inMST[e.to]) {
                pq.add(e);
            }
        }
    }

    static void primPQ(int V, List<List<Edge>> adj) {
        boolean[] inMST = new boolean[V + 1];
        // Aturan 2 & 3: Prioritaskan weight terkecil, lalu nomor tujuan (to) terkecil
        PriorityQueue<Edge> pq = new PriorityQueue<>(
            Comparator.comparingInt((Edge e) -> e.weight)
                      .thenComparingInt(e -> e.to)
        );

        int jumlahKomponen = 0;
        long totalJalur = 0;
        List<Integer> urutanKoneksi = new ArrayList<>();

        // Aturan 1 & 4: Mulai dari kantor bernomor kecil yang belum terhubung
        for (int start = 1; start <= V; start++) {
            if (!inMST[start]) {
                jumlahKomponen++;
                urutanKoneksi.add(start);
                visit(start, inMST, adj, pq);

                while (!pq.isEmpty()) {
                    Edge curr = pq.poll();
                    if (inMST[curr.to]) {
                        continue;
                    }
                    totalJalur += curr.weight;
                    urutanKoneksi.add(curr.to);
                    visit(curr.to, inMST, adj, pq);
                }
            }
        }

        int terisolasi = 0;
        for (int i = 1; i <= V; i++) {
            if (adj.get(i).isEmpty()) {
                terisolasi++;
            }
        }

        out.println(jumlahKomponen);
        out.println(totalJalur);
        out.println(terisolasi);
        for (int i = 0; i < urutanKoneksi.size(); i++) {
            out.print(urutanKoneksi.get(i) + (i == urutanKoneksi.size() - 1 ? "" : " "));
        }
        out.println();
    }

    public static void main(String[] args) {
        in = new InputReader(System.in);
        out = new PrintWriter(System.out);

        int v = in.nextInteger(); // banyaknya kantor
        int e = in.nextInteger(); // banyaknya jalur

        // TODO: siapkan struktur data graf
        List<List<Edge>> adj = new ArrayList<>(); // list of edge
        for (int i = 0; i <= v; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < e; i++) {
            int x = in.nextInteger();
            int y = in.nextInteger();
            int w = in.nextInteger();

            // TODO: simpan jalur dua arah x <-> y dengan biaya w.
            adj.get(x).add(new Edge(y, w));
            adj.get(y).add(new Edge(x, w));
        }

        // TODO: bangun jaringan dengan Algoritma Prim
        // 1. pada awalnya belum ada kantor terhubung. Kantor bernomor kecil yang belum terhubung dijadikan hub baru dan langsung terhubung ke jaringan
        // 2. pilih satu jalur dengan biaya terkecil yang menghubungkan sebuah kantor yang sudah terhubung dengan sebuah kantor yang belum terhubung. Kantor yang belum terhubung tersebut kini terhubung ke jaringan
        // 3. jika terdapat beberapa pilihan jalur dengan biaya sama, pilih jalur yang menyuju kantor baru dengan nomor terkecil
        // 4. ulangi aturan 2 dan 3 selama masih ada jalur yang bisa dipilih. Jika tidak ada lagi jalur yang dapat dipilih namun masih ada kantor yang belum terhubung, kembali ke aturan 1
        primPQ(v, adj);        

        out.close();
    }

    // taken from https://codeforces.com/submissions/Petr
    static class InputReader {
        public BufferedReader reader;
        public StringTokenizer tokenizer;

        public InputReader(InputStream stream) {
            reader = new BufferedReader(new InputStreamReader(stream), 32768);
            tokenizer = null;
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
