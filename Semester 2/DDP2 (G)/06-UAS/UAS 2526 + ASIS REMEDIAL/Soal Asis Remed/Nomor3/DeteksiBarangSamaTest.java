import static org.junit.Assert.*;
import org.junit.Test;

public class DeteksiBarangSamaTest {

    @Test
    public void testDataNull() {
        DeteksiBarangSama analisis1 = new DeteksiBarangSama(null, new String[]{"Susu"});
        DeteksiBarangSama analisis2 = new DeteksiBarangSama(new String[]{"Roti"}, null);

        assertEquals(-1, analisis1.hitungBarangSama());
        assertEquals(-1, analisis2.hitungBarangSama());
    }

    @Test
    public void testTanpaKesamaan() {
        String[] k1 = {"Susu", "Roti", "Keju"};
        String[] k2 = {"Apel", "Jeruk", "Pisang"};
        
        DeteksiBarangSama analisis = new DeteksiBarangSama(k1, k2);
        assertEquals(0, analisis.hitungBarangSama());
    }

    @Test
    public void testAdaDuaBarangSama() {
        String[] k1 = {"Susu", "Roti", "Keju", "Telur"};
        String[] k2 = {"Minyak", "Susu", "Beras", "Keju"}; 
        
        DeteksiBarangSama analisis = new DeteksiBarangSama(k1, k2);
        assertEquals(2, analisis.hitungBarangSama());
    }

    @Test
    public void testSemuaBarangSama() {
        String[] k1 = {"A", "B", "C"};
        String[] k2 = {"C", "B", "A"}; 
        
        DeteksiBarangSama analisis = new DeteksiBarangSama(k1, k2);
        assertEquals(3, analisis.hitungBarangSama());
    }
    
    @Test
    public void testPanjangArrayBerbeda() {
        String[] k1 = {"Kopi", "Teh"};
        String[] k2 = {"Air", "Kopi", "Gula", "Garam", "Beras"}; 
        
        DeteksiBarangSama analisis = new DeteksiBarangSama(k1, k2);
        assertEquals(1, analisis.hitungBarangSama());
    }
}