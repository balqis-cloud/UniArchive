import java.io.*;
import java.util.StringTokenizer;

public class SoalKakRafa {
    private static InputReader in;
    private static PrintWriter out;

    // ================= NODE =================
    static class Node {
        long data;      // nilai/data yang disimpan (gunakan long karena X bisa 10^9)
        Node next;      // pointer ke node berikutnya
        
        Node(long data) {
            this.data = data;   // set nilai node
            this.next = null;   // node baru belum menunjuk ke apa pun
        }
    }

    // ================= STACK =================
    // Stack: LIFO (Last In, First Out)
    // Menggunakan satu pointer: top (elemen paling atas)
    static class Stack {
        Node top;       // pointer ke elemen teratas
        int size;       // jumlah elemen dalam stack
        
        Stack() {
            top = null;     // stack kosong
            size = 0;       // ukuran awal nol
        }
        
        // PUSH X: masukkan X ke atas stack
        void push(long value) {
            Node newNode = new Node(value); // 1. buat node baru
            newNode.next = top;             // 2. node baru menunjuk ke top lama
            top = newNode;                  // 3. update top ke node baru
            size++;                         // 4. tambah ukuran
        }
        
        // POP: keluarkan elemen teratas
        long pop() {
            if (isEmpty()) return -1;       // cek kosong, return -1
            long value = top.data;          // 1. simpan nilai teratas
            top = top.next;                 // 2. pindahkan top ke bawahnya
            size--;                         // 3. kurangi ukuran
            return value;                   // 4. kembalikan nilai
        }
        
        // PEEK: lihat elemen teratas tanpa mengeluarkan
        long peek() {
            if (isEmpty()) return -1;       // cek kosong, return -1
            return top.data;                // hanya lihat, tidak mengubah
        }
        
        boolean isEmpty() {
            return top == null;             // kosong jika top null
        }
        
        int size() {
            return size;                    // kembalikan jumlah elemen
        }
    }

    // ================= QUEUE =================
    // Queue: FIFO (First In, First Out)
    // Menggunakan dua pointer: front (depan) dan rear (belakang)
    static class Queue {
        Node front;     // pointer ke elemen paling depan
        Node rear;      // pointer ke elemen paling belakang
        int size;       // jumlah elemen dalam queue
        
        Queue() {
            front = null;   // queue kosong
            rear = null;    // queue kosong
            size = 0;       // ukuran awal nol
        }
        
        // ENQUEUE X: masukkan X ke belakang queue
        void enqueue(long value) {
            Node newNode = new Node(value); // 1. buat node baru
            if (isEmpty()) {
                // Kasus khusus: queue kosong
                front = rear = newNode;     // front dan rear menunjuk node baru
            } else {
                // Kasus umum: queue tidak kosong
                rear.next = newNode;        // 2. sambungkan di belakang
                rear = newNode;             // 3. update rear
            }
            size++;                         // 4. tambah ukuran
        }
        
        // DEQUEUE: keluarkan elemen paling depan
        long dequeue() {
            if (isEmpty()) return -1;       // cek kosong, return -1
            long value = front.data;        // 1. simpan nilai terdepan
            front = front.next;             // 2. pindahkan front ke belakangnya
            if (front == null) {
                rear = null;                // 3. KUNCI: reset rear jika kosong
            }
            size--;                         // 4. kurangi ukuran
            return value;                   // 5. kembalikan nilai
        }
        
        boolean isEmpty() {
            return front == null;           // kosong jika front null
        }
        
        int size() {
            return size;                    // kembalikan jumlah elemen
        }
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        in = new InputReader(System.in);
        out = new PrintWriter(System.out);
        
        int Q = in.nextInteger();           // baca jumlah query
        
        Stack stack = new Stack();          // inisialisasi stack kosong
        Queue queue = new Queue();          // inisialisasi queue kosong
        
        for (int i = 0; i < Q; i++) {
            String query = in.next();       // baca command
            
            if (query.equals("PUSH")) {
                long value = in.nextLong(); // baca nilai X
                stack.push(value);          // push ke stack
                out.println(stack.size());  // output: ukuran stack
                
            } else if (query.equals("POP")) {
                out.println(stack.pop());   // output: nilai pop / -1
                
            } else if (query.equals("PEEK")) {
                out.println(stack.peek());  // output: nilai peek / -1
                
            } else if (query.equals("ENQUEUE")) {
                long value = in.nextLong(); // baca nilai X
                queue.enqueue(value);       // enqueue ke queue
                out.println(queue.size());  // output: ukuran queue
                
            } else if (query.equals("DEQUEUE")) {
                out.println(queue.dequeue()); // output: nilai dequeue / -1
            }
        }
        
        out.close();                        // tutup output
    }

    // ================= INPUT READER =================
    static class InputReader {
        public BufferedReader reader;
        public StringTokenizer tokenizer;
        
        public InputReader(InputStream stream) {
            reader = new BufferedReader(
                new InputStreamReader(stream), 32768
            );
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