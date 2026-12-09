import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.*;

class Beli {
    long id, price, amount;

    public Beli(long id, long price, long amount) {
        this.id = id;
        this.price = price;
        this.amount = amount;
    }
}

class BeliHeap {
    private List<Beli> heap;
    private boolean isMax; // true = BUY (max-heap), false = SELL (min-heap)

    public BeliHeap(boolean isMax) {
        this.heap = new ArrayList<>();
        this.isMax = isMax;
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    public Beli peek() {
        if (heap.isEmpty()) return null;
        return heap.get(0);
    }

    public void add(Beli order) {
        heap.add(order);
        percolateUp(heap.size() - 1);
    }

    public Beli poll() {
        if (heap.isEmpty()) return null;
        Beli best = heap.get(0);
        Beli last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            percolateDown(0);
        }
        return best;
    }

    // true jika 'a' harus berada di atas 'b' (prioritas lebih tinggi)
    private boolean hasHigherPriority(Beli a, Beli b) {
        if (isMax) {
            if (a.price != b.price) return a.price > b.price;
            return a.id < b.id; // harga sama -> ID terkecil menang
        } else {
            if (a.price != b.price) return a.price < b.price;
            return a.id < b.id;
        }
    }

    private void percolateUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (hasHigherPriority(heap.get(i), heap.get(parent))) {
                swap(i, parent);
                i = parent;
            } else {
                break;
            }
        }
    }

    private void percolateDown(int i) {
        int n = heap.size();
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int best = i;

            if (left < n && hasHigherPriority(heap.get(left), heap.get(best))) {
                best = left;
            }
            if (right < n && hasHigherPriority(heap.get(right), heap.get(best))) {
                best = right;
            }

            if (best != i) {
                swap(i, best);
                i = best;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        Beli temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}

public class Lab8 {
    private static InputReader in;
    private static PrintWriter out;

    public static void main(String[] args) {
        in = new InputReader(System.in);
        out = new PrintWriter(System.out);

        BeliHeap beli = new BeliHeap(true);   // max-heap untuk BUY
        BeliHeap jual = new BeliHeap(false);  // min-heap untuk SELL

        long currentId = 1;

        int q = in.nextInteger();

        for (int i = 0; i < q; i++) {
            String command = in.next();

            if (command.equals("BUY")) {
                long h = in.nextLong();
                long j = in.nextLong();
                long myId = currentId++;    // <-- alokasi ID di awal, selalu

                long total = 0;
                long matched = 0;

                while (j > 0 && !jual.isEmpty() && jual.peek().price <= h) {
                    Beli best = jual.peek();
                    long take = Math.min(j, best.amount);
                    total += take * best.price;
                    j -= take;
                    best.amount -= take;
                    matched += take;
                    if (best.amount == 0) jual.poll();
                }

                if (j > 0) {
                    beli.add(new Beli(myId, h, j));   // <-- pakai myId
                }

                out.println(total + " " + matched);
                
            } else if (command.equals("SELL")) {
                long h = in.nextLong();
                long j = in.nextLong();
                long myId = currentId++;    // <-- alokasi ID di awal, selalu

                long total = 0;
                long matched = 0;

                while (j > 0 && !beli.isEmpty() && beli.peek().price >= h) {
                    Beli best = beli.peek();
                    long take = Math.min(j, best.amount);
                    total += take * best.price;
                    j -= take;
                    best.amount -= take;
                    matched += take;
                    if (best.amount == 0) beli.poll();
                }

                if (j > 0) {
                    jual.add(new Beli(myId, h, j));
                }

                out.println(total + " " + matched);

            } else if (command.equals("BEST")) {
                Beli hargaB = beli.peek();
                Beli hargaJ = jual.peek();

                // -1 jika heap kosong (sesuaikan dengan format soal)
                out.println(
                    (hargaB == null ? -1 : hargaB.price) + " " +
                    (hargaJ == null ? -1 : hargaJ.price)
                );

            } else if (command.equals("TAKE")) {
                String side = in.next();

                if (side.equals("B")) {
                    if (beli.isEmpty()) {
                        out.println(-1);
                    } else {
                        Beli x = beli.poll();
                        out.println(x.id + " " + x.price + " " + x.amount);
                    }
                } else if (side.equals("S")) {
                    if (jual.isEmpty()) {
                        out.println(-1);
                    } else {
                        Beli x = jual.poll();
                        out.println(x.id + " " + x.price + " " + x.amount);
                    }
                }

            } else if (command.equals("IDBELI")) {
                Beli giliran = beli.peek();
                if (giliran == 0) {
                    out.println(-1);
                } else {
                    out.println(giliran.id);
                }
            }
        }

        out.close();
    }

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