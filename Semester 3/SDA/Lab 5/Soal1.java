import java.io.*;
import java.util.*;

// ============================================================
// SOAL 1: SISTEM PERPUSTAKAAN
// Tumpukan buku (Stack) + Antrean peminjam (Queue)
// Perintah: PUSH, POP, ENQ, DEQ, BACK, SKIP, STAT
// ============================================================

// ============================================================
// CLASS NODE: elemen dasar linked list
// ============================================================
class Node {
    int val;        // nilai/data (kode buku atau nomor peminjam)
    Node next;      // pointer ke node berikutnya
    
    // Constructor: inisialisasi node
    Node(int val) {
        this.val = val;
        this.next = null;   // node baru belum menunjuk ke apa pun
    }
}

// ============================================================
// CLASS LINKED STACK: tumpukan buku pengembalian (LIFO)
// ============================================================
class LinkedStack {
    private Node top;   // pointer ke buku teratas
    private int size;   // jumlah buku di tumpukan
    
    // PUSH x: letakkan buku berkode x di atas tumpukan
    void push(int v) {
        Node n = new Node(v);   // 1. buat node baru
        n.next = top;           // 2. node baru menunjuk ke top lama
        top = n;                // 3. update top ke node baru
        size++;                 // 4. tambah ukuran
    }
    
    // POP: ambil buku teratas
    int pop() {
        if (isEmpty()) return -1;   // cek kosong di dalam fungsi
        int v = top.val;            // 1. simpan nilai teratas
        top = top.next;             // 2. pindahkan top ke bawahnya
        size--;                     // 3. kurangi ukuran
        return v;                   // 4. kembalikan nilai
    }
    
    // Cek apakah tumpukan kosong
    boolean isEmpty() { return top == null; }
    
    // Jumlah buku di tumpukan
    int size() { return size; }
}

// ============================================================
// CLASS LINKED QUEUE: antrean peminjam (FIFO)
// ============================================================
class LinkedQueue {
    private Node front, back;   // front = depan, back = belakang
    private int size;           // jumlah peminjam di antrean
    
    // ENQ x: peminjam bernomor x masuk ke belakang antrean
    void enqueue(int v) {
        Node n = new Node(v);       // 1. buat node baru
        if (back == null) {         // kasus khusus: antrean kosong
            front = back = n;       // front dan back menunjuk node baru
        } else {                    // kasus umum
            back.next = n;          // 2. sambungkan di belakang
            back = n;               // 3. update back
        }
        size++;                     // 4. tambah ukuran
    }
    
    // DEQ: peminjam terdepan dilayani dan keluar dari antrean
    int dequeue() {
        if (isEmpty()) return -1;   // cek kosong di dalam fungsi
        int v = front.val;          // 1. simpan nilai terdepan
        front = front.next;         // 2. pindahkan front ke belakangnya
        if (front == null) {        // 3. jika antrean jadi kosong
            back = null;            //    KUNCI: reset back
        }
        size--;                     // 4. kurangi ukuran
        return v;                   // 5. kembalikan nilai
    }
    
    // SKIP: peminjam terdepan pindah ke belakang antrean
    int skip() {
        if (isEmpty()) return -1;   // cek kosong
        int v = front.val;          // 1. simpan nilai terdepan
        
        // Jika hanya 1 elemen, tidak perlu dipindah
        if (front != back) {
            Node n = front;         // 2. simpan node depan lama
            front = front.next;     // 3. pindahkan front
            n.next = null;          // 4. putus node lama
            back.next = n;          // 5. sambungkan ke belakang
            back = n;               // 6. update back
        }
        return v;                   // 7. kembalikan nilai
    }
    
    // BACK: lihat peminjam paling belakang
    int peekBack() {
        if (isEmpty()) return -1;
        return back.val;
    }
    
    boolean isEmpty() { return front == null; }
    int size() { return size; }
}

// ============================================================
// CLASS MAIN
// ============================================================
public class Soal1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int q = Integer.parseInt(br.readLine().trim());   // baca jumlah query
        
        LinkedStack tumpukan = new LinkedStack();   // tumpukan buku
        LinkedQueue antrean = new LinkedQueue();    // antrean peminjam
        int dilayani = 0;                           // counter peminjam dilayani
        StringBuilder sb = new StringBuilder();     // buffer output
        
        while (q-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String cmd = st.nextToken();
            
            // ==================== PUSH x ====================
            // Letakkan buku berkode x di atas tumpukan
            // Output: jumlah buku di tumpukan
            if (cmd.equals("PUSH")) {
                tumpukan.push(Integer.parseInt(st.nextToken()));
                sb.append(tumpukan.size());
            
            // ==================== POP ====================
            // Ambil buku teratas
            // Output: kode buku / -1 jika kosong
            } else if (cmd.equals("POP")) {
                sb.append(tumpukan.isEmpty() ? -1 : tumpukan.pop());
            
            // ==================== ENQ x ====================
            // Peminjam bernomor x masuk ke belakang antrean
            // Output: jumlah peminjam di antrean
            } else if (cmd.equals("ENQ")) {
                antrean.enqueue(Integer.parseInt(st.nextToken()));
                sb.append(antrean.size());
            
            // ==================== DEQ ====================
            // Peminjam terdepan dilayani dan keluar
            // Output: nomor peminjam / -1 jika kosong
            } else if (cmd.equals("DEQ")) {
                if (antrean.isEmpty()) {
                    sb.append(-1);
                } else {
                    sb.append(antrean.dequeue());
                    dilayani++;     // tambah counter hanya jika berhasil
                }
            
            // ==================== BACK ====================
            // Lihat peminjam paling belakang
            // Output: nomor peminjam / -1 jika kosong
            } else if (cmd.equals("BACK")) {
                sb.append(antrean.isEmpty() ? -1 : antrean.peekBack());
            
            // ==================== SKIP ====================
            // Peminjam terdepan pindah ke belakang
            // Output: nomor peminjam / -1 jika kosong
            } else if (cmd.equals("SKIP")) {
                sb.append(antrean.isEmpty() ? -1 : antrean.skip());
            
            // ==================== STAT ====================
            // Output: jumlah peminjam yang telah dilayani
            } else if (cmd.equals("STAT")) {
                sb.append(dilayani);
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }
}