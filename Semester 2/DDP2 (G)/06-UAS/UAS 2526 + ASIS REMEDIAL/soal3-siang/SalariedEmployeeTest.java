import org.junit.Test;
import static org.junit.Assert.*;

public class SalariedEmployeeTest {
    SalariedEmployee a = new SalariedEmployee("IT#2026#001", "Balqis", 15000000, 0.1);
    SalariedEmployee b = new SalariedEmployee("MAR#2026#001", "Balqis", 15000000, 0.1);
    SalariedEmployee c = new SalariedEmployee("IT#2020#001", "Balqis", 15000000, 0.1);
    SalariedEmployee d = new SalariedEmployee("FIN#2020#001", "Balqis", 15000000, 0.1);
    SalariedEmployee e = new SalariedEmployee("IT#2015#001", "Balqis", 15000000, 0.1);
    SalariedEmployee f = new SalariedEmployee("CON#2015#001", "Balqis", 15000000, 0.1);

    @Test
    public void testGetBasicSalary() {
        assertEquals(15000000, a.getBasicSalary(), 0.1);
    }

    @Test
    public void testGetFinalSalary() {
        assertEquals(13950000, a.getFinalSalary(), 0.1);
        assertEquals(13860000, b.getFinalSalary(), 0.1);
        assertEquals(14400000, c.getFinalSalary(), 0.1);
        assertEquals(14220000, d.getFinalSalary(), 0.1);
        assertEquals(14850000, e.getFinalSalary(), 0.1);
        assertEquals(14580000, f.getFinalSalary(), 0.1);
    }

    @Test
    public void testGetTaxPercentage() {
        assertEquals(0.1, a.getTaxPercentage(), 0.1);
    }

    @Test
    public void testGetTunjangan() {
        assertEquals(500000, a.getTunjangan(), 0.1);
        assertEquals(400000, b.getTunjangan(), 0.1);
        assertEquals(1000000, c.getTunjangan(), 0.1);
        assertEquals(800000, d.getTunjangan(), 0.1);
        assertEquals(1500000, e.getTunjangan(), 0.1);
        assertEquals(1200000, f.getTunjangan(), 0.1);
    }

    @Test
    public void testGetType() {
        assertEquals("salaried", a.getType());
    }

    @Test
    public void testIsIT() {
        assertTrue(a.isIT());
        assertFalse(b.isIT());
    }

    @Test
    public void testToString() {
        assertEquals("Employee: Balqis, type: salaried, id: IT#2026#001, salary: 13950000", a.toString());
    }
}
