import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class Lab3 {
    private static InputReader in;
    private static PrintWriter out;
    private static int n;
    private static int[] maxStops;
    private static boolean[] blocked;
    private static BigInteger[] dp;

    public static void main(String[] args) {
        in = new InputReader(System.in);
        out = new PrintWriter(System.out);

        n = in.nextInt();
        int m = in.nextInt();

        maxStops = new int[n];
        for (int i = 0; i < n; i++) {
            maxStops[i] = in.nextInt();
        }

        blocked = new boolean[n];
        for (int i = 0; i < m; i++) {
            int stop = in.nextInt();

            blocked[stop] = true;
        }

        dp = new BigInteger[n];

        BigInteger answer = countRoutes(0);
        
        out.println(answer);
        out.close();
    }

    private static BigInteger countRoutes(int stop) {
        if (stop == n-1) {
            return BigInteger.ONE;
        }

        if (stop >= n || blocked[stop]) {
            return BigInteger.ZERO;
        }

        if (dp[stop] != null) {
            return dp[stop];
        }

        BigInteger allRoutes = BigInteger.ZERO;
        int batas = maxStops[stop];

        for (int i = 1; i <= batas; i++) {
            int next = stop + i;

            // if (i == 1 && (next != n-1)) {
            //     continue;
            // }   

            if (next < n) {
                allRoutes = allRoutes.add(countRoutes(next));
            }
        }

        dp[stop] = allRoutes;

        return allRoutes;
        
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
