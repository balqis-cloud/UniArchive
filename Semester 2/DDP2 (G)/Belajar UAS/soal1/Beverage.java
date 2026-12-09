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
}
