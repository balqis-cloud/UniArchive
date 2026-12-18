import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;

public class RegularTicketTest {
    RegularTicket ticketGacor;
    RegularTicket ticketBiasa;

    @Before
    public void init() {
        ticketGacor = new RegularTicket("Taken", 25000, "E-5", 9000);
        ticketBiasa = new RegularTicket("Mission Impossible", 25000, "F-5", 3000);
    }

    @Test
    public void getServiceTest() {
        assertEquals(9000, ticketGacor.getServiceFee(), 0.1);
        assertEquals(3000, ticketBiasa.getServiceFee(), 0.1);
    }

    @Test
    public void NiceSeatTest() {
        assertTrue(ticketGacor.isNiceSeat());
        assertFalse(ticketBiasa.isNiceSeat());

        RegularTicket ticket0 = new RegularTicket("Taken", 25000, "A-5", 9000);
        assertTrue(ticket0.isNiceSeat());

        RegularTicket ticket1 = new RegularTicket("Taken", 25000, "A-6", 9000);
        assertTrue(ticket1.isNiceSeat());

        RegularTicket ticket2 = new RegularTicket("Taken", 25000, "A-7", 9000);
        assertTrue(ticket2.isNiceSeat());

        RegularTicket ticket3 = new RegularTicket("Taken", 25000, "A-8", 9000);
        assertTrue(ticket3.isNiceSeat());

        RegularTicket ticket4 = new RegularTicket("Taken", 25000, "B-9", 9000);
        assertTrue(ticket4.isNiceSeat());

        RegularTicket ticket5 = new RegularTicket("Taken", 25000, "C-10", 9000);
        assertTrue(ticket5.isNiceSeat());

        RegularTicket ticket6 = new RegularTicket("Taken", 25000, "D-7", 9000);
        assertTrue(ticket6.isNiceSeat());

        RegularTicket ticket7 = new RegularTicket("Taken", 25000, "D-10", 9000);
        assertTrue(ticket7.isNiceSeat());

        RegularTicket ticket8 = new RegularTicket("Taken", 25000, "A-10", 9000);
        assertTrue(ticket8.isNiceSeat());
    }

    @Test
    public void testFinalPrice() {
        assertEquals(36500, ticketGacor.getFinalPrice(), 0.1);
        assertEquals(28000, ticketBiasa.getFinalPrice(), 0.1);
    }

    @Test 
    public void testType() {
        assertEquals("regular", ticketGacor.ticketType());
        assertEquals("regular", ticketBiasa.ticketType());
    }
}
