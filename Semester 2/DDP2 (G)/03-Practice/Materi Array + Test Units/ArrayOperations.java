import java.util.Arrays;

public class ArrayOperations {
    public static void main(String[] args) {
        // 1. Finding maximum value
        int[] numbers = {45, 23, 78, 12, 56, 89, 34};
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println("Maximum: " + max);
        
        // 2. Calculating sum and average
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        double average = (double) sum / numbers.length;
        System.out.println("Sum: " + sum + ", Average: " + average);
        
        // 3. Searching for a value
        int searchValue = 56;
        boolean found = false;
        for (int num : numbers) {
            if (num == searchValue) {
                found = true;
                break;
            }
        }
        System.out.println("Found " + searchValue + ": " + found);
        
        // 4. Sorting arrays
        Arrays.sort(numbers);
        System.out.println("Sorted array: " + Arrays.toString(numbers));
        
        // 5. Copying arrays
        int[] copy1 = Arrays.copyOf(numbers, numbers.length);
        int[] copy2 = numbers.clone();
        int[] copy3 = new int[numbers.length];
        System.arraycopy(numbers, 0, copy3, 0, numbers.length);
        
        // 6. Filling arrays
        int[] filledArray = new int[5];
        Arrays.fill(filledArray, 10);
        System.out.println("Filled array: " + Arrays.toString(filledArray));
    }
}