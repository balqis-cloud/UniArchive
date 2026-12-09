import org.junit.Test;
import static org.junit.Assert.*;

public class PaymentSystemTest {
    Payment payQ = new QRISPayment(50000);
    Payment payD = new DebitCard(50000);

    @Test
    public void testCalculateAdminFee() {
        assertEquals(200, payQ.calculateAdminFee(), 0.1);
        assertEquals(1000, payD.calculateAdminFee(), 0.1);
    }

    @Test
    public void testGetAmount() {
        assertEquals(50000, payQ.getAmount(), 0.1);
        assertEquals(50000, payD.getAmount(), 0.1); 
    }

    @Test
    public void testGetStatus() {
        assertEquals("PENDING", payQ.getStatus());
        assertEquals("PENDING", payD.getStatus());
    }

    @Test
    public void testGetTotalBill() {
        assertEquals(50200, payQ.getTotalBill(), 0.1);
        assertEquals(51000, payD.getTotalBill(), 0.1);
    }

    @Test
    public void testPay() {
        payQ.pay();
        assertEquals("SUCCESS", payQ.getStatus());

        payD.pay();
        assertEquals("SUCCESS", payD.getStatus());
    }

    @Test
    public void testSetStatus() {
        payQ.setStatus("PENDING");
        assertEquals("PENDING", payQ.getStatus());

        payQ.setStatus("PENDING");
        assertEquals("PENDING", payD.getStatus());
    }

    @Test
    public void testRefund() {
        DebitCard debit = new DebitCard(50000);

        debit.pay();
        debit.refund();
        assertEquals("REFUNDED", debit.getStatus());

        debit.setStatus("PENDING");
        debit.refund();
        assertEquals("PENDING", debit.getStatus());

    }
}
