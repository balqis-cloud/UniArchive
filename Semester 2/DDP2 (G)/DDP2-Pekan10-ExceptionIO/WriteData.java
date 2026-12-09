public class WriteData {
  public static void main(String[] args) throws Exception {
    java.io.File file = new java.io.File("test2.txt");
    if (file.exists()) {
      System.out.println("File already exists");
      System.exit(0);
    }

    // Create a file
    java.io.PrintWriter output = new java.io.PrintWriter(file);

    // Write formatted output to the file
    output.print("John T Smith ");
    output.println(90);
    output.print("Eric K Jones ");
    output.println(85);
    output.println("test lagi");

    // Close the file
    output.close();

    System.out.println("Program selesai menulis berkas.");
   
  }
}
