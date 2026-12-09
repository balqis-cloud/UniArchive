import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;

public class ReadDataTest {
    
    @Test
    public void checkException(){
        ReadData rd = new ReadData();

        assertThrows(FileNotFoundException.class, () -> {
            rd.bacaBerkas("berkas-tidak-ada.txt");
        });
    }

    @Test
    public void checkIllegalArgument(){

        assertThrows(InputMismatchException.class, () -> {
            ReadDataWithAutoClose.main(null);
        });
    }

    @Test
    public void checkBaca3data() throws Exception{
        ReadData rd = new ReadData();
        // Harap diperiksa terlebih dahulu agar berkas scores.txt
        // memang berisi 3 data. 
        assertEquals(3, rd.bacaBerkas("scores.txt"));
    }

    @Test
    public void checkBaca2data() throws Exception{
        ReadData rd = new ReadData();
        // Harap diperiksa terlebih dahulu agar berkas scores-invalid.txt
        // memang berisi 2 data valid, karena satu data format type nya tidak sesuai.
        // seharusnya int tapi berisi string.  
        // Isi berkas scores-invalid: 
        /*
amir a aa 10
budi b bb duabelas
cecep c cc 15
         */
        // Seharusnya pada baris dua entry ke-4 berisi bilangan bulat
        // bukan berisi string 'duabelas'. Jadi hanya 2 data yang valid
        assertEquals(2, rd.bacaBerkas("scores-invalid.txt"));
    }
}
