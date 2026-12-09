import java.util.*;

public class PraLab_Memo {
    static final int MOD = 1_000_000_007;
    static long[] memo;
    static boolean[] dihitung;

    static long cara(int n) {
        if (n < 0) { // base case: tidak valid
            return 0;
        }
        if (n == 0) { // base case: sudah sampai
            return 1;
        }
        if (dihitung[n]) { // sudah pernah dihitung
            return memo[n];
        }
        
        long hasil = (cara(n - 1) + cara(n - 2) + cara(n - 3)) % MOD;
        memo[n] = hasil;
        dihitung[n] = true;
            return hasil;
        }

        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        memo = new long[n + 1];
        dihitung = new boolean[n + 1];
        System.out.println(cara(n));

        sc.close();
    }
}