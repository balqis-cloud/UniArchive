import java.util.Scanner;

public class DigitalRoot {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan sebuah bilangan bulat positif: ");
        int n = in.nextInt();

        System.out.printf("getDigitalRoot(" + n + ") --> " + getDigitalRoot(n));
    }

    public static int sumDigit(int n) {
        String nS = Integer.toString(n);
        int panjang = nS.length();

        if (panjang == 1) {
            return n;
        }

        return n % 10 + sumDigit(n/10);
    }
    
    public static int getDigitalRoot(int n) {
        String nS = Integer.toString(n);
        int panjang = nS.length();


        if (panjang == 1) {
            return n;
        }

        int sum = sumDigit(n);
        return getDigitalRoot(sum);
    }
}