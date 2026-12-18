import java.util.*;

public class TestCircleWithCustomException {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int input=0;
    do{
      System.out.println("Tuliskan radius: ");     

      try {
        input = scanner.nextInt();
        new CircleWithCustomException(input);
      }
      catch (InvalidRadiusException ex){
        System.out.println("Invalid Radius:" + ex.getMessage()); 
      }
      catch(IllegalArgumentException ex){
        System.out.println("Illegal Argument: " + ex.getMessage());
      }
      catch(InputMismatchException ex){
        System.out.println("Input Mismatch: " + ex.getMessage());
        System.out.println("Please enter integer value only!");
        scanner.nextLine(); // untuk menghabiskan isi scanner.
      }
    }while(input>0);
    
    scanner.close();
    System.out.println("Number of objects created: " + 
      CircleWithCustomException.getNumberOfObjects());
  }
}

