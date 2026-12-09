// Balqis Raihana - 2506625981
// No. 3

import java.util.Random;
import java.util.Scanner;

public class No3 {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
           
        System.out.print("Masukkan sebuah kalimat: ");
        String stc = obj.nextLine();

        Random random = new Random();
        int batasAwal = random.nextInt(stc.length());
        int batasAkhir = random.nextInt(stc.length() - batasAwal) + batasAwal;

        System.out.print("Apa substring dari indeks " + batasAwal + " hingga " + batasAkhir + "? ");
        String ans = obj.nextLine();

        if (ans.equals(stc.substring(batasAwal, batasAkhir+1))){
            System.out.println("✔ Benar! Keren, kamu jago string!");
        } else {
            System.out.println("✗ Kurang tepat. Jawaban yang benar: " + stc.substring(batasAwal, batasAkhir+1));
        }

        obj.close();
    }
}