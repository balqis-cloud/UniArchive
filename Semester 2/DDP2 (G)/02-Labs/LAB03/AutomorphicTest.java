import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

public class AutomorphicTest {
    Automorphic automorphic;

    @Before
    public void setUp() {
        automorphic = new Automorphic();
    }

    @Test
    public void testGetDivisor() {
        assertEquals(10, automorphic.getDivisor("5"));
        assertEquals(100, automorphic.getDivisor("25"));
        assertEquals(1000, automorphic.getDivisor("245"));
        assertEquals(10000, automorphic.getDivisor("2445"));
        assertEquals(100000, automorphic.getDivisor("44625"));
    }

    @Test
    public void testIsAutomorphic() {
        assertTrue(automorphic.isAutomorphic(5));
        assertTrue(automorphic.isAutomorphic(25));
        assertTrue(automorphic.isAutomorphic(76));
        assertFalse(automorphic.isAutomorphic(7));
        assertFalse(automorphic.isAutomorphic(3));
        assertFalse(automorphic.isAutomorphic(11));
    }

    @Test
    public void testMain() {
        // 1. Save the original System.in and System.out
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        try {
            // 2. Simulate typing "199" and pressing Enter
            String simulatedInput = "25\n";
            System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));

            // 3. Set up a catcher for the console output
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            System.setOut(new PrintStream(outputStream));

            // 4. Run your main method!
            automorphic.main(new String[]{});

            // 5. Convert the caught output into a String
            String consoleOutput = outputStream.toString();
            
            // --> We need an assertion here! <--
            assertTrue(consoleOutput.contains("TRUE"));
            assertFalse(consoleOutput.contains("FALSE"));

        } finally {
            // 6. Restore the original input/output streams so other tests don't break
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }
}