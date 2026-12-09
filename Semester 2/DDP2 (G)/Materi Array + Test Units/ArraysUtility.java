import java.util.Arrays;

public class ArraysUtility {
    public static void main(String[] args) {
        int[] arr1 = {5, 2, 8, 1, 9};
        int[] arr2 = {5, 2, 8, 1, 9};
        
        // toString() - convert array to readable string
        System.out.println(Arrays.toString(arr1)); // [5, 2, 8, 1, 9]
        
        // sort() - sort the array
        Arrays.sort(arr1);
        System.out.println(Arrays.toString(arr1)); // [1, 2, 5, 8, 9]
        
        // binarySearch() - search in sorted array
        int index = Arrays.binarySearch(arr1, 8);
        System.out.println("Index of 8: " + index); // 3
        
        // equals() - compare arrays
        System.out.println(Arrays.equals(arr1, arr2)); // false
        
        // fill() - fill array with value
        int[] filled = new int[5];
        Arrays.fill(filled, 7);
        System.out.println(Arrays.toString(filled)); // [7, 7, 7, 7, 7]
    }
}