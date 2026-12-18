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
}