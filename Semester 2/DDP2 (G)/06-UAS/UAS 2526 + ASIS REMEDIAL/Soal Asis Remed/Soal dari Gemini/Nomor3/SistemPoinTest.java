import static org.junit.Assert.*;
import org.junit.Test;

public class SistemPoinTest {

    @Test
    public void testArrayNull() {
        SistemPoin sp = new SistemPoin(null, new String[]{"Sabun"});
        assertEquals(-1, sp.hitungTotalPoinPromo());
    }

    @Test
    public void testTidakDapatPoin() {
        String[] beli = {"Beras", "Gula", "Garam"};
        String[] promo = {"Minyak", "Kecap"};
        SistemPoin sp = new SistemPoin(beli, promo);
        assertEquals(0, sp.hitungTotalPoinPromo()); // 0 kecocokan * 10 poin
    }

    @Test
    public void testDapatPoinSesuai() {
        String[] beli = {"Sabun", "Sampo", "PastaGigi", "Sabun"}; 
        String[] promo = {"Sabun", "SikatGigi"};
        SistemPoin sp = new SistemPoin(beli, promo);
        // "Sabun" dibeli 2 kali, dan "Sabun" ada di promo -> 2 kecocokan * 10 = 20 poin
        assertEquals(20, sp.hitungTotalPoinPromo());
    }
}