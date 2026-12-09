import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class CardCollectionTest {
    CardCollection collection = new CardCollection("Draw Pile");

    Card spadesAce = new Card(1, 3);
    Card spades2 = new Card(2, 3);
    Card clubAce = new Card(1, 0);
    Card clubEight = new Card(8, 0);
    Card clubKing = new Card(13, 0);

    @Test
    public void toStringTest(){
        String stringRep = collection.toString();
        assertEquals("Draw Pile", stringRep.split(":")[0]);
        assertTrue(stringRep.startsWith("Draw"));
    }

    @Test
    public void lastCardTest(){
        collection.addCard(clubAce);
        collection.addCard(clubEight);

        assertEquals(8, collection.lastCard().getRank());
    }
    
}
