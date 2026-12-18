import static org.junit.Assert.*;
import org.junit.Test;


public class PlaylistTest {

    @Test
    public void testTitle() {
        Song song = new Song("Kaun Hai Ajnabi", "Aditi Singh Sharma, KK", 240);

        assertEquals("Kaun Hai Ajnabi", song.getTitle());
    }

    @Test
    public void testToString() {
        Song song = new Song("Kaun Hai Ajnabi", "Aditi Singh Sharma, KK", 240);

        assertEquals("Kaun Hai Ajnabi - Aditi Singh Sharma, KK - 240", song.toString());
    }

    @Test
    public void testAddSongAndSize() {
        Playlist playlist = new Playlist("Morning Mix", 3);

        playlist.addSong(new Song("Golden Hour", "JVKE", 180));
        playlist.addSong(new Song("Anti-Hero", "Taylor Swift", 200));

        assertEquals(2, playlist.size());
    }

    @Test
    public void testAddSongUntilFull() {
        Playlist playlist = new Playlist("Morning Mix", 2);

        playlist.addSong(new Song("A", "X", 100));
        playlist.addSong(new Song("B", "Y", 200));
        playlist.addSong(new Song("C", "Z", 300)); // harus diabaikan

        assertEquals(2, playlist.size());
        assertEquals(300, playlist.totalDuration());
        assertEquals(1, playlist.countArtist("X"));
        assertEquals(1, playlist.countArtist("Y"));
        assertEquals(0, playlist.countArtist("Z"));
    }

    @Test
    public void testTotalDuration() {
        Playlist playlist = new Playlist("Morning Mix", 5);

        playlist.addSong(new Song("Golden Hour", "JVKE", 180));
        playlist.addSong(new Song("Anti-Hero", "Taylor Swift", 200));
        playlist.addSong(new Song("Lover", "Taylor Swift", 220));

        assertEquals(600, playlist.totalDuration());
    }

    @Test
    public void testTotalDurationEmpty() {
        Playlist playlist = new Playlist("Morning Mix", 5);
        assertEquals(0, playlist.totalDuration());
    }

    @Test
    public void testCountArtist() {
        Playlist playlist = new Playlist("Morning Mix", 5);

        playlist.addSong(new Song("Golden Hour", "JVKE", 180));
        playlist.addSong(new Song("Anti-Hero", "Taylor Swift", 200));
        playlist.addSong(new Song("Lover", "Taylor Swift", 220));
        playlist.addSong(new Song("Someone Like You", "Adele", 240));

        assertEquals(2, playlist.countArtist("Taylor Swift"));
        assertEquals(1, playlist.countArtist("JVKE"));
        assertEquals(1, playlist.countArtist("Adele"));
        assertEquals(0, playlist.countArtist("Olivia Rodrigo"));
    }
}
