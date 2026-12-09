import java.util.Scanner;

public class Automorphic {
     public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan suatu bilangan bulat positif: ");
        int num = in.nextInt();

        System.out.println(isAutomorphic(num) ? "TRUE" : "FALSE");
    }

    public static int getDivisor(String n) {
        int len = n.length();
        return (int) Math.pow(10, len);
    }

    public static boolean isAutomorphic(int n){
        String nStr = Integer.toString(n);
        int divisor = getDivisor(nStr);

        int sqr = n * n;

        if (sqr % divisor == n) {
            return true;
        }
        return false;
    }
}