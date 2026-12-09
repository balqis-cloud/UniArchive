import java.io.*;
import java.util.*;

public class Stairs {

    static DataInputStream din = new DataInputStream(new BufferedInputStream(System.in, 1 << 16));
    static byte[] buffer = new byte[1 << 16];
    static int bufferPointer = 0, bytesRead = 0;

    static byte readByte() throws IOException {
        if (bufferPointer == bytesRead) {
            bytesRead = din.read(buffer, 0, buffer.length);
            bufferPointer = 0;
            if (bytesRead == -1) return -1;
        }
        return buffer[bufferPointer++];
    }

    static long readLong() throws IOException {
        long ret = 0;
        int b = readByte();
        while (b <= ' ') b = readByte();
        boolean neg = false;
        if (b == '-') { neg = true; b = readByte(); }
        while (b >= '0' && b <= '9') {
            ret = ret * 10 + (b - '0');
            b = readByte();
        }
        return neg ? -ret : ret;
    }

    static String readToken() throws IOException {
        int b = readByte();
        while (b <= ' ') b = readByte();
        StringBuilder sb = new StringBuilder();
        while (b > ' ') {
            sb.append((char) b);
            b = readByte();
        }
        return sb.toString();
    }

    public static void main(String[] args) throws IOException {
        long T = readLong();
        int X = (int) readLong();
        int C = (int) readLong();
        int Q = (int) readLong();

        long[][] prefix = new long[X + 1][];
        for (int i = 1; i <= X; i++) {
            long[] pre = new long[C + 1];
            for (int j = 1; j <= C; j++) {
                long v = readLong();
                pre[j] = pre[j - 1] + v;
            }
            prefix[i] = pre;
        }

        int[] nextB = new int[X + 1];
        int[] prevB = new int[X + 1];
        for (int i = 1; i <= X; i++) {
            nextB[i] = (i == X) ? 1 : i + 1;
            prevB[i] = (i == 1) ? X : i - 1;
        }

        int[] cnt = new int[X + 1];   // lantai yang sudah hancur (dari atas) per gedung
        int remainingBuildings = X;

        int curr = 1;
        boolean dirKanan = true;
        long poin = 0;
        boolean menang = false;

        StringBuilder sb = new StringBuilder();

        for (int q = 0; q < Q; q++) {
            String tok = readToken();

            if (tok.equals("GA")) {
                dirKanan = !dirKanan;
                sb.append(dirKanan ? "KANAN" : "KIRI").append('\n');
                continue;
            }

            // tok == "S"
            long Si = readLong();

            if (menang) {
                sb.append("MENANG\n");
                continue;
            }

            int rem = C - cnt[curr];
            int take = (int) Math.min(Si, (long) rem);
            long gained = prefix[curr][cnt[curr] + take] - prefix[curr][cnt[curr]];
            cnt[curr] += take;
            poin += gained;

            boolean destroyed = (cnt[curr] == C);
            int moveTo = dirKanan ? nextB[curr] : prevB[curr];

            if (destroyed) {
                int p = prevB[curr], n = nextB[curr];
                nextB[p] = n;
                prevB[n] = p;
                remainingBuildings--;
                if (remainingBuildings == 0) menang = true;
            }
            curr = moveTo;

            if (poin >= T) menang = true;

            sb.append(menang ? "MENANG" : Long.toString(gained)).append('\n');
        }

        System.out.print(sb);
    }
}