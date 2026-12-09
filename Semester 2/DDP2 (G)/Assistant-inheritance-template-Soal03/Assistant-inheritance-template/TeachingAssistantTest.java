import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class TeachingAssistantTest {
    private TeachingAssistant ta;

    @BeforeEach
    void setUp() {
        ta = new TeachingAssistant("ani", 2020);
    }

    @Test
    void addCourseWithinLimitSucceedsAndTracksCredits() {
        assertTrue(ta.addCourse("ddp2", 4));
        assertTrue(ta.addCourse("ddp1", 3));
        assertEquals(2, ta.getNumberOfCourse());
        assertArrayEquals(new String[]{"ddp2", "ddp1", null, null, null}, ta.getCourse());
        assertArrayEquals(new int[]{4, 3, 0, 0, 0}, ta.getCredit());
    }

    @Test
    void addCourseAboveLimitFailsAndDoesNotMutateState() {
        assertTrue(ta.addCourse("c1", 1));
        assertTrue(ta.addCourse("c2", 1));
        assertTrue(ta.addCourse("c3", 1));
        assertTrue(ta.addCourse("c4", 1));
        assertTrue(ta.addCourse("c5", 1));
        assertFalse(ta.addCourse("overflow", 99));
        assertEquals(5, ta.getNumberOfCourse());
        assertEquals("c5", ta.getCourse()[4]);
    }

    @Test
    void getSalarySumsAllCreditWithDefaultBaseSalary() {
        ta.addCourse("ddp2", 4);
        ta.addCourse("ddp1", 3);
        double salary = ta.getSalary();
        assertEquals((4 + 3 + 0 + 0 + 0) * 200000, salary);
    }

    @Test
    void getSalaryUsesCustomBaseSalary() {
        TeachingAssistant custom = new TeachingAssistant("budi", 2019, 1000);
        custom.addCourse("algoritma", 2);
        assertEquals(2 * 1000, custom.getSalary());
    }

    @Test
    void toStringReturnsPrefixOnly() {
        assertEquals("Teaching assistant - asisten nama: ani, angkatan: 2020", ta.toString());
    }
}
