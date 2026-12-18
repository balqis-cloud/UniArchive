import static org.junit.Assert.*;

import org.junit.Test;

public class MakaraPromoTest {

    @Test
    public void testNewbieMakananRestriction() {
        MakaraPromo advisor = new MakaraPromo("Joko", "Newbie", "Makanan");
        assertEquals(
            "Promo Makanan dan Dessert belum tersedia untuk tingkat Newbie.",
            advisor.getPromo()
        );
    }

    @Test
    public void testNewbieDessertRestriction() {
        MakaraPromo advisor = new MakaraPromo("Ayu", "Newbie", "Dessert");
        assertEquals(
            "Promo Makanan dan Dessert belum tersedia untuk tingkat Newbie.",
            advisor.getPromo()
        );
    }

    @Test
    public void testMemberDessertRestriction() {
        MakaraPromo advisor = new MakaraPromo("Bima", "Member", "Dessert");
        assertEquals(
            "Promo Dessert khusus untuk pelanggan VIP.",
            advisor.getPromo()
        );
    }

    @Test
    public void testKopiPromo() {
        MakaraPromo advisor = new MakaraPromo("Siti", "VIP", "Kopi");
        String result = advisor.getPromo();
        assertTrue(
            result.equals("Today's Promo: Diskon 10% Kopi Susu") ||
            result.equals("Today's Promo: Gratis Espresso Shot") ||
            result.equals("Today's Promo: Kopi Beli 1 Gratis 1")
        );
    }

    @Test
    public void testDessertPromoVIP() {
        MakaraPromo advisor = new MakaraPromo("Reza", "VIP", "Dessert");
        String result = advisor.getPromo();
        assertTrue(
            result.equals("Today's Promo: Diskon Brownies") ||
            result.equals("Today's Promo: Gratis Waffle") ||
            result.equals("Today's Promo: Ekstra Scoop Es Krim")
        );
    }

    @Test
    public void testInvalidCategory() {
        MakaraPromo advisor = new MakaraPromo("Tari", "Member", "Seafood");
        assertEquals(
            "Kategori menu tidak dikenali.",
            advisor.getPromo()
        );
    }

    @Test
    public void testBoundarySubscribed4() {
        MakaraPromo advisor = new MakaraPromo("Eko", "VIP", "Makanan");
        String result = advisor.getPromo();
        assertTrue(result.startsWith("Today's Promo:"));
    }
}