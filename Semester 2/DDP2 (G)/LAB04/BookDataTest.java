// BookDataTest.java
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

public class BookDataTest {
    private BookData book;
    
    @Before
    public void setUp() {
        book = new BookData("Test Book", 5, "Fantasy", "Adventure", "Fiction", "Mystery");
    }
    
    @Test
    public void testConstructorAndGetters() {
        assertEquals("Test Book", book.getNamaBuku());
        assertEquals(5, book.getStok());
        assertArrayEquals(new String[]{"Fantasy", "Adventure", "Fiction", "Mystery"}, book.getGenre());
    }
    
    @Test
    public void testCekKetersediaan_WithStock() {
        assertEquals("tersedia", book.cekKetersediaan());
    }
    
    @Test
    public void testCekKetersediaan_WithoutStock() {
        BookData emptyBook = new BookData("Empty Book", 0, "Genre");
        assertEquals("tidak tersedia", emptyBook.cekKetersediaan());
    }
    
    @Test
    public void testCariGenre_PrivateMethod() {
        // Testing through pinjamBuku method
        assertEquals("Peminjaman sukses!", book.pinjamBuku("Fantasy", "Romance"));
        assertEquals(4, book.getStok()); // Stok berkurang karena sukses
    }
    
    @Test
    public void testPinjamBuku_Success() {
        String result = book.pinjamBuku("Fantasy", "Adventure");
        assertEquals("Peminjaman sukses!", result);
        assertEquals(4, book.getStok());
    }
    
    @Test
    public void testPinjamBuku_Fail_GenreNotMatch() {
        String result = book.pinjamBuku("Horror", "Romance");
        assertTrue(result.contains("Peminjaman gagal"));
        assertEquals(5, book.getStok()); // Stok tidak berubah
    }
    
    @Test
    public void testPinjamBuku_Fail_NoStock() {
        // Pinjam sampai stok habis
        for (int i = 0; i < 5; i++) {
            book.pinjamBuku("Fantasy", "Adventure");
        }
        
        String result = book.pinjamBuku("Fantasy", "Adventure");
        assertTrue(result.contains("Peminjaman gagal"));
        assertEquals(0, book.getStok());
    }
    
    @Test
    public void testPinjamBuku_MultipleMatches() {
        // Buku dengan genre Fantasy, Adventure, Fiction, Mystery
        String result = book.pinjamBuku("Fiction", "Mystery");
        assertEquals("Peminjaman sukses!", result);
        assertEquals(4, book.getStok());
    }
    
    @Test
    public void testPinjamBuku_WithOneGenreMatch() {
        String result = book.pinjamBuku("Fantasy", "Romance");
        assertEquals("Peminjaman sukses!", result);
        assertEquals(4, book.getStok());
    }
    
    @Test
    public void testMultipleBorrowOperations() {
        // Test sequence of borrow operations
        assertEquals(5, book.getStok());
        
        // Successful borrow
        assertEquals("Peminjaman sukses!", book.pinjamBuku("Fantasy", "Adventure"));
        assertEquals(4, book.getStok());
        
        // Failed borrow (genre not match)
        assertTrue(book.pinjamBuku("Horror", "Sci-Fi").contains("Peminjaman gagal"));
        assertEquals(4, book.getStok());
        
        // Successful borrow again
        assertEquals("Peminjaman sukses!", book.pinjamBuku("Mystery", "Thriller"));
        assertEquals(3, book.getStok());
    }
    
    @Test
    public void testCekKetersediaanAfterBorrow() {
        assertEquals("tersedia", book.cekKetersediaan());
        
        // Borrow until stock becomes 0
        for (int i = 0; i < 5; i++) {
            book.pinjamBuku("Fantasy", "Adventure");
        }
        
        assertEquals("tidak tersedia", book.cekKetersediaan());
    }
}