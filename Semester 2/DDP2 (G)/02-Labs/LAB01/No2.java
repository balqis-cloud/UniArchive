// Balqis Raihana - 2506625981
// No. 2

import java.util.Scanner;

public class No2 {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
           
        int a, b, c, d;

        System.out.print("Masukkan bilangan pertama: ");
        a = obj.nextInt();
        System.out.print("Masukkan bilangan kedua: ");
        b = obj.nextInt();
        System.out.print("Masukkan bilangan ketiga: ");
        c = obj.nextInt();
        System.out.print("Masukkan bilangan keempat: ");
        d = obj.nextInt();

        if (a<=b && a<=c && a<=d){
            System.out.println("Bilangan terkecil adalah: " + a);
        } else if (b<=a && b<=c && b<=d){
            System.out.println("Bilangan terkecil adalah: " + b);
        } else if (c<=a && c<=b && c<=d){
            System.out.println("Bilangan terkecil adalah: " + c);
        } else if (d<=a && d<=b && d<=c){
            System.out.println("Bilangan terkecil adalah: " + d); 
        }

        if (a>=b && a>=c && a>=d){
            System.out.println("Bilangan terbesar adalah: " + a);
        } else if (b>=a && b>=c && b>=d){
            System.out.println("Bilangan terbesar adalah: " + b);
        } else if (c>=a && c>=b && c>=d){
            System.out.println("Bilangan terbesar adalah: " + c);
        } else if (d>=a && d>=b && d>=c){
            System.out.println("Bilangan terbesar adalah: " + d);
        }

        obj.close();
    }
}