// LibrarySystem.java (Main class untuk menjalankan program)
public class LibrarySystem {
    public static void main(String[] args) {
        BookData book = new BookData(
            "Harry Potter",
            3,
            "Fantasy",
            "Adventure",
            "Fiction"
        );
        
        System.out.println("Selamat datang di Perpustakaan Fasilkom UI");
        System.out.println("==================================");
        System.out.println("Buku " + book.cekKetersediaan());
        System.out.println("Stok buku: " + book.getStok());
        
        System.out.println(book.pinjamBuku("Horror", "Mystery"));
        System.out.println(book.pinjamBuku("Science", "History"));
        System.out.println(book.pinjamBuku("Fantasy", "Adventure"));
        
        // Menampilkan stok setelah peminjaman
        System.out.println("\nSisa stok: " + book.getStok());
        System.out.println("Status buku: " + book.cekKetersediaan());
    }
}