// Import untuk BufferedReader, InputStreamReader, IOException, dll.
import java.io.*;
// Import untuk Scanner, dll.
import java.util.*;

// ============================================================
// CLASS NODE: merepresentasikan satu elemen dalam linked list
// ============================================================
class Node {
    int val;        // nilai/data yang disimpan (ID mahasiswa)
    Node next;      // pointer ke node berikutnya (null jika tidak ada)
    
    // Constructor: inisialisasi node dengan nilai tertentu
    Node(int val) {
        this.val = val;     // set nilai node
        this.next = null;   // node baru belum menunjuk ke apa pun
    }
}

// ============================================================
// CLASS STACK: implementasi tumpukan revisi (LIFO)
// Menggunakan singly linked list, top = elemen paling atas
// ============================================================
class Stack {
    Node top;       // pointer ke elemen teratas tumpukan
    int size;       // jumlah elemen dalam tumpukan
    
    // Constructor: inisialisasi tumpukan kosong
    Stack() { 
        top = null;     // belum ada elemen
        size = 0;       // ukuran awal nol
    }
    
    // Cek apakah tumpukan kosong
    boolean isEmpty() { 
        return top == null;     // kosong jika top tidak menunjuk ke apa pun
    }
    
    // Push: menambahkan elemen ke atas tumpukan
    void push(int val) {
        Node newNode = new Node(val);   // 1. buat node baru
        newNode.next = top;             // 2. node baru menunjuk ke top lama
        top = newNode;                  // 3. update top ke node baru
        size++;                         // 4. tambah ukuran
    }
    
    // Pop: mengambil & menghapus elemen teratas tumpukan
    int pop() {
        if (isEmpty()) return -1;       // cek kosong di dalam fungsi (hindari NPE)
        int val = top.val;              // 1. simpan nilai teratas
        top = top.next;                 // 2. pindahkan top ke elemen berikutnya
        size--;                         // 3. kurangi ukuran
        return val;                     // 4. kembalikan nilai yang di-pop
    }
    
    // Peek: melihat elemen teratas TANPA menghapusnya
    int peek() {
        if (isEmpty()) return -1;       // jika kosong, kembalikan -1
        return top.val;                 // kembalikan nilai teratas
    }
}

// ============================================================
// CLASS QUEUE: implementasi antrean asistensi (FIFO)
// Menggunakan singly linked list, front = depan, back = belakang
// ============================================================
class Queue {
    Node front, back;   // front = untuk dequeue, back = untuk enqueue
    int size;           // jumlah elemen dalam antrean
    
    // Constructor: inisialisasi antrean kosong
    Queue() { 
        front = null;   // belum ada elemen di depan
        back = null;    // belum ada elemen di belakang
        size = 0;       // ukuran awal nol
    }
    
    // Cek apakah antrean kosong
    boolean isEmpty() { 
        return front == null;   // kosong jika front tidak menunjuk ke apa pun
    }
    
    // Enqueue: menambahkan elemen ke belakang antrean
    void enqueue(int val) {
        Node newNode = new Node(val);   // 1. buat node baru
        if (isEmpty()) {
            // Kasus khusus: antrean kosong → front dan back menunjuk node baru
            front = back = newNode;
        } else {
            // Kasus umum: sambungkan node baru di belakang
            back.next = newNode;        // 2. node belakang menunjuk ke node baru
            back = newNode;             // 3. update back ke node baru
        }
        size++;                         // 4. tambah ukuran
    }
    
    // Dequeue: mengambil & menghapus elemen paling depan antrean
    int dequeue() {
        if (isEmpty()) return -1;       // cek kosong di dalam fungsi
        int val = front.val;            // 1. simpan nilai terdepan
        front = front.next;             // 2. pindahkan front ke elemen berikutnya
        if (front == null) {
            back = null;                // 3. WAJIB! reset back jika antrean jadi kosong
        }
        size--;                         // 4. kurangi ukuran
        return val;                     // 5. kembalikan nilai yang di-dequeue
    }
    
    // PeekFront: melihat elemen paling depan TANPA menghapusnya
    int peekFront() {
        if (isEmpty()) return -1;       // jika kosong, kembalikan -1
        return front.val;               // kembalikan nilai terdepan
    }
    
    // PeekBack: melihat elemen paling belakang TANPA menghapusnya
    int peekBack() {
        if (isEmpty()) return -1;       // jika kosong, kembalikan -1
        return back.val;                // kembalikan nilai terbelakang
    }
    
    // Skip: memindahkan elemen paling depan ke paling belakang
    int skip() {
        if (isEmpty()) return -1;       // jika kosong, kembalikan -1
        
        int val = front.val;            // 1. simpan nilai terdepan
        
        // Kasus khusus: hanya 1 elemen → tidak perlu dipindah
        if (front == back) return val;
        
        // Kasus umum: lebih dari 1 elemen
        Node oldFront = front;          // 2. simpan referensi node depan lama
        front = front.next;             // 3. pindahkan front ke elemen berikutnya
        oldFront.next = null;           // 4. putus hubungan node lama dari depan
        back.next = oldFront;           // 5. sambungkan node lama ke belakang
        back = oldFront;                // 6. update back ke node lama
        return val;                     // 7. kembalikan nilai yang dipindah
    }
}

// ============================================================
// CLASS MAIN: program utama yang membaca query dan menjalankannya
// ============================================================
public class LatKakBelva {
    public static void main(String[] args) {
        // Scanner untuk membaca input dari stdin
        Scanner sc = new Scanner(System.in);
        
        // StringBuilder untuk mengumpulkan output (lebih efisien)
        StringBuilder sb = new StringBuilder();
        
        // Baca jumlah query Q
        int Q = sc.nextInt();
        sc.nextLine();  // buang newline setelah nextInt()
        
        // Inisialisasi struktur data
        Stack tumpukan = new Stack();   // tumpukan revisi
        Queue antrian = new Queue();    // antrean asistensi
        int dilayani = 0;               // counter mahasiswa yang sudah dilayani
        
        // Loop sebanyak Q kali
        while (Q-- > 0) {
            String cmd = sc.next();     // baca command
            
            // ==================== JOIN ====================
            if (cmd.equals("JOIN")) {
                int x = sc.nextInt();           // baca ID mahasiswa
                antrian.enqueue(x);             // masukkan ke antrean
                sb.append(antrian.size).append('\n');  // output jumlah antrean
            
            // ==================== ASSIST ====================
            } else if (cmd.equals("ASSIST")) {
                int hasil = antrian.dequeue();  // ambil dari depan antrean
                if (hasil != -1) dilayani++;    // tambah counter jika berhasil
                sb.append(hasil).append('\n');  // output ID yang dilayani
            
            // ==================== REVISE ====================
            } else if (cmd.equals("REVISE")) {
                int x = sc.nextInt();           // baca ID mahasiswa
                tumpukan.push(x);               // masukkan ke tumpukan revisi
                sb.append(tumpukan.size).append('\n'); // output jumlah tumpukan
            
            // ==================== DONE ====================
            } else if (cmd.equals("DONE")) {
                sb.append(tumpukan.pop()).append('\n');  // pop dari tumpukan
            
            // ==================== SKIP ====================
            } else if (cmd.equals("SKIP")) {
                sb.append(antrian.skip()).append('\n');  // pindah depan ke belakang
            
            // ==================== RETURN ====================
            } else if (cmd.equals("RETURN")) {
                int val = tumpukan.pop();               // pop dari tumpukan
                if (val != -1) antrian.enqueue(val);    // masukkan ke antrean
                sb.append(val).append('\n');            // output ID
            
            // ==================== DEFER ====================
            } else if (cmd.equals("DEFER")) {
                int val = antrian.dequeue();            // ambil dari antrean
                if (val != -1) tumpukan.push(val);      // masukkan ke tumpukan
                sb.append(val).append('\n');            // output ID
            
            // ==================== TOP ====================
            } else if (cmd.equals("TOP")) {
                // Output top tumpukan + front antrean
                sb.append(tumpukan.peek()).append(' ')
                  .append(antrian.peekFront()).append('\n');
            
            // ==================== LAST ====================
            } else if (cmd.equals("LAST")) {
                // Output elemen paling belakang antrean
                sb.append(antrian.peekBack()).append('\n');
            
            // ==================== STATUS ====================
            } else if (cmd.equals("STATUS")) {
                // Output: dilayani, jumlah antrean, jumlah tumpukan
                sb.append(dilayani).append(' ')
                  .append(antrian.size).append(' ')
                  .append(tumpukan.size).append('\n');
            }
        }
        
        // Cetak semua output sekaligus
        System.out.print(sb);
    }
}