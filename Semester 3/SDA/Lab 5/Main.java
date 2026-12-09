import java.io.*;
import java.util.*;

class Node {
    long val;
    Node next;
    Node(long val) {
        this.val = val;
        this.next = null;
    }
}

class LinkedStack {
    private Node top;
    private int size;
    
    void push(long v) {
        Node n = new Node(v);
        n.next = top;
        top = n;
        size++;
    }
    
    long pop() {
        if (isEmpty()) return -1;
        long v = top.val;
        top = top.next;
        size--;
        return v;
    }
    
    long peek() {
        if (isEmpty()) return -1;
        return top.val;
    }
    
    boolean isEmpty() { return top == null; }
    int size() { return size; }
}

class LinkedQueue {
    private Node front, back;
    private int size;
    
    void enqueue(long v) {
        Node n = new Node(v);
        if (isEmpty()) {
            front = back = n;
        } else {
            back.next = n;
            back = n;
        }
        size++;
    }
    
    long dequeue() {
        if (isEmpty()) return -1;
        long v = front.val;
        front = front.next;
        if (front == null) {
            back = null;
        }
        size--;
        return v;
    }
    
    long peekBack() {
        if (isEmpty()) return -1;
        return back.val;
    }
    
    long peekFront() {
        if (isEmpty()) return -1;
        return front.val;
    }
    
    long skip() {
        if (isEmpty()) return -1;
        long v = front.val;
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

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int Q = Integer.parseInt(br.readLine().trim());
        
        LinkedStack tumpukan = new LinkedStack();
        LinkedQueue antrean = new LinkedQueue();
        int dilayani = 0;
        
        StringBuilder sb = new StringBuilder();
        
        while (Q-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String cmd = st.nextToken();
            
            // GUNAKAN IF-ELSE, BUKAN SWITCH-CASE STRING
            if (cmd.equals("PUSH")) {
                tumpukan.push(Long.parseLong(st.nextToken()));
                sb.append(tumpukan.size());
            } else if (cmd.equals("POP")) {
                sb.append(tumpukan.isEmpty() ? -1 : tumpukan.pop());
            } else if (cmd.equals("PEEK")) {
                sb.append(tumpukan.isEmpty() ? -1 : tumpukan.peek());
            } else if (cmd.equals("ENQ")) {
                antrean.enqueue(Long.parseLong(st.nextToken()));
                sb.append(antrean.size());
            } else if (cmd.equals("DEQ")) {
                if (antrean.isEmpty()) {
                    sb.append(-1);
                } else {
                    sb.append(antrean.dequeue());
                    dilayani++;
                }
            } else if (cmd.equals("BACK")) {
                sb.append(antrean.isEmpty() ? -1 : antrean.peekBack());
            } else if (cmd.equals("FRONT")) {
                sb.append(antrean.isEmpty() ? -1 : antrean.peekFront());
            } else if (cmd.equals("SKIP")) {
                sb.append(antrean.isEmpty() ? -1 : antrean.skip());
            } else if (cmd.equals("STAT")) {
                sb.append(dilayani);
            }
            
            sb.append('\n');
        }
        
        System.out.print(sb);
    }
}