// BookData.java
public class BookData {
    // Class variables sesuai class diagram
    private String namaBuku;
    private int stokBuku;
    private String[] genre;
    
    // Constructor
    public BookData(String namaBuku, int stokBuku, String... genre) {
        this.namaBuku = namaBuku;
        this.stokBuku = stokBuku;
        this.genre = genre;
    }
    
    // Getter methods
    public String getNamaBuku() {
        return namaBuku;
    }
    
    public int getStok() {
        return stokBuku;
    }
    
    public String[] getGenre() {
        return genre;
    }
    
    // Method cekKetersediaan
    public String cekKetersediaan() {
        if (stokBuku > 0) {
            return "tersedia";
        } else {
            return "tidak tersedia";
        }
    }
    
    // Method cariGenre dengan rekursif
    private int cariGenre(int index, String genre1, String genre2) {
        // Base case: jika index sudah mencapai akhir array
        if (index >= genre.length) {
            return 0;
        }
        
        // Cek apakah genre saat ini cocok dengan genre1 atau genre2
        int count = 0;
        if (genre[index].equals(genre1) || genre[index].equals(genre2)) {
            count = 1;
        }
        
        // Rekursif untuk elemen berikutnya
        return count + cariGenre(index + 1, genre1, genre2);
    }
    
    // Method pinjamBuku
    public String pinjamBuku(String Genre1, String Genre2) {
        int genreMatch = cariGenre(0, Genre1, Genre2);
        
        if (stokBuku > 0 && genreMatch > 0) {
            stokBuku--;
            return "Peminjaman sukses!";
        } else {
            if (stokBuku <= 0) {
                return "Peminjaman gagal! (Stok habis)";
            } else {
                return "Peminjaman gagal! (Genre tidak sesuai)";
            }
        }
    }
}