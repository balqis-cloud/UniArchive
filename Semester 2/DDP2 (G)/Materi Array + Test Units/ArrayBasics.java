public class ArrayBasics {
    public static void main(String[] args) {

        // Declaration
        // int[] numbers;           // Recommended way
        // String names[];          // Works but less common

        // // Creation (allocating memory)
        // numbers = new int[5];    // Creates array of 5 integers (all default to 0)
        // names = new String[3];   // Creates array of 3 Strings (all default to null)

        // // Declaration and creation in one line
        // int[] scores = new int[10];
        // String[] students = new String[20];

        // // Array literal - declaring and initializing with values
        // int[] ages = {18, 22, 25, 30, 35};
        // String[] months = {"Jan", "Feb", "Mar", "Apr"};

        // Creating and initializing array
        int[] numbers = new int[5];
        
        // Setting values (index 0 to 4)
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;
        
        // Getting values
        System.out.println(numbers[0]); // Output: 10
        System.out.println(numbers[2]); // Output: 30
        
        // Array length
        System.out.println("Array length: " + numbers.length); // Output: 5
        
        // Common mistake: index out of bounds
        // numbers[5] = 60; // This will cause ArrayIndexOutOfBoundsException


        
        /*
        Zero-indexed: First element is at index 0

        Fixed size: Once created, size cannot be changed

        Homogeneous: All elements must be same type

        length property: Get array size with array.length

        Utility methods: Use Arrays class for common operations
        */
    }
}