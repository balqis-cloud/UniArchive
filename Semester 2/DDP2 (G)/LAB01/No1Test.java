import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class No1Test {
    No1 no1;
    
    @Before
    public void setUp() {
        no1 = new No1();
    }

    @Test
    public void isValidLengthTest() {
        boolean result = no1.isValidLength("Jakarta");
        assertTrue(result);
    }
}