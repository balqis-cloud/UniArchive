import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ReadData {
  public static void main(String[] args) throws FileNotFoundException {
    ReadData rd = new ReadData();
    rd.bacaBerkas("scores-invalid.txt");
  }

  public void prosesSatuBaris(Scanner input) throws InputMismatchException{
    String firstName = input.next();
    String mi = input.next();
    String lastName = input.next();
    int score = input.nextInt();
    System.out.println(
      firstName + " " + mi + " " + lastName + " " + score);
  }

  public int bacaBerkas(String namaBerkas)throws FileNotFoundException{
    // Create a File instance
    java.io.File file = new java.io.File(namaBerkas);

    // Create a Scanner for the file
    Scanner input = new Scanner(file);
    int count = 0;
    // Read data from a file
    while (input.hasNext()) {
      try{
        prosesSatuBaris(input);
        count++;
      }
      catch(InputMismatchException ex){
        System.out.println("--Error: Baris berkas tidak valid." );
        System.out.println("--Error: Ditemukan: " + input.nextLine());
      }
    }

    // Close the file
    input.close();    
    return count;
  }
}
