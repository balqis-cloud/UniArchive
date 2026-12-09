import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class CardTest {
    Card spadesAce = new Card(1, 3);
    Card spades2 = new Card(2, 3);
    Card clubAce = new Card(1, 0);
    Card clubEight = new Card(8, 0);
    Card clubKing = new Card(13, 0);

    @Test
    public void compareToMoreRankTest(){
        assertEquals(1,clubKing.compareTo(clubEight));
    }

    @Test
    public void compareToMoreSuitTest(){
        assertEquals(1,spadesAce.compareTo(clubAce));
    }

    @Test
    public void compareToLessSuitTest(){
        assertEquals(-1,clubAce.compareTo(spadesAce));
    }

    @Test
    public void compareToLessRankTest(){
        assertEquals(-1,clubEight.compareTo(clubKing));
    }

    @Test
    public void compareToEqualsTest(){
        assertEquals(0,clubEight.compareTo(clubEight));
    }

    @Test
    public void equalsTest(){
        assertTrue(clubEight.equals(clubEight));
    }

    @Test
    public void notEqualsRankTest(){
        assertFalse(clubEight.equals(clubAce));
    }

    @Test
    public void notEqualsSuitTest(){
        assertFalse(spadesAce.equals(clubAce));
    }

    @Test
    public void positionTest(){
        assertEquals(0, clubAce.position());
    }
}

