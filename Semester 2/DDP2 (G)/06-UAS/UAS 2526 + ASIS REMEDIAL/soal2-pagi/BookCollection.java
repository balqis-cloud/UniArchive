public class BookCollection {

    private String collectionName;
    private Book[] books;
    private int size;

    public BookCollection(String collectionName, int capacity) {
        this.collectionName = collectionName;
        books = new Book[capacity];
        size = 0;
    }

    // Menambahkan buku ke collection
    public void addBook(Book book) {
        if (size < books.length) {
            books[size] = book;
            size++;
        }
    }

    // Menghitung total halaman seluruh buku
    public int totalPages() {
        int totalPages = 0;

        for (int i = 0; i < size; i++) {
            totalPages += books[i].getPages();
        }

        return totalPages;
    }

    // Menghitung jumlah buku berdasarkan kategori tertentu
    public int countCategory(String category) {
        int count = 0;

        for (int i = 0; i < size; i++) {
            if (books[i].getCategory().equals(category)) {
                count++;
            }
        }

        return count;
    }

    public int size() {
        return size;
    }
}
