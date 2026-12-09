import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;

public class VIPTicketTest {
    VIPTicket ticket0;
    VIPTicket ticket1;

    @Before
    public void init() {
        ticket0 = new VIPTicket("Taken", 25000, "E-5", 0.2);
        ticket1 = new VIPTicket("Mission Impossible", 25000, "F-5", 0.3);
    }

    @Test
    public void testGetDiscount() {
        assertEquals(5000, ticket0.getDiscount(), 0.1);
        assertEquals(7500, ticket1.getDiscount(), 0.1);
    }

    @Test
    public void testFinalPrice() {
        assertEquals(20000, ticket0.getFinalPrice(), 0.1);
        assertEquals(17500, ticket1.getFinalPrice(), 0.1);
    }

    @Test 
    public void testType() {
        assertEquals("VIP", ticket0.ticketType());
        assertEquals("VIP", ticket1.ticketType());
    }
}
