// Import untuk BufferedReader, InputStreamReader, IOException, dll.
import java.io.*;
// Import untuk StringTokenizer, dll.
import java.util.*;

// ============================================================
// CLASS NODE
// Merepresentasikan satu elemen dalam singly linked list.
// Setiap node menyimpan nilai (val) dan pointer ke node berikutnya (next).
// ============================================================
class Node {
    int val;        // nilai/data yang disimpan (ID mahasiswa)
    Node next;      // pointer ke node berikutnya (null jika tidak ada)
    
    // Constructor: inisialisasi node dengan nilai tertentu
    Node(int val) {
        this.val = val;         // set nilai node
        this.next = null;       // node baru belum menunjuk ke apa pun
    }
}

// ============================================================
// CLASS LINKED STACK (Tumpukan Revisi)
// Implementasi Stack (LIFO) menggunakan singly linked list.
// Elemen terbaru (top) berada di paling kiri/atas.
// ============================================================
class LinkedStack {
    private Node top;       // pointer ke elemen teratas tumpukan
    private int size;       // jumlah elemen dalam tumpukan
    
    // Push: menambahkan elemen ke atas tumpukan
    void push(int v) {
        Node n = new Node(v);   // 1. buat node baru dengan nilai v
        n.next = top;           // 2. node baru menunjuk ke top lama
        top = n;                // 3. update top ke node baru
        size++;                 // 4. tambah ukuran tumpukan
    }
    
    // Pop: mengambil & menghapus elemen teratas tumpukan
    // Cek kosong di dalam fungsi untuk hindari NullPointerException
    int pop() {
        if (isEmpty()) return -1;   // jika kosong, kembalikan -1
        int v = top.val;            // 1. simpan nilai teratas
        top = top.next;             // 2. pindahkan top ke elemen berikutnya
        size--;                     // 3. kurangi ukuran
        return v;                   // 4. kembalikan nilai yang di-pop
    }
    
    // Peek: melihat elemen teratas TANPA menghapusnya
    int peek() {
        if (isEmpty()) return -1;   // jika kosong, kembalikan -1
        return top.val;             // kembalikan nilai teratas
    }
    
    // Cek apakah tumpukan kosong
    boolean isEmpty() { 
        return top == null;         // kosong jika top tidak menunjuk ke apa pun
    }
    
    // Mengembalikan jumlah elemen dalam tumpukan
    int size() { 
        return size; 
    }
}

// ============================================================
// CLASS LINKED QUEUE (Antrean Asistensi)
// Implementasi Queue (FIFO) menggunakan singly linked list.
// front = untuk dequeue (remove), back = untuk enqueue (insert).
// ============================================================
class LinkedQueue {
    private Node front, back;   // front = depan, back = belakang
    private int size;           // jumlah elemen dalam antrean
    
    // Enqueue: menambahkan elemen ke belakang antrean
    void enqueue(int v) {
        Node n = new Node(v);       // 1. buat node baru
        if (back == null) {         // kasus khusus: antrean kosong
            front = back = n;       // front dan back menunjuk node baru
        } else {                    // kasus umum: antrean tidak kosong
            back.next = n;          // 2. node belakang menunjuk ke node baru
            back = n;               // 3. update back ke node baru
        }
        size++;                     // 4. tambah ukuran
    }
    
    // Dequeue: mengambil & menghapus elemen paling depan antrean
    // Cek kosong di dalam fungsi untuk hindari NullPointerException
    int dequeue() {
        if (isEmpty()) return -1;   // jika kosong, kembalikan -1
        int v = front.val;          // 1. simpan nilai terdepan
        front = front.next;         // 2. pindahkan front ke elemen berikutnya
        if (front == null) {        // 3. jika antrean jadi kosong
            back = null;            //    KUNCI: reset back ke null
        }
        size--;                     // 4. kurangi ukuran
        return v;                   // 5. kembalikan nilai yang di-dequeue
    }
    
    // Skip: memindahkan elemen paling depan ke paling belakang
    // Tanpa membuat node baru, hanya mengubah pointer.
    int skip() {
        if (isEmpty()) return -1;   // jika kosong, kembalikan -1
        int v = front.val;          // 1. simpan nilai terdepan
        
        // Kasus khusus: hanya 1 elemen → tidak perlu dipindah
        if (front != back) {        // jika lebih dari 1 elemen
            Node n = front;         // 2. simpan referensi node depan lama
            front = front.next;     // 3. pindahkan front ke elemen berikutnya
            n.next = null;          // 4. putus hubungan node lama dari depan
            back.next = n;          // 5. sambungkan node lama ke belakang
            back = n;               // 6. update back ke node lama
        }
        return v;                   // 7. kembalikan nilai yang dipindah
    }
    
    // PeekFront: melihat elemen paling depan TANPA menghapusnya
    int peekFront() {
        if (isEmpty()) return -1;   // jika kosong, kembalikan -1
        return front.val;           // kembalikan nilai terdepan
    }
    
    // PeekBack: melihat elemen paling belakang TANPA menghapusnya
    int peekBack() {
        if (isEmpty()) return -1;   // jika kosong, kembalikan -1
        return back.val;            // kembalikan nilai terbelakang
    }
    
    // Cek apakah antrean kosong
    boolean isEmpty() { 
        return front == null;       // kosong jika front tidak menunjuk ke apa pun
    }
    
    // Mengembalikan jumlah elemen dalam antrean
    int size() { 
        return size; 
    }
}

// ============================================================
// CLASS MAIN (LatihanLab5)
// Program utama: membaca Q query dan menjalankannya secara berurutan.
// ============================================================
public class LatihanLab5 {
    public static void main(String[] args) throws IOException {
        // BufferedReader untuk membaca input dari stdin (lebih cepat dari Scanner)
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // Baca jumlah query Q dari baris pertama
        int q = Integer.parseInt(br.readLine().trim());
        
        // Inisialisasi struktur data
        LinkedStack tumpukan = new LinkedStack();   // tumpukan revisi
        LinkedQueue antrian = new LinkedQueue();    // antrean asistensi
        int dilayani = 0;                           // counter mahasiswa yang sudah dilayani
        
        // StringBuilder untuk mengumpulkan output (lebih efisien)
        StringBuilder sb = new StringBuilder();
        
        // Loop sebanyak Q kali
        while (q-- > 0) {
            // Baca satu baris query dan pecah berdasarkan spasi
            StringTokenizer st = new StringTokenizer(br.readLine());
            String cmd = st.nextToken();    // ambil command pertama
            
            // ==================== JOIN ====================
            // Mahasiswa dengan ID X masuk ke belakang antrean asistensi
            // Output: jumlah mahasiswa yang sedang mengantre
            if (cmd.equals("JOIN")) {
                int x = Integer.parseInt(st.nextToken());   // baca ID
                antrian.enqueue(x);                         // enqueue ke antrean
                sb.append(antrian.size());                  // output jumlah antrean
            
            // ==================== ASSIST ====================
            // Sofita melayani mahasiswa paling depan antrean
            // Output: ID yang dilayani, atau -1 jika kosong
            } else if (cmd.equals("ASSIST")) {
                if (antrian.isEmpty()) {
                    sb.append(-1);                          // antrean kosong
                } else {
                    sb.append(antrian.dequeue());           // dequeue & output ID
                    dilayani++;                             // tambah counter dilayani
                }
            
            // ==================== REVISE ====================
            // Mahasiswa dengan ID X masuk ke tumpukan revisi
            // Output: jumlah mahasiswa di tumpukan revisi
            } else if (cmd.equals("REVISE")) {
                int x = Integer.parseInt(st.nextToken());   // baca ID
                tumpukan.push(x);                           // push ke tumpukan
                sb.append(tumpukan.size());                 // output jumlah tumpukan
            
            // ==================== DONE ====================
            // Mahasiswa paling atas tumpukan revisi menyelesaikan revisi
            // Output: ID yang di-pop, atau -1 jika kosong
            } else if (cmd.equals("DONE")) {
                sb.append(tumpukan.isEmpty() ? -1 : tumpukan.pop());
            
            // ==================== SKIP ====================
            // Mahasiswa paling depan antrean pindah ke paling belakang
            // Output: ID yang dipindah, atau -1 jika kosong
            } else if (cmd.equals("SKIP")) {
                sb.append(antrian.isEmpty() ? -1 : antrian.skip());
            
            // ==================== RETURN ====================
            // Mahasiswa paling atas tumpukan revisi kembali ke antrean asistensi
            // Output: ID yang dipindah, atau -1 jika kosong
            } else if (cmd.equals("RETURN")) {
                if (tumpukan.isEmpty()) {
                    sb.append(-1);                          // tumpukan kosong
                } else {
                    int val = tumpukan.pop();               // pop dari tumpukan
                    antrian.enqueue(val);                   // enqueue ke antrean
                    sb.append(val);                         // output ID
                }
            
            // ==================== DEFER ====================
            // Mahasiswa paling depan antrean harus revisi dulu
            // Output: ID yang dipindah, atau -1 jika kosong
            } else if (cmd.equals("DEFER")) {
                if (antrian.isEmpty()) {
                    sb.append(-1);                          // antrean kosong
                } else {
                    int val = antrian.dequeue();            // dequeue dari antrean
                    tumpukan.push(val);                     // push ke tumpukan
                    sb.append(val);                         // output ID
                }
            
            // ==================== TOP ====================
            // Lihat ID paling atas tumpukan & paling depan antrean
            // Output: dua ID dipisah spasi, atau -1 jika kosong
            } else if (cmd.equals("TOP")) {
                sb.append(tumpukan.isEmpty() ? -1 : tumpukan.peek())
                  .append(' ')
                  .append(antrian.isEmpty() ? -1 : antrian.peekFront());
            
            // ==================== LAST ====================
            // Lihat ID paling belakang antrean
            // Output: ID paling belakang, atau -1 jika kosong
            } else if (cmd.equals("LAST")) {
                sb.append(antrian.isEmpty() ? -1 : antrian.peekBack());
            
            // ==================== STATUS ====================
            // Lihat statistik: dilayani, jumlah antrean, jumlah tumpukan
            } else if (cmd.equals("STATUS")) {
                sb.append(dilayani).append(' ')              // jumlah dilayani
                  .append(antrian.size()).append(' ')        // jumlah antrean
                  .append(tumpukan.size());                  // jumlah tumpukan
            }
            
            // Tambahkan newline setelah setiap query
            sb.append('\n');
        }
        
        // Cetak semua output sekaligus
        System.out.print(sb);
    }
}