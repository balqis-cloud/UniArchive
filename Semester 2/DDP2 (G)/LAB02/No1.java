import java.util.Scanner;

public class No1 {
    public static void main (String[] args){
        Scanner obj = new Scanner(System.in);

        System.out.print("Masukkan bilangan: ");
        int a = obj.nextInt();
        
        int JumlahLangkah = 0;

        while (a > 1){
        if (a % 2 == 0){
            a = a / 2;
            JumlahLangkah++;
            System.out.println(a);
        } else {
            a = a*3 + 1;
            JumlahLangkah++;
            System.out.println(a);
        }
        }
        System.out.println("Jumlah langkah: " + JumlahLangkah);

        obj.close();
    }
}