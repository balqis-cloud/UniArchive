// Kelas utama
public class BankSystem {
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount("Ari Wibowo", "SA001",
                5000000.0, 0.05, 1000000.0);
        s.displayInfo();
        System.out.println();

        s.processPayment(6000000);
        s.displayInfo();
        System.out.println();

        s.processPayment(4500000);
        s.displayInfo();
        System.out.println();

        s.processPayment(2000000);
        s.displayInfo();
        System.out.println();

        s.addInterest();
        s.displayInfo();
    }
}