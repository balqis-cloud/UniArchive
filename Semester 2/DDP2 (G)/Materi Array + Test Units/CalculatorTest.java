import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;

public class CalculatorTest {
    
    private Calculator calculator;
    
    @Before
    public void setUp() {
        // This runs before each test
        calculator = new Calculator();
        System.out.println("Setting up test...");
    }
    
    @After
    public void tearDown() {
        // This runs after each test
        calculator = null;
        System.out.println("Cleaning up...");
    }
    
    @Test
    public void testAddition() {
        // Arrange
        int a = 5;
        int b = 3;
        int expected = 8;
        
        // Act
        int result = calculator.add(a, b);
        
        // Assert
        assertEquals(expected, result);
    }
}

// The class being tested
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }
    
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }

    /*
    Test independence: Each test should run independently

    Arrange-Act-Assert pattern: Set up, execute, verify

    Test coverage: Test normal cases, edge cases, and error cases

    Meaningful names: Test names should describe what they test

    One assertion per test: Ideally test one thing per test method

    Use setup/teardown: Use @Before and @After for repeated code

    Test exceptions: Use @Test(expected = Exception.class)
    */
}