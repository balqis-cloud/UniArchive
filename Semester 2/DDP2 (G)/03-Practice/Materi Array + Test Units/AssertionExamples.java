import org.junit.Test;
import static org.junit.Assert.*;

public class AssertionExamples {
    
    @Test
    public void testAssertions() {
        // assertEquals - checks if two values are equal
        assertEquals(5, 2 + 3);
        assertEquals("Strings should match", "Hello", "Hello");
        
        // assertNotEquals - checks if two values are not equal
        assertNotEquals(10, 5 + 5); // This would fail
        
        // assertTrue / assertFalse - checks boolean conditions
        assertTrue(10 > 5);
        assertFalse(10 < 5);
        
        // assertNull / assertNotNull
        String str = null;
        assertNull(str);
        str = "Hello";
        assertNotNull(str);
        
        // assertSame / assertNotSame - checks object references
        String s1 = "Hello";
        String s2 = "Hello";
        assertSame(s1, s2); // String literals are interned
        
        // assertArrayEquals - checks array equality
        int[] expected = {1, 2, 3};
        int[] actual = {1, 2, 3};
        assertArrayEquals(expected, actual);
        
        // fail - explicitly fail a test
        if (false) {
            fail("This should not happen");
        }
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testException() {
        Calculator calc = new Calculator();
        calc.divide(10, 0); // Should throw IllegalArgumentException
    }
}