public class Food extends MenuItem {
    String description;
    double meidoPointBonus;

    public Food(String name, double price, String description) {
        super(name, price);
        this.description = description;
        meidoPointBonus = 0.15 * price;
    }

    @Override
    public String getInfoConcise() {
        return name + " | Harga : " + price + " IDR | Bonus : " + meidoPointBonus + " MeidoPointo";
    }

    @Override
    public String getInfoDetail() {
        return name + 
                "\n" + description + 
                "\nharga : " + price + " IDR" + 
                "\nbonus : " + meidoPointBonus + " MeidoPointo (15% dari harga makanan)";
    }

    @Override
    public String getOrderMessage() {
        return "Anda memesan " + name + " seharga " + price + " IDR" +
                "\nAnda mendapatkan bonus sebesar " + meidoPointBonus + " Meidopointo";
    }

    @Override
    public double getHargaIDR() {
        return price;
    }
    
    @Override
    public double getPoinModifier() {
        return meidoPointBonus;
    }
}