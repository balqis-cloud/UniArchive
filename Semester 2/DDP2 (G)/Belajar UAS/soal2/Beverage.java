public class Beverage extends MenuItem {
    String description;
    double meidoPointBonus;

    public Beverage(String name, double price, String description, double meidoPointBonus) {
        super(name, price);
        this.description = description;
        this.meidoPointBonus = meidoPointBonus;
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
                "\nbonus : " + meidoPointBonus + " MeidoPointo";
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