import java.io.*;
import java.util.*;

public class Lab5 {
    private static InputReader in;
    private static PrintWriter out;
    private static final int EMPTY = -1;

    static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    static class TrickStack {
        private Node top;
        private int size;

        void push(int value) {
            // TODO: tambahkan node ke bagian atas stack.
            Node n = new Node(value);
            n.next = top;
            top = n;
            size++;
        }

        int pop() {
            // TODO: keluarkan node teratas, atau kembalikan EMPTY jika kosong.
            if (isEmpty()) return EMPTY;
            int v = top.value;
            top = top.next;
            size--;
            return v;
        }

        int peek() {
            // TODO: lihat nilai node teratas tanpa mengeluarkannya.
            if (isEmpty()) return EMPTY;
            return top.value;
        }

        boolean isEmpty() { 
            return top == null; 
        }
        int size() {
            return size;
        }
    }

    static class ReportQueue {
        private Node front;
        private Node back;
        private int size;
        private int cap;

        ReportQueue(int cap) {
            this.cap = cap;
        }

        void offer(int value) {
            // TODO: tambahkan node ke bagian belakang queue.
            if (size == cap) {
                poll();
            }
            Node n = new Node(value);
            if (back == null) {
                front = back = n;
            } else {
                back.next = n;
                back = n;
            }
            size++;
        }

        int poll() {
            // TODO: keluarkan node paling depan, atau kembalikan EMPTY jika kosong.
            if (isEmpty()) return EMPTY;
            int v = front.value;
            front = front.next;
            if (front == null) {
                back = null;  
            }
            size--;
            return v;
        }

        boolean isEmpty() {
            return front == null;
        }

        int size() {
            return size;
        }
    }

    public static void main(String[] args) {
        in = new InputReader(System.in);
        out = new PrintWriter(System.out);

        int q = in.nextInt();
        int k = in.nextInt();

        int activetrick = EMPTY;
        boolean caught = false;

        TrickStack tricks = new TrickStack();
        ReportQueue reports = new ReportQueue(k);

        for (int i = 0; i < q; i++) {
            // TODO: proses MAKE, USE, SPOT, GUESS, dan CHASE.

            String query = in.next();

            if (caught == true) {
                continue;
            }
            
            if (query.equals("MAKE")) {
                int value = in.nextInt(); // baca nilai X
                tricks.push(value);          // push ke stack
                out.println(tricks.size());  // output: ukuran stack
                
            } else if (query.equals("USE")) {
                if (tricks.isEmpty()) {
                    out.println(-1);
                } else {
                    int n = tricks.pop();
                    activetrick = n;
                    out.println(n);
                }          

            } else if (query.equals("SPOT")) {
                if (tricks.isEmpty()) {
                    out.println(tricks.peek());
                } else {
                    out.println(tricks.peek());
                    reports.offer(tricks.peek());
                }
                
            } else if (query.equals("GUESS")) {
                int value = in.nextInt(); // baca nilai X
                reports.offer(value);       // enqueue ke queue
                out.println(reports.size());  // output: ukuran queue
                
            } else if (query.equals("CHASE")) {
                if (reports.isEmpty()) {
                    out.println(EMPTY);
                } else {
                    int m = reports.poll();
                    if (activetrick == EMPTY || m == activetrick) {
                        out.println(1);
                        caught = true;
                    } else {
                        out.println(0);
                        activetrick = EMPTY;
                    }
                } 
            
            }
        }

        out.close();
    }

    static class InputReader {
        private final BufferedReader reader;
        private StringTokenizer tokenizer;

        InputReader(InputStream stream) {
            reader = new BufferedReader(new InputStreamReader(stream), 32768);
        }

        String next() {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                try {
                    tokenizer = new StringTokenizer(reader.readLine());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return tokenizer.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }
    }
}