import org.junit.Test;
import static org.junit.Assert.*;

public class BestPractices {
    
    // 1. Test one thing at a time
    @Test
    public void shouldReturnTrueForLeapYear() {
        assertTrue(isLeapYear(2024));
    }
    
    @Test
    public void shouldReturnFalseForNonLeapYear() {
        assertFalse(isLeapYear(2023));
    }
    
    // 2. Use meaningful test names
    @Test
    public void calculateDaysInFebruary_WithLeapYear_Returns29() {
        assertEquals(29, getDaysInMonth(2, 2024));
    }
    
    // 3. Test edge cases
    @Test
    public void getDaysInMonth_WithInvalidMonth_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            getDaysInMonth(13, 2024);
        });
    }
    
    // 4. Test boundary values
    @Test
    public void isLeapYear_WithYearDivisibleBy400_ReturnsTrue() {
        assertTrue(isLeapYear(2000));
        assertTrue(isLeapYear(1600));
        assertTrue(isLeapYear(2400));
    }
    
    @Test
    public void isLeapYear_WithYearDivisibleBy100ButNot400_ReturnsFalse() {
        assertFalse(isLeapYear(1900));
        assertFalse(isLeapYear(2100));
        assertFalse(isLeapYear(2200));
    }
    
    // Helper methods (what we're testing)
    private boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
    
    private int getDaysInMonth(int month, int year) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month");
        }
        // Implementation here
        return 30; // placeholder
    }
}