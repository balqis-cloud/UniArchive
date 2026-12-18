import static org.junit.Assert.*;

import org.junit.Test;

public class MakaraPromoExceptionTest {

    @Test
    public void testValidCategoryDoesNotThrow() {
        MakaraPromo advisor = new MakaraPromo("Andi", "Member", "Kopi");
        
        // Memastikan tidak ada exception yang terlempar untuk kategori yang valid
            String result = "";
            try {
                result = advisor.getPromoStrict();
            } catch (InvalidMenuCategoryException e) {
                fail("Exception should not have been thrown");
            }
            assertTrue(result.startsWith("Today's Promo:"));
    }

    @Test
    public void testInvalidCategoryThrowsException() {
        MakaraPromo advisor = new MakaraPromo("Budi", "Newbie", "Seafood");
        
        // Memastikan exception terlempar
        InvalidMenuCategoryException exception = assertThrows(
            InvalidMenuCategoryException.class, 
            () -> {
                advisor.getPromoStrict();
            }
        );
        
        // Memastikan pesan error sesuai dengan format yang diminta
        assertEquals("Kategori menu Seafood tidak valid!", exception.getMessage());
    }

    @Test
    public void testAnotherInvalidCategoryThrowsException() {
        MakaraPromo advisor = new MakaraPromo("Siti", "VIP", "Minuman Dingin");
        
        InvalidMenuCategoryException exception = assertThrows(
            InvalidMenuCategoryException.class, 
            () -> {
                advisor.getPromoStrict();
            }
        );
        
        assertEquals("Kategori menu Minuman Dingin tidak valid!", exception.getMessage());
    }
}