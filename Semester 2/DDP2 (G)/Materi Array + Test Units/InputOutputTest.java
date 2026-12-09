import org.junit.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.Assert.*;

public class InputOutputTest {
    
    @Test
    public void testMainMethod() {
        // Simulate user input
        String input = "2\n2024\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        
        // Capture output
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        
        // Call main method
        // YourClass.main(new String[]{});
        
        // Verify output
        String output = out.toString();
        assertTrue(output.contains("Februari 2024 memiliki 29 hari"));
        
        // Restore original System.in and System.out
        System.setIn(System.in);
        System.setOut(System.out);
    }
}