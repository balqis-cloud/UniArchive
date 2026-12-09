import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;

public class TicketTest {
    Ticket ticket0;
    Ticket ticket1;

    @Before
    public void init() {
        ticket0 = new VIPTicket("Taken", 25000, "E-5", 0.2);
        ticket1 = new VIPTicket("Mission Impossible", 25000, "F-5", 0.3);
    }

    @Test
    public void testMovieName() {
        assertEquals("Taken", ticket0.getMovieName());
        assertEquals("Mission Impossible", ticket1.getMovieName());
    }

    @Test
    public void testBasePrice() {
        assertEquals(25000, ticket0.getBasePrice(), 0.1);
        assertEquals(25000, ticket1.getBasePrice(), 0.1);
    }

    @Test
    public void testSeat() {
        assertEquals("E-5", ticket0.seatNumber());
        assertEquals("F-5", ticket1.seatNumber());
    }
}
