import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Arrays;

public class ArrayTesting {
    
    // Method to test
    public static int[] sortArray(int[] arr) {
        int[] result = arr.clone();
        Arrays.sort(result);
        return result;
    }
    
    public static int findMax(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }
    
    @Test
    public void testSortArray() {
        int[] input = {5, 2, 8, 1, 9};
        int[] expected = {1, 2, 5, 8, 9};
        
        int[] result = sortArray(input);
        
        assertArrayEquals(expected, result);
        assertNotSame(input, result); // Should return new array
    }
    
    @Test
    public void testFindMax() {
        int[] numbers = {45, 23, 78, 12, 56};
        
        assertEquals(78, findMax(numbers));
        assertTrue(findMax(numbers) > 70);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testFindMaxWithEmptyArray() {
        int[] empty = {};
        findMax(empty);
    }
}