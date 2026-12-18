// Balqis Raihana - 2506625981
// No. 1

import java.util.Scanner;

public class No1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String input;

        boolean selesai = false;
        
        String data = "";

        while(!selesai){
            System.out.print("Masukkan string: ");
            input = scanner.nextLine(); 

            if (input.equals("selesai")){
                selesai = true;
            }  
            else if (isValidLength(input)) {
                data = data + input + "\n";
            }
           
        }
        scanner.close();

        Scanner kumpulanData = new Scanner(data);
        System.out.println("Input pengguna yang lebih besar dari 5 dan lebih kecil dari 9 adalah:");

        System.out.println(data);
    }

    public static boolean isValidLength(String input) {
        return input.length() > 5 && input.length() < 9;
    }
}