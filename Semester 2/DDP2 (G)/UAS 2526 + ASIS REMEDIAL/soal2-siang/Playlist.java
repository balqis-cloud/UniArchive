public class Playlist {

    private String playlistName;
    private Song[] songs;
    private int size;

    public Playlist(String playlistName, int capacity) {
        this.playlistName = playlistName;
        songs = new Song[capacity];
        size = 0;
    }

    // Menambahkan lagu ke playlist
    public void addSong(Song song) {
        if (size < songs.length) {
            songs[size] = song;
            size++;
        }
    }

    // Menghitung total durasi seluruh lagu
    public int totalDuration() {
        int totalDuration = 0;

        for (int i = 0; i < size; i++) {
            totalDuration += songs[i].getDuration();    
        }

        return totalDuration;
    }

    // Menghitung jumlah lagu dari artist tertentu
    public int countArtist(String artist) {
        int count = 0;

        for (int i = 0; i < size; i++) {
            if (songs[i].getArtist().equals(artist)) {
                count++;
            }
        }

        return count;
    }

    public int size() {
        return size;
    }
}
