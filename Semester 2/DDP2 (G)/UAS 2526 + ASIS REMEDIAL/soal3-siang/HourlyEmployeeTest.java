import org.junit.Test;
import static org.junit.Assert.*;

public class HourlyEmployeeTest {
    HourlyEmployee a = new HourlyEmployee("IT#2026#001", "Balqis", 1000000, 200);

    @Test
    public void testGetFinalSalary() {
        assertEquals(200000000, a.getFinalSalary(), 0.1);
    }

    @Test
    public void testGetHourlyWage() {
        assertEquals(1000000, a.getHourlyWage(), 0.1);
    }

    @Test
    public void testGetTotalHour() {
        assertEquals(200, a.getTotalHour());
    }

    @Test
    public void testGetType() {
        assertEquals("hourly", a.getType());
    }   

    @Test
    public void testToString() {
         assertEquals("Employee: Balqis, type: hourly, total hour: 200, salary: 200000000", a.toString());
    }
}
