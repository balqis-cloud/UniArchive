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

    @Override
    public String getInfoDetail() {
        return name + 
                "\npenyanyi : " + artist + 
                "\nalbum : " + album + 
                "\nharga : " + price + " MeidoPointo";
    }


    @Override
    public String getOrderMessage() {
        return "Anda memutar lagu " + name +
                "\nAnda mengeluarkan MeidoPointo sebesar " + price + " Meidopointo";
    }

    @Override
    public double getHargaIDR() {
        return 0;
    }
    
    @Override
    public double getPoinModifier() {
        return -price;
    }
}