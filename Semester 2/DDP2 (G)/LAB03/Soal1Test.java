import org.junit.Test;
import static org.junit.Assert.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class Soal1Test {

    @Test
    public void testIsLeapYear() {
        //TODO: Complete the test cases to cover all cases of the isLeapYear() method.
        assertTrue(Soal1.isLeapYear(2000));
        assertTrue(Soal1.isLeapYear(2024));  // divisible by 4, not by 100
        assertTrue(Soal1.isLeapYear(1996));  // divisible by 4, not by 100
        
        // Non-leap years
        assertFalse(Soal1.isLeapYear(1900)); // divisible by 100, not by 400
        assertFalse(Soal1.isLeapYear(2023)); // not divisible by 4
        assertFalse(Soal1.isLeapYear(2025)); // not divisible by 4
    }

    @Test
    public void testGetMonthName() {
        //TODO: Complete the test cases to cover all cases of the getMonthName() method.
        assertEquals("Januari", Soal1.getMonthName(1));
        assertEquals("Februari", Soal1.getMonthName(2));
        assertEquals("Maret", Soal1.getMonthName(3));
        assertEquals("April", Soal1.getMonthName(4));
        assertEquals("Mei", Soal1.getMonthName(5));
        assertEquals("Juni", Soal1.getMonthName(6));
        assertEquals("Juli", Soal1.getMonthName(7));
        assertEquals("Agustus", Soal1.getMonthName(8));
        assertEquals("September", Soal1.getMonthName(9));
        assertEquals("Oktober", Soal1.getMonthName(10));
        assertEquals("November", Soal1.getMonthName(11));
        assertEquals("Desember", Soal1.getMonthName(12));
    }

    @Test
    public void testGetDaysInMonth() {
         //TODO: Complete the test cases to cover all cases of the getDaysInMonth() method.
        // February
        assertEquals(29, Soal1.getDaysInMonth(2, 2024)); // leap year
        assertEquals(28, Soal1.getDaysInMonth(2, 2023)); // non-leap year
        
        // 31-day months
        assertEquals(31, Soal1.getDaysInMonth(1, 2024)); // January
        assertEquals(31, Soal1.getDaysInMonth(3, 2024)); // March
        assertEquals(31, Soal1.getDaysInMonth(5, 2024)); // May
        assertEquals(31, Soal1.getDaysInMonth(7, 2024)); // July
        assertEquals(31, Soal1.getDaysInMonth(8, 2024)); // August
        assertEquals(31, Soal1.getDaysInMonth(10, 2024)); // October
        assertEquals(31, Soal1.getDaysInMonth(12, 2024)); // December
        
        // 30-day months
        assertEquals(30, Soal1.getDaysInMonth(4, 2024)); // April
        assertEquals(30, Soal1.getDaysInMonth(6, 2024)); // June
        assertEquals(30, Soal1.getDaysInMonth(9, 2024)); // September
        assertEquals(30, Soal1.getDaysInMonth(11, 2024)); // November
    }


    //-----------------------------------------------------------//
    // Test Cases dibawah ini digunakan untuk mengetest main method
    // Silahkan dipelajari bagaimana cara menguji main method yang membutuhkan input output dari user
    // Anda tidak perlu melengkapi apapun pada test cases ini
    // namun anda harus memastikan bahwa test cases dibawah ini Pass
    //-----------------------------------------------------------//

    @Test
    public void testMainLeapYearFebruary() {
        String input = "2\n2024\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setIn(in);
        System.setOut(new PrintStream(out));

        Soal1.main(new String[]{});

        String output = out.toString();
        assertTrue(output.contains("Masukkan Bulan (1-12):"));
        assertTrue(output.contains("Masukkan Tahun:"));
        assertTrue(output.contains("Februari 2024 memiliki 29 hari"));

        System.setIn(System.in);
        System.setOut(System.out);
    }

    @Test
    public void testMainNonLeapYearFebruary() {
        String input = "2\n2023\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setIn(in);
        System.setOut(new PrintStream(out));

        Soal1.main(new String[]{});

        String output = out.toString();
        assertTrue(output.contains("Februari 2023 memiliki 28 hari"));

        System.setIn(System.in);
        System.setOut(System.out);
    }


    @Test
    public void testMainInvalidMonth() {
        String input = "13\n2024\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setIn(in);
        System.setOut(new PrintStream(out));

        Soal1.main(new String[]{});

        String output = out.toString();
        assertTrue(output.contains("Bulan Tidak Valid 2024 memiliki 0 hari"));

        System.setIn(System.in);
        System.setOut(System.out);
    }
}