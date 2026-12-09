import java.io.*;
import java.util.*;

// ============================================================
// SOAL 2: VARIASI DENGAN PEEK DAN FRONT
// Sama seperti modul, tapi tambah:
// - PEEK: lihat buku teratas tanpa mengambil
// - FRONT: lihat peminjam terdepan tanpa melayani
// ============================================================

// ============================================================
// CLASS NODE
// ============================================================
class Node {
    int val;
    Node next;
    
    Node(int val) {
        this.val = val;
        this.next = null;
    }
}

// ============================================================
// CLASS LINKED STACK (dengan tambahan PEEK)
// ============================================================
class LinkedStack {
    private Node top;
    private int size;
    
    // PUSH x: letakkan buku x di atas tumpukan
    void push(int v) {
        Node n = new Node(v);
        n.next = top;
        top = n;
        size++;
    }
    
    // POP: ambil buku teratas (menghapus)
    int pop() {
        if (isEmpty()) return -1;
        int v = top.val;
        top = top.next;
        size--;
        return v;
    }
    
    // PEEK: lihat buku teratas TANPA mengambil (TAMBAHAN SOAL 2)
    int peek() {
        if (isEmpty()) return -1;   // jika kosong, kembalikan -1
        return top.val;             // hanya lihat, tidak mengubah
    }
    
    boolean isEmpty() { return top == null; }
    int size() { return size; }
}

// ============================================================
// CLASS LINKED QUEUE (dengan tambahan FRONT)
// ============================================================
class LinkedQueue {
    private Node front, back;
    private int size;
    
    // ENQ x: peminjam x masuk ke belakang antrean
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
    
    // DEQ: peminjam terdepan dilayani dan keluar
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
    
    // FRONT: lihat peminjam terdepan TANPA melayani (TAMBAHAN SOAL 2)
    int peekFront() {
        if (isEmpty()) return -1;   // jika kosong, kembalikan -1
        return front.val;           // hanya lihat, tidak mengubah
    }
    
    // BACK: lihat peminjam paling belakang
    int peekBack() {
        if (isEmpty()) return -1;
        return back.val;
    }
    
    // SKIP: peminjam terdepan pindah ke belakang
    int skip() {
        if (isEmpty()) return -1;
        int v = front.val;
        if (front != back) {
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
public class Soal2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int q = Integer.parseInt(br.readLine().trim());
        
        LinkedStack tumpukan = new LinkedStack();
        LinkedQueue antrean = new LinkedQueue();
        int dilayani = 0;
        StringBuilder sb = new StringBuilder();
        
        while (q-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String cmd = st.nextToken();
            
            // ==================== PUSH x ====================
            if (cmd.equals("PUSH")) {
                tumpukan.push(Integer.parseInt(st.nextToken()));
                sb.append(tumpukan.size());
            
            // ==================== POP ====================
            } else if (cmd.equals("POP")) {
                sb.append(tumpukan.isEmpty() ? -1 : tumpukan.pop());
            
            // ==================== PEEK (TAMBAHAN SOAL 2) ====================
            // Lihat buku teratas tanpa mengambil
            } else if (cmd.equals("PEEK")) {
                sb.append(tumpukan.isEmpty() ? -1 : tumpukan.peek());
            
            // ==================== ENQ x ====================
            } else if (cmd.equals("ENQ")) {
                antrean.enqueue(Integer.parseInt(st.nextToken()));
                sb.append(antrean.size());
            
            // ==================== DEQ ====================
            } else if (cmd.equals("DEQ")) {
                if (antrean.isEmpty()) {
                    sb.append(-1);
                } else {
                    sb.append(antrean.dequeue());
                    dilayani++;
                }
            
            // ==================== FRONT (TAMBAHAN SOAL 2) ====================
            // Lihat peminjam terdepan tanpa melayani
            } else if (cmd.equals("FRONT")) {
                sb.append(antrean.isEmpty() ? -1 : antrean.peekFront());
            
            // ==================== BACK ====================
            } else if (cmd.equals("BACK")) {
                sb.append(antrean.isEmpty() ? -1 : antrean.peekBack());
            
            // ==================== SKIP ====================
            } else if (cmd.equals("SKIP")) {
                sb.append(antrean.isEmpty() ? -1 : antrean.skip());
            
            // ==================== STAT ====================
            } else if (cmd.equals("STAT")) {
                sb.append(dilayani);
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }
}