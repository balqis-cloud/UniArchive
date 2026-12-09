import java.util.*;

public class InputMismatchExceptionDemo {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    boolean continueInput = true;

    do {
      try {
        System.out.print("Enter an integer: ");
        //input.close();
        int number = input.nextInt();

        // Display the result
        System.out.println(
          "The number entered is " + number);
        
        continueInput = false;
      } 
      catch (InputMismatchException ex) {
        System.out.println("Try again. (" + 
          "Incorrect input: an integer is required)");
        System.out.println("Cetak Messages: " + ex.getMessage());
        input.nextLine(); // discard input 
      }
      catch(IllegalStateException ex){
        System.out.println("Scanner has been closed");
        continueInput = false;
      }
    } while (continueInput);

    System.out.println("terima kasih sudah menggunakan program kami!");
  }
}
