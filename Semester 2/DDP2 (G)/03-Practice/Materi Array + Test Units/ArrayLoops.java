public class ArrayLoops {
    public static void main(String[] args) {
        String[] fruits = {"Apple", "Banana", "Orange", "Mango"};
        
        // Method 1: Traditional for loop
        System.out.println("Traditional for loop:");
        for (int i = 0; i < fruits.length; i++) {
            System.out.println("Index " + i + ": " + fruits[i]);
        }
        
        // Method 2: Enhanced for loop (for-each)
        System.out.println("\nEnhanced for loop:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        
        // Method 3: While loop
        System.out.println("\nWhile loop:");
        int j = 0;
        while (j < fruits.length) {
            System.out.println(fruits[j]);
            j++;
        }
    }
}