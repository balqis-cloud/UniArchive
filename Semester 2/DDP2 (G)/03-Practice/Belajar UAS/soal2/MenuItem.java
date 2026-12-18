/**
* Kelas untuk Menu pada Le Soleil
* Silahkan tambahkan atribut dan method yang menurut Anda sesuai
* Notes : 
* 1. Anda dapat membuat subclass-subclass dari kelas ini
* 2. Anda dapat menjadikan kelas ini abstract class jika dibutuhkan
* 3. Anda dapat menjadikan method-method yang disediakan menjadi abstract method jika dibutuhkan
* 4. Anda dapat menjadikan kelas ini sebagai interface jika dibutuhkan
*/
public abstract class MenuItem {
    String name;
    double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

	public abstract String getInfoDetail();

    public abstract String getInfoConcise();

    public abstract String getOrderMessage();

    public abstract double getHargaIDR();

    public abstract double getPoinModifier();
}