import java.util.Scanner;

public class No3 {
    public static void main (String[] args){
        Scanner obj = new Scanner(System.in);
        
        System.out.print("Masukkan ukuran segitiga: ");
        int a = obj.nextInt();
    
        for (int i = 1; i <= a; i++){
            for (int j = a-1; j >= i; j--){
                System.out.printf(" ");
            }
            
            for (int k = 1; k <= (2*i - 1); k++){
                System.out.printf("*");
            }

        System.out.println();
        }
    
        obj.close();
    }
}