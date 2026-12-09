import org.junit.Test;
import static org.junit.Assert.*;

public class SavingsAccountTest {

    // Helper untuk membuat objek dengan nilai default sesuai soal
    private SavingsAccount createDefaultAccount() {
        return new SavingsAccount("Ari Wibowo", "SA001", 5000000.0, 0.05, 1000000.0);
    }

    @Test
    public void testConstructor() {
        SavingsAccount sa = new SavingsAccount("Budi", "SA002", 2000000.0, 0.1, 500000.0);
        assertEquals("Budi", sa.getName());
        assertEquals("SA002", sa.getNumber());
        assertEquals(2000000.0, sa.getBalance(), 0.0);
        assertEquals(0.1, sa.getInterestRate(), 0.0);
        assertEquals(500000.0, sa.getMinimumBalance(), 0.0);
    }

    @Test
    public void testProcessPaymentInsufficientBalance() {
        SavingsAccount sa = createDefaultAccount();
        double initialBalance = sa.getBalance();
        sa.processPayment(6000000.0);
        // Saldo tidak berubah karena pembayaran gagal
        assertEquals(initialBalance, sa.getBalance(), 0.0);
        assertEquals(5000000.0, sa.getBalance(), 0.0);
    }

    @Test
    public void testProcessPaymentSuccessfulButBelowMinimum() {
        SavingsAccount sa = createDefaultAccount();
        double initial = sa.getBalance();
        sa.processPayment(4500000.0);
        // Transaksi dikatakan berhasil tetapi saldo tidak dikurangi (tidak mencapai minimum)
        assertEquals(initial, sa.getBalance(), 0.0);
        assertEquals(5000000.0, sa.getBalance(), 0.0);
    }

    @Test
    public void testProcessPaymentSuccessful() {
        SavingsAccount sa = createDefaultAccount();
        sa.processPayment(2000000.0);
        assertEquals(3000000.0, sa.getBalance(), 0.0);
    }

    @Test
    public void testProcessPaymentExactMinimumBoundary() {
        // Buat akun dengan saldo 2.000.000 dan minimumBalance 1.000.000
        SavingsAccount sa = new SavingsAccount("Uji", "X", 2000000.0, 0.05, 1000000.0);
        // Pembayaran 1.000.000 -> saldo akhir 1.000.000 (tepat minimum, seharusnya berhasil)
        sa.processPayment(1000000.0);
        assertEquals(1000000.0, sa.getBalance(), 0.0);
    }

    @Test
    public void testAddInterest() {
        SavingsAccount sa = createDefaultAccount();
        // Lakukan pembayaran agar saldo menjadi 3.000.000 dahulu
        sa.processPayment(2000000.0); // saldo = 3.000.000
        // Bunga = (0.05/12)*3.000.000 = 12.500
        sa.addInterest();
        assertEquals(3012500.0, sa.getBalance(), 0.0);
    }

    @Test
    public void testAddInterestAfterMultiplePayments() {
        SavingsAccount sa = new SavingsAccount("Multi", "M", 10000000.0, 0.12, 500000.0);
        // Bayar 2x yang berhasil
        sa.processPayment(3000000.0); // saldo 7.000.000
        sa.processPayment(1000000.0); // saldo 6.000.000
        // Bunga = (0.12/12)*6.000.000 = 0.01 * 6.000.000 = 60.000
        sa.addInterest();
        assertEquals(6060000.0, sa.getBalance(), 0.0);
    }

    @Test
    public void testInheritanceOfAccountFields() {
        SavingsAccount sa = createDefaultAccount();
        // Memastikan getter dari Account mengembalikan nilai yang benar
        assertTrue(sa instanceof Account);
        assertEquals("Ari Wibowo", sa.getName());
        assertEquals("SA001", sa.getNumber());
    }

    @Test
    public void testProcessPaymentDoesNotGoNegative() {
        SavingsAccount sa = new SavingsAccount("Neg", "N", 500000.0, 0.05, 100000.0);
        double before = sa.getBalance();
        sa.processPayment(600000.0); // lebih besar dari saldo
        assertEquals(before, sa.getBalance(), 0.0);
    }

    // Inner class sementara untuk menguji konstruktor dua parameter milik Account
    private static class DummyAccount extends Account {
        public DummyAccount(String name, String number) {
            super(name, number);
        }

        // Karena abstrak, implementasi kosong sudah cukup untuk test konstruktor
        @Override
        public void processPayment(double amount) {
        }

        @Override
        public void displayInfo() {
        }
    }

    @Test
    public void testAccountConstructorTwoParams() {
        DummyAccount dummy = new DummyAccount("TestName", "ACC123");
        assertEquals("TestName", dummy.getName());
        assertEquals("ACC123", dummy.getNumber());
        // Konstruktor dua param tidak menginisialisasi balance, sehingga default 0.0
        assertEquals(0.0, dummy.getBalance(), 0.0);
    }
}