import org.junit.Test;
import static org.junit.Assert.*;

public class EmployeeTest {
    Employee one = new HourlyEmployee("IT#2026#001", "Balqis", 1000000, 200);

    @Test
    public void testGetId() {
        assertEquals("IT#2026#001", one.getId());
    }

    @Test
    public void testGetName() {
        assertEquals("Balqis", one.getName());
    }
}
