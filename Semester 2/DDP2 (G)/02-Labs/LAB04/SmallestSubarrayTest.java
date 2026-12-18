import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class SmallestSubarrayTest {
    private SmallestSubarray ss;

    @Before
    public void setUp() {
        ss = new SmallestSubarray();
    }

    // ===== SUM SUBARRAY =====

    @Test
    public void testSumSubarraySingleElement() {
        int[] arr = {5, 3, 2};
        assertEquals(5, ss.sumSubarray(arr, 0, 0));
        assertEquals(3, ss.sumSubarray(arr, 1, 1));
    }

    @Test
    public void testSumSubarrayFullArray() {
        int[] arr = {1, 2, 3, 4};
        assertEquals(10, ss.sumSubarray(arr, 0, 3));
    }

    @Test
    public void testSumSubarrayMiddle() {
        int[] arr = {2, 3, 1, 2, 4, 3};
        assertEquals(7, ss.sumSubarray(arr, 2, 4)); // 1+2+4
        assertEquals(7, ss.sumSubarray(arr, 4, 5)); // 4+3
    }

    @Test
    public void testSumSubarrayTwoElements() {
        int[] arr = {4, 5};
        assertEquals(9, ss.sumSubarray(arr, 0, 1));
    }

    // ===== FIND SMALLEST FROM =====

    @Test
    public void testFindSmallestFromFound() {
        int[] arr = {2, 3, 1, 2, 4, 3};
        // start=4: [4,3]=7, panjang 2
        assertEquals(2, ss.findSmallestFrom(arr, 4, 7));
    }

    @Test
    public void testFindSmallestFromNotFound() {
        int[] arr = {1, 2, 3};
        assertEquals(Integer.MAX_VALUE, ss.findSmallestFrom(arr, 0, 100));
    }

    @Test
    public void testFindSmallestFromSingleMatch() {
        int[] arr = {7, 2, 3};
        // start=0: arr[0]=7 langsung cocok, panjang 1
        assertEquals(1, ss.findSmallestFrom(arr, 0, 7));
    }

    @Test
    public void testFindSmallestFromStartMiddle() {
        int[] arr = {1, 2, 4, 3};
        // start=1: 2+4=6, tidak. 2+4+3=9, tidak. tidak ketemu target=5
        assertEquals(Integer.MAX_VALUE, ss.findSmallestFrom(arr, 1, 5));
    }

    // ===== SMALLEST SUBARRAY LENGTH =====

    @Test
    public void testSmallestSubarrayLengthExample1() {
        // {2,3,1,2,4,3} target=7 → [4,3] panjang 2
        int[] arr = {2, 3, 1, 2, 4, 3};
        assertEquals(2, ss.smallestSubarrayLength(arr, 7));
    }

    @Test
    public void testSmallestSubarrayLengthExample2() {
        // {1,2,3,4} target=20 → tidak ada → 0
        int[] arr = {1, 2, 3, 4};
        assertEquals(0, ss.smallestSubarrayLength(arr, 20));
    }

    @Test
    public void testSmallestSubarrayLengthExample3() {
        // {1,2,3,4,5} target=9 → [4,5] panjang 2
        int[] arr = {1, 2, 3, 4, 5};
        assertEquals(2, ss.smallestSubarrayLength(arr, 9));
    }

    @Test
    public void testSmallestSubarrayLengthSingleElementMatch() {
        int[] arr = {1, 5, 3};
        assertEquals(1, ss.smallestSubarrayLength(arr, 5));
    }

    @Test
    public void testSmallestSubarrayLengthFullArray() {
        // Hanya seluruh array yang jumlahnya = target
        int[] arr = {1, 2, 3};
        assertEquals(3, ss.smallestSubarrayLength(arr, 6));
    }

    @Test
    public void testSmallestSubarrayLengthSingleElementArray() {
        int[] arr = {7};
        assertEquals(1, ss.smallestSubarrayLength(arr, 7));
        assertEquals(0, ss.smallestSubarrayLength(arr, 5));
    }

    @Test
    public void testSmallestSubarrayLengthNullArray() {
        assertEquals(0, ss.smallestSubarrayLength(null, 5));
    }

    @Test
    public void testSmallestSubarrayLengthEmptyArray() {
        assertEquals(0, ss.smallestSubarrayLength(new int[]{}, 5));
    }

    @Test
    public void testSmallestSubarrayLengthMultipleSameLength() {
        // {1,4,2,4} target=4: arr[1]=4 panjang 1, arr[3]=4 panjang 1 → 1
        int[] arr = {1, 4, 2, 4};
        assertEquals(1, ss.smallestSubarrayLength(arr, 4));
    }
}