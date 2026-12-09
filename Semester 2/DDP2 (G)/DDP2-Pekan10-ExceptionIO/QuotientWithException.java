import java.util.InputMismatchException;
import java.util.Scanner;

public class QuotientWithException { 
  public static int quotient(int number1, int number2) {
    if (number2 == 0)
      throw new ArithmeticException("Pembagi tidak boleh nol.");

    return number1 / number2;
  }

  public static int ambilInt(){
    int number =0;
    boolean flag;
    do{
      try{
        Scanner input = new Scanner(System.in);
        number = input.nextInt();
        flag = false;
      }
      catch(InputMismatchException ex){
          System.out.println("Input should be number!");
          System.out.println("Pesan error: " + ex.getMessage());
          flag = true; 
      }
    }while (flag);

    return number;
  }
  
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    // Prompt the user to enter two integers
    System.out.print("Enter first integer: ");
    int number1 = input.nextInt();
    boolean flag = true;
    while(flag){
      try {
        System.out.print("Enter second integer: ");
        int number2 = ambilInt();
        int result = quotient(number1, number2);
        System.out.println(number1 + " / " + number2 + " is " 
          + result);
        flag=false;
      }
      catch (ArithmeticException ex) { 
        System.out.println("Exception: an integer " + 
          "cannot be divided by zero ");
        System.out.println("Cetak messages: " + ex.getMessage());
      }
      catch (InputMismatchException ex){
        System.out.println("Input should be number!");
      }
    }

    System.out.println("Execution continues ...");
  }
}
