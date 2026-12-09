public class Song extends MenuItem {
    String artist;
    String album;

    public Song(String name, double price, String artist, String album) {
        super(name, price);
        this.artist = artist;
        this.album = album;
    }

    @Override
    public String getInfoConcise() {
        return name + " | Harga : " + price + " MeidoPointo";
    }
}
