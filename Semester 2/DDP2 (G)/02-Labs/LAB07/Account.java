// Abstract class Account
abstract class Account implements Payable {
    private String name;
    private String number;
    private double balance;

    public Account(String name, String number) {
        this.name = name;
        this.number = number;
        // balance default 0.0
    }

    public Account(String name, String number, double balance) {
        this.name = name;
        this.number = number;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }

    public double getBalance() {
        return balance;
    }

    // Setter dengan akses protected agar subclass bisa mengubah saldo
    protected void setBalance(double balance) {
        this.balance = balance;
    }

    // Metode abstrak yang akan dioverride
    public abstract void displayInfo();
}
