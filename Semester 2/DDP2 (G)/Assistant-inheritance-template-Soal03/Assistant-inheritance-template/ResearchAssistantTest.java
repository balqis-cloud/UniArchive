import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResearchAssistantTest {

    @Test
    void getSalaryIncludesProjectsByCategory() {
        ResearchAssistant ra = new ResearchAssistant("cici", 2019);
        ra.addCourse("alin", 3);
        ra.addCourse("anum", 2);
        ra.addProject("p1", "lokal");
        ra.addProject("p2", "nasional");
        ra.addProject("p3", "international");

        double baseCourseSalary = (3 + 2 + 0 + 0 + 0) * 200000;
        double expected = baseCourseSalary + (1 * 500000) + (2 * 500000) + (3 * 500000);
        assertEquals(expected, ra.getSalary());
    }

    @Test
    void getSalaryIgnoresUnknownCategoryAndNull() {
        ResearchAssistant ra = new ResearchAssistant("dani", 2021, 100000);
        ra.addProject("p1", "internasional"); // does not match expected keywords
        ra.addProject("p2", null);
        assertEquals(0, ra.getSalary());
    }

    @Test
    void addProjectTracksDataAndCount() {
        ResearchAssistant ra = new ResearchAssistant("esti", 2022);
        ra.addProject("p1", "lokal");
        ra.addProject("p2", "nasional");
        assertEquals(2, ra.getNumberOfProject());
        assertArrayEquals(new String[]{"p1", "p2", null}, ra.getProject());
        assertArrayEquals(new String[]{"lokal", "nasional", null}, ra.getCategory());
    }

    @Test
    void toStringReturnsPrefixOnly() {
        ResearchAssistant ra = new ResearchAssistant("fina", 2020);
        assertEquals("Research assistant - Teaching assistant - asisten nama: fina, angkatan: 2020", 
                     ra.toString());
    }
}
