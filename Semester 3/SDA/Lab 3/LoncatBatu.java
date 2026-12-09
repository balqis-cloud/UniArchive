import java.io.*;
import java.util.*;
import java.math.BigInteger;

public class LoncatBatu {

    private static InputReader in;
    private static PrintWriter out;

    public static void main(String[] args) {

        InputStream inputStream = System.in;
        in = new InputReader(inputStream);

        OutputStream outputStream = System.out;
        out = new PrintWriter(outputStream);

        int N = in.nextInteger();

        // TODO: implement
        int[] lompat = new int[N];
        for (int i = 0; i < N; i++) {
            lompat[i] = in.nextInteger();
        }

        BigInteger[] dp = new BigInteger[N];
        Arrays.fill(dp, BigInteger.ZERO);
        dp[0] = BigInteger.ONE;

        for (int i = 0; i < N - 1; i++) {
            if (dp[i].signum() == 0) {
                continue;
            } 

            int batas = Math.min(i + lompat[i], N - 1);
            
            for (int j = i + 1; j <= batas; j++) {
                dp[j] = dp[j].add(dp[i]);
            }
        }

        out.println(dp[N - 1]);

        out.close();
    }

    static class InputReader {

        public BufferedReader reader;
        public StringTokenizer tokenizer;

        public InputReader(InputStream stream) {
            reader = new BufferedReader(new InputStreamReader(stream), 32768);
        }

        public String next() {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                try {
                    tokenizer = new StringTokenizer(reader.readLine());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return tokenizer.nextToken();
        }

        public int nextInteger() {
            return Integer.parseInt(next());
        }

        public long nextLong() {
            return Long.parseLong(next());
        }
    }
}