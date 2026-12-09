import java.util.Scanner;

public class ContohException {
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        System.out.println("Tulskan sebuah bilangan bulat: ");
        input.close();
        int datum = input.nextInt();
        System.out.println("Inputnya adalah: " + datum);
    }
}
