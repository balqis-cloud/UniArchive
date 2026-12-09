import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import org.junit.Test;

public class DigitalRootTest {
    DigitalRoot digitalRoot;

    @Before
    public void setUp() {
        digitalRoot = new DigitalRoot();
    }

    @Test
    public void getSumDigitTest() {
        assertEquals(36, digitalRoot.sumDigit(9999));
        assertEquals(9, digitalRoot.sumDigit(9));
        assertEquals(1, digitalRoot.sumDigit(100000000));
        assertEquals(21, digitalRoot.sumDigit(123456));
    }

    @Test
    public void getDigitalRootTest() {
        assertEquals(9, digitalRoot.getDigitalRoot(9999));
        assertEquals(9, digitalRoot.getDigitalRoot(9));
        assertEquals(1, digitalRoot.getDigitalRoot(100000000));
        assertEquals(3, digitalRoot.getDigitalRoot(123456));
    }

    @Test
    public void testMain() {
        // 1. Save the original System.in and System.out
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        try {
            // 2. Simulate typing "199" and pressing Enter
            String simulatedInput = "199\n";
            System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

            // 3. Set up a catcher for the console output
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            System.setOut(new PrintStream(outputStream));

            // 4. Run your main method!
            DigitalRoot.main(new String[]{});

            // 5. Convert the caught output into a String
            String consoleOutput = outputStream.toString();
            
            // --> We need an assertion here! <--
            assertTrue(consoleOutput.contains("getDigitalRoot(199) --> 1"));

        } finally {
            // 6. Restore the original input/output streams so other tests don't break
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }
}