import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;
import static org.junit.Assert.*;
import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class ParameterizedTest {
    
    private int input;
    private int expected;
    
    public ParameterizedTest(int input, int expected) {
        this.input = input;
        this.expected = expected;
    }
    
    @Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
            {1, 1},
            {2, 4},
            {3, 9},
            {4, 16},
            {5, 25}
        });
    }
    
    @Test
    public void testSquare() {
        assertEquals(expected, input * input);
    }
}