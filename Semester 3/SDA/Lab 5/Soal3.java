import java.io.*;
import java.util.*;

// ============================================================
// SOAL 3: SISTEM ASISTENSI SOFITA (GABUNGAN)
// Mahasiswa yang selesai asistensi masuk tumpukan revisi.
// Jika ingin asistensi lagi, pindah dari tumpukan ke antrean.
// ============================================================

// ============================================================
// CLASS NODE
// ============================================================
class Node {
    int val;        // ID mahasiswa
    Node next;
    
    Node(int val) {
        this.val = val;
        this.next = null;
    }
}

// ============================================================
// CLASS LINKED STACK: tumpukan revisi (LIFO)
// ============================================================
class LinkedStack {
    private Node top;   // mahasiswa paling atas tumpukan
    private int size;
    
    // REVISE x: masukkan mahasiswa x ke tumpukan revisi
    void push(int v) {
        Node n = new Node(v);
        n.next = top;
        top = n;
        size++;
    }
    
    // DONE: keluarkan mahasiswa paling atas tumpukan
    int pop() {
        if (isEmpty()) return -1;
        int v = top.val;
        top = top.next;
        size--;
        return v;
    }
    
    // TOP (bagian tumpukan): lihat mahasiswa paling atas
    int peek() {
        if (isEmpty()) return -1;
        return top.val;
    }
    
    boolean isEmpty() { return top == null; }
    int size() { return size; }
}

// ============================================================
// CLASS LINKED QUEUE: antrean asistensi (FIFO)
// ============================================================
class LinkedQueue {
    private Node front, back;
    private int size;
    
    // JOIN x: mahasiswa x masuk ke belakang antrean
    void enqueue(int v) {
        Node n = new Node(v);
        if (back == null) {
            front = back = n;
        } else {
            back.next = n;
            back = n;
        }
        size++;
    }
    
    // ASSIST: mahasiswa terdepan dilayani
    int dequeue() {
        if (isEmpty()) return -1;
        int v = front.val;
        front = front.next;
        if (front == null) {
            back = null;    // KUNCI: reset back
        }
        size--;
        return v;
    }
    
    // TOP (bagian antrean): lihat mahasiswa terdepan
    int peekFront() {
        if (isEmpty()) return -1;
        return front.val;
    }
    
    // LAST: lihat mahasiswa paling belakang
    int peekBack() {
        if (isEmpty()) return -1;
        return back.val;
    }
    
    // SKIP: mahasiswa terdepan pindah ke belakang
    int skip() {
        if (isEmpty()) return -1;
        int v = front.val;
        if (front != back) {    // jika lebih dari 1 elemen
            Node n = front;
            front = front.next;
            n.next = null;
            back.next = n;
            back = n;
        }
        return v;
    }
    
    boolean isEmpty() { return front == null; }
    int size() { return size; }
}

// ============================================================
// CLASS MAIN
// ============================================================
public class Soal3 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int q = Integer.parseInt(br.readLine().trim());
        
        LinkedStack tumpukan = new LinkedStack();   // tumpukan revisi
        LinkedQueue antrian = new LinkedQueue();    // antrean asistensi
        int dilayani = 0;                           // counter mahasiswa dilayani
        StringBuilder sb = new StringBuilder();
        
        while (q-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String cmd = st.nextToken();
            
            // ==================== JOIN x ====================
            // Mahasiswa x masuk ke belakang antrean asistensi
            // Output: jumlah mahasiswa di antrean
            if (cmd.equals("JOIN")) {
                int x = Integer.parseInt(st.nextToken());
                antrian.enqueue(x);
                sb.append(antrian.size());
            
            // ==================== ASSIST ====================
            // Sofita melayani mahasiswa terdepan antrean
            // Output: ID yang dilayani / -1 jika kosong
            } else if (cmd.equals("ASSIST")) {
                if (antrian.isEmpty()) {
                    sb.append(-1);
                } else {
                    sb.append(antrian.dequeue());
                    dilayani++;     // tambah counter
                }
            
            // ==================== REVISE x ====================
            // Mahasiswa x masuk ke tumpukan revisi
            // Output: jumlah mahasiswa di tumpukan
            } else if (cmd.equals("REVISE")) {
                int x = Integer.parseInt(st.nextToken());
                tumpukan.push(x);
                sb.append(tumpukan.size());
            
            // ==================== DONE ====================
            // Mahasiswa paling atas tumpukan selesai revisi
            // Output: ID yang di-pop / -1 jika kosong
            } else if (cmd.equals("DONE")) {
                sb.append(tumpukan.isEmpty() ? -1 : tumpukan.pop());
            
            // ==================== SKIP ====================
            // Mahasiswa terdepan antrean pindah ke belakang
            // Output: ID yang dipindah / -1 jika kosong
            } else if (cmd.equals("SKIP")) {
                sb.append(antrian.isEmpty() ? -1 : antrian.skip());
            
            // ==================== RETURN ====================
            // Mahasiswa paling atas tumpukan kembali ke antrean
            // Output: ID yang dipindah / -1 jika kosong
            } else if (cmd.equals("RETURN")) {
                if (tumpukan.isEmpty()) {
                    sb.append(-1);
                } else {
                    int val = tumpukan.pop();   // pop dari tumpukan
                    antrian.enqueue(val);       // enqueue ke antrean
                    sb.append(val);
                }
            
            // ==================== DEFER ====================
            // Mahasiswa terdepan antrean harus revisi dulu
            // Output: ID yang dipindah / -1 jika kosong
            } else if (cmd.equals("DEFER")) {
                if (antrian.isEmpty()) {
                    sb.append(-1);
                } else {
                    int val = antrian.dequeue();    // dequeue dari antrean
                    tumpukan.push(val);             // push ke tumpukan
                    sb.append(val);
                }
            
            // ==================== TOP ====================
            // Lihat ID paling atas tumpukan & paling depan antrean
            // Output: dua ID dipisah spasi / -1 jika kosong
            } else if (cmd.equals("TOP")) {
                sb.append(tumpukan.isEmpty() ? -1 : tumpukan.peek())
                  .append(' ')
                  .append(antrian.isEmpty() ? -1 : antrian.peekFront());
            
            // ==================== LAST ====================
            // Lihat ID paling belakang antrean
            // Output: ID paling belakang / -1 jika kosong
            } else if (cmd.equals("LAST")) {
                sb.append(antrian.isEmpty() ? -1 : antrian.peekBack());
            
            // ==================== STATUS ====================
            // Output: dilayani, jumlah antrean, jumlah tumpukan
            } else if (cmd.equals("STATUS")) {
                sb.append(dilayani).append(' ')
                  .append(antrian.size()).append(' ')
                  .append(tumpukan.size());
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }
}