import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;


public class MaxDifferenceTest {
    private MaxDifference md;

    @Before
    public void setUp() {
        md = new MaxDifference();
    }

    @Test
    public void testMaxDifferenceSkenarioNormal() {
        // Contoh 1: Lompatan normal
        int[] arr1 = {7, 1, 5, 3, 6, 4};
        assertEquals(5, md.maxDifference(arr1));

        // Contoh 2: Terus menurun (tidak ada selisih positif)
        int[] arr2 = {9, 7, 4, 2};
        assertEquals(0, md.maxDifference(arr2));

        // Contoh 3: Lompatan besar setelah angka 1
        int[] arr3 = {2, 10, 1, 8};
        assertEquals(8, md.maxDifference(arr3));
    }

    @Test
    public void testMaxDifferenceEdgeCases() {
        // Skenario Batas 1: Array Null
        assertEquals(0, md.maxDifference(null));

        // Skenario Batas 2: Array Kosong
        int[] arrKosong = {};
        assertEquals(0, md.maxDifference(arrKosong));

        // Skenario Batas 3: Array hanya berisi 1 elemen
        int[] arrSatuElemen = {5};
        assertEquals(0, md.maxDifference(arrSatuElemen));
    }

        
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    
    @Before
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }
    
    @After
    public void restoreStreams() {
        System.setOut(originalOut);
    }
    
    @Test
    public void testMain_NormalCase() {
        // Simulasi input: 6 elemen dengan array {7,1,5,3,6,4}
        String input = "6\n7\n1\n5\n3\n6\n4\n";
        ByteArrayInputStream inContent = new ByteArrayInputStream(input.getBytes());
        System.setIn(inContent);
        
        // Panggil main method
        MaxDifference.main(new String[]{});
        
        // Verifikasi output
        String output = outContent.toString();
        assertTrue(output.contains("Masukkan jumlah elemen array:"));
        assertTrue(output.contains("Masukkan 6 angka (pisahkan dengan enter):"));
        assertTrue(output.contains("Selisih maksimum adalah: 5"));
    }
    
    @Test
    public void testMain_NoPositiveDifference() {
        // Simulasi input: array {9,7,4,2}
        String input = "4\n9\n7\n4\n2\n";
        ByteArrayInputStream inContent = new ByteArrayInputStream(input.getBytes());
        System.setIn(inContent);
        
        MaxDifference.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("Selisih maksimum adalah: 0"));
    }
    
    @Test
    public void testMain_WithNegativeNumbers() {
        // Simulasi input: array {-2,-5,-1,-8}
        String input = "4\n-2\n-5\n-1\n-8\n";
        ByteArrayInputStream inContent = new ByteArrayInputStream(input.getBytes());
        System.setIn(inContent);
        
        MaxDifference.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("Selisih maksimum adalah: 4"));
    }
    
    @Test
    public void testMain_SingleElement() {
        // Simulasi input: 1 elemen
        String input = "1\n10\n";
        ByteArrayInputStream inContent = new ByteArrayInputStream(input.getBytes());
        System.setIn(inContent);
        
        MaxDifference.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("Selisih maksimum adalah: 0"));
    }
    
    @Test
    public void testMain_TwoElementsIncreasing() {
        // Simulasi input: array {3,8}
        String input = "2\n3\n8\n";
        ByteArrayInputStream inContent = new ByteArrayInputStream(input.getBytes());
        System.setIn(inContent);
        
        MaxDifference.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("Selisih maksimum adalah: 5"));
    }
    
    @Test
    public void testMain_TwoElementsDecreasing() {
        // Simulasi input: array {8,3}
        String input = "2\n8\n3\n";
        ByteArrayInputStream inContent = new ByteArrayInputStream(input.getBytes());
        System.setIn(inContent);
        
        MaxDifference.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("Selisih maksimum adalah: 0"));
    }
    
    @Test
    public void testMain_LargeArray() {
        // Simulasi input: array {2,10,1,8}
        String input = "4\n2\n10\n1\n8\n";
        ByteArrayInputStream inContent = new ByteArrayInputStream(input.getBytes());
        System.setIn(inContent);
        
        MaxDifference.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("Selisih maksimum adalah: 8"));
    }
    
    @Test
    public void testMain_AllSameElements() {
        // Simulasi input: array {5,5,5,5,5}
        String input = "5\n5\n5\n5\n5\n5\n";
        ByteArrayInputStream inContent = new ByteArrayInputStream(input.getBytes());
        System.setIn(inContent);
        
        MaxDifference.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("Selisih maksimum adalah: 0"));
    }
    
    @Test
    public void testMain_IncreasingWithNegative() {
        // Simulasi input: array {-5,-2,0,3,7}
        String input = "5\n-5\n-2\n0\n3\n7\n";
        ByteArrayInputStream inContent = new ByteArrayInputStream(input.getBytes());
        System.setIn(inContent);
        
        MaxDifference.main(new String[]{});
        
        String output = outContent.toString();
        assertTrue(output.contains("Selisih maksimum adalah: 12")); // 7 - (-5) = 12
    }
}