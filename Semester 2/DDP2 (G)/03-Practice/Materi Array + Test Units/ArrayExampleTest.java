import org.junit.Test;
import static org.junit.Assert.*;

public class ArrayExampleTest {
    
    private static String[] months = {
        "Januari", "Februari", "Maret", "April", "Mei", "Juni",
        "Juli", "Agustus", "September", "Oktober", "November", "Desember"
    };
    
    @Test
    public void testGetMonthName() {
        // Test all months
        assertEquals("Januari", months[0]);
        assertEquals("Februari", months[1]);
        assertEquals("Desember", months[11]);
        
        // Test array length
        assertEquals(12, months.length);
        
        // Test that array is not empty
        assertNotNull(months);
        assertTrue(months.length > 0);
    }
    
    @Test
    public void testMonthNameContainsOnlyLetters() {
        for (String month : months) {
            assertTrue(month.matches("[A-Za-z]+"));
        }
    }
}