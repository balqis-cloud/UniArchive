import static org.junit.Assert.*;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class PromoGenericsTest {

    @Test
    public void testPromoHistoryGenerics() {
        PromoHistory<MakaraPromo> history = new PromoHistory<>();
        MakaraPromo promo1 = new MakaraPromo("Budi", "VIP", "Kopi");
        MakaraPromo promo2 = new MakaraPromo("Siti", "Newbie", "Camilan");
        
        // Memastikan history diinisialisasi kosong (null saat diminta getLastPromo)
        assertNull(history.getLastPromo());

        history.addPromo(promo1);
        history.addPromo(promo2);

        // Memastikan tipe T terjaga dan method bekerja
        assertEquals("Siti", history.getLastPromo().username);
        assertEquals("Newbie", history.getLastPromo().membershipCategory);
    }

    @Test
    public void testWildcardUtilCount() {
        List<MakaraPromo> listPromo = new ArrayList<>();
        listPromo.add(new MakaraPromo("Budi", "VIP", "Kopi"));
        listPromo.add(new MakaraPromo("Budi", "Member", "Dessert"));
        listPromo.add(new MakaraPromo("Ayu", "VIP", "Makanan"));

        // Wildcard method harus bisa menerima List<MakaraPromo>
        int countBudi = PromoUtil.countPromosByUsername(listPromo, "Budi");
        assertEquals(2, countBudi);

        int countAyu = PromoUtil.countPromosByUsername(listPromo, "Ayu");
        assertEquals(1, countAyu);
        
        int countJoko = PromoUtil.countPromosByUsername(listPromo, "Joko");
        assertEquals(0, countJoko);
    }
}