import static org.junit.Assert.*;
import org.junit.Test;

public class BookCollectionTest {

    @Test
    public void testTitle() {
        Book book = new Book("Laut Bercerita", "Political Drama", 100);

        assertEquals("Laut Bercerita", book.getTitle());
    }

    @Test
    public void testToString() {
        Book book = new Book("Laut Bercerita", "Political Drama", 100);

        assertEquals("Laut Bercerita - Political Drama - 100", book.toString());
    }

    @Test
    public void testAddBookAndSize() {
        BookCollection shelf = new BookCollection("Shelf A", 3);

        shelf.addBook(new Book("Clean Code", "Programming", 450));
        shelf.addBook(new Book("Harry Potter", "Fantasy", 300));

        assertEquals(2, shelf.size());
    }

    @Test
    public void testAddBookUntilFull() {
        BookCollection shelf = new BookCollection("Shelf A", 2);

        shelf.addBook(new Book("A", "X", 100));
        shelf.addBook(new Book("B", "Y", 200));
        shelf.addBook(new Book("C", "Z", 300)); // harus diabaikan

        assertEquals(2, shelf.size());
        assertEquals(300, shelf.totalPages());
        assertEquals(1, shelf.countCategory("X"));
        assertEquals(1, shelf.countCategory("Y"));
        assertEquals(0, shelf.countCategory("Z"));
    }

    @Test
    public void testTotalPages() {
        BookCollection shelf = new BookCollection("Shelf A", 5);

        shelf.addBook(new Book("Clean Code", "Programming", 450));
        shelf.addBook(new Book("Harry Potter", "Fantasy", 300));
        shelf.addBook(new Book("Effective Java", "Programming", 400));

        assertEquals(1150, shelf.totalPages());
    }

    @Test
    public void testTotalPagesEmpty() {
        BookCollection shelf = new BookCollection("Shelf A", 5);
        assertEquals(0, shelf.totalPages());
    }

    @Test
    public void testCountCategory() {
        BookCollection shelf = new BookCollection("Shelf A", 5);

        shelf.addBook(new Book("Clean Code", "Programming", 450));
        shelf.addBook(new Book("Harry Potter", "Fantasy", 300));
        shelf.addBook(new Book("Effective Java", "Programming", 400));
        shelf.addBook(new Book("The Hobbit", "Fantasy", 250));

        assertEquals(2, shelf.countCategory("Programming"));
        assertEquals(2, shelf.countCategory("Fantasy"));
        assertEquals(0, shelf.countCategory("History"));
    }
}
