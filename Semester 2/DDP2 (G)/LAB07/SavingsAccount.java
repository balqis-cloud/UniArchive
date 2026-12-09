// Class SavingsAccount
class SavingsAccount extends Account {
    private double interestRate;
    private double minimumBalance;

    public SavingsAccount(String name, String number, double balance,
                          double interestRate, double minimumBalance) {
        super(name, number, balance);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
        System.out.println("a saving account is created");
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getMinimumBalance() {
        return minimumBalance;
    }

    @Override
    public void processPayment(double amount) {
        double currentBalance = getBalance();
        if (amount > currentBalance) {
            System.out.println("transaction payment of " + amount +
                    " is failed. the balance is not sufficient");
        } else if (currentBalance - amount < minimumBalance) {
            // Transaksi dianggap "berhasil" namun saldo tidak berubah
            System.out.println("transaction payment of " + amount +
                    " is successful. the minimum balance is not achieved");
        } else {
            setBalance(currentBalance - amount);
            System.out.println("transaction payment of " + amount +
                    " is successful");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("acc name: " + getName() +
                ", acc number: " + getNumber() +
                ", balance: " + getBalance());
    }

    public void addInterest() {
        double currentBalance = getBalance();
        double interest = (interestRate / 12) * currentBalance;
        setBalance(currentBalance + interest);
        System.out.println("The interest of " + interest + " is added");
    }
}