import java.io.*;
import java.util.*;

public class LoncatTangga {

    private static InputReader in;
    private static PrintWriter out;

    public static void main(String[] args) {

        InputStream inputStream = System.in;
        in = new InputReader(inputStream);

        OutputStream outputStream = System.out;
        out = new PrintWriter(outputStream);

        int N = in.nextInteger();

        // TODO: implement
        int[] rusak = new int[N];
        for (int i = 0; i<N; i++) {
            rusak[i] = in.nextInteger();
        }

        int[] dp = new int[N];

        dp[0] = 1;

        if (rusak[1] == 0) {
            dp[1] = 1;
        } else {
            dp[1] = 0;
        }

        for (int i = 2; i < N; i++) {
            dp[i] = dp[i-2] + dp[i-1];
            if (rusak[i] == 1) {
                dp[i] = 0;
            }
        }
        
        out.println(dp[N-1]);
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