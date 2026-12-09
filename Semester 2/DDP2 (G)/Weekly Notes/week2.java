import java.util.Scanner;

public class week2 {
    public static void main(String[] args){
        double x = 3.141492658589;
        System.out.printf("%.1f\n",x);
        System.out.printf("%.3f\n",x);
        System.out.printf("%.5f\n",x);

        System.out.printf("%5.1f\n",x);
        System.out.printf("%5.2f\n",x);
        System.out.printf("%5.3f\n",x);

        System.out.printf("%-5.1f\n",x);
        System.out.printf("%-5.2f\n",x);
        System.out.printf("%-5.3f\n",x);

        // int p = 1;
        // long q = p;
        // System.out.println(q);
        
        // long r =5;
        // // int s = (int)r; //error!!!!

        // // LOOPS
        // int count = 0;
        // while (count<100){
        //     System.out.println("Welcome to Java");
        //     count++;
        // }
        
        // int i;
        // for (i=0; i<100; i++){
        //     System.out.println("Hey JLo");
        // }

        // double tuition = 10000; int year = 0;
        // while (tuition < 20000){
        //     tuition = tuition + (0.07 * tuition);
        //     year++;
        // }
        // System.out.println(year);

        // int a = 1;
        // int b = a++ + ++a; 
        // System.out.println(b); // 1 + 3
        // System.out.println(a++); 
        // System.out.println(++a);  
        // System.out.println(a++); 

        //KOTAK
        Scanner obj = new Scanner(System.in);
        System.out.print("Masukkan nilai n = ");
        int n = obj.nextInt();

        for (int m = 1; m<=n; m++){
            for (int j = 1; j<=n; j++){
                System.out.printf("* ");
            }
            System.out.println();
        }
        System.out.println();
        // SEGITIGA SIKU
        for (int m = 1; m<=n; m++){
            for (int j = 1; j<=m; j++){
                System.out.printf("* ");
            }
            System.out.println();
        }
        //
        int jumlahPrima = 0;
        for (int a = 1; a <= n; a++){
            int jumlahPembagi = 0;
            for (int j = 1; j<=a; j++){
                if (a%j == 0){
                    jumlahPembagi++;
                }
            }
            if (jumlahPembagi == 2){
                System.out.println(a);
                jumlahPrima++;
            }
        }
        System.out.println("Jumlah prima dari 1 sampai " + n + " adalah " + jumlahPrima);
    }
}