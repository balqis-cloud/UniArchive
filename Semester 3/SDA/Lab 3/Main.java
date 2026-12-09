import java.util.*;

public class Main {

    static final long MOD = 1_000_000_007L;
    static HashMap<Integer, Long> memo = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(cara(n));
    }

    static long cara(int n) {
        if (n == 0) return 1;
        if (n < 0) return 0;

        if (memo.containsKey(n)) {
            return memo.get(n);
        }

        long hasil = (cara(n - 1) + cara(n - 2) + cara(n - 3)) % MOD;
        memo.put(n, hasil);
        return hasil;
    }
}