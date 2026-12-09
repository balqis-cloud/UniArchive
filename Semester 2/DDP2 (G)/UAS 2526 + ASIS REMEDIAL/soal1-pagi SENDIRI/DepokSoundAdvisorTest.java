import static org.junit.Assert.*;
import org.junit.Test;
public class DepokSoundAdvisorTest {


    @Test
    public void testKidsSadRestriction() {
        DepokSoundAdvisor advisor =
                new DepokSoundAdvisor("Budi", 10, "Sad");


        assertEquals(
                "Sad and party playlists are not suitable for kids.",
                advisor.getRecommendation()
        );
    }


    @Test
    public void testKidsPartyRestriction() {
        DepokSoundAdvisor advisor =
                new DepokSoundAdvisor("Sinta", 12, "Party");


        assertEquals(
                "Sad and party playlists are not suitable for kids.",
                advisor.getRecommendation()
        );
    }


    @Test
    public void testTeenPartyRestriction() {
        DepokSoundAdvisor advisor =
                new DepokSoundAdvisor("Rina", 16, "Party");


        assertEquals(
                "Party playlists are not suitable for teens.",
                advisor.getRecommendation()
        );
    }


    @Test
    public void testHappyPlaylist() {
        DepokSoundAdvisor advisor =
                new DepokSoundAdvisor("Ellena", 20, "Happy");


        String result = advisor.getRecommendation();


        assertTrue(
                result.equals("Playlist for you: Good Vibes") ||
                result.equals("Playlist for you: Summer Hits") ||
                result.equals("Playlist for you: Happy Beats")
        );
    }


    @Test
    public void testChillPlaylist() {
        DepokSoundAdvisor advisor =
                new DepokSoundAdvisor("Dina", 18, "Chill");


        String result = advisor.getRecommendation();


        assertTrue(
                result.equals("Playlist for you: Late Night Coffee") ||
                result.equals("Playlist for you: LoFi Relax") ||
                result.equals("Playlist for you: Calm Evening")
        );
    }


    @Test
    public void testWorkoutPlaylist() {
        DepokSoundAdvisor advisor =
                new DepokSoundAdvisor("Fajar", 25, "Workout");


        String result = advisor.getRecommendation();


        assertTrue(
                result.equals("Playlist for you: Beast Mode") ||
                result.equals("Playlist for you: Energy Boost") ||
                result.equals("Playlist for you: Run Faster")
        );
    }


    @Test
    public void testSadPlaylistAdult() {
        DepokSoundAdvisor advisor =
                new DepokSoundAdvisor("Nina", 30, "Sad");


        String result = advisor.getRecommendation();


        assertTrue(
                result.equals("Playlist for you: Broken Hearts") ||
                result.equals("Playlist for you: Rainy Days") ||
                result.equals("Playlist for you: Lonely Nights")
        );
    }


    @Test
    public void testPartyPlaylistAdult() {
        DepokSoundAdvisor advisor =
                new DepokSoundAdvisor("Kevin", 21, "Party");


        String result = advisor.getRecommendation();


        assertTrue(
                result.equals("Playlist for you: Dance Floor") ||
                result.equals("Playlist for you: Ampun DJ") ||
                result.equals("Playlist for you: Weekend Party")
        );
    }


    @Test
    public void testInvalidMood() {
        DepokSoundAdvisor advisor =
                new DepokSoundAdvisor("Rudi", 22, "Classical");


        assertEquals(
                "Mood not available.",
                advisor.getRecommendation()
        );
    }


    @Test
    public void testBoundaryAge12() {
        DepokSoundAdvisor advisor =
                new DepokSoundAdvisor("Beni", 12, "Happy");


        String result = advisor.getRecommendation();


        assertTrue(result.startsWith("Playlist for you:"));
    }


    @Test
    public void testBoundaryAge13() {
        DepokSoundAdvisor advisor =
                new DepokSoundAdvisor("Caca", 13, "Happy");


        String result = advisor.getRecommendation();


        assertTrue(result.startsWith("Playlist for you:"));
    }


    @Test
    public void testBoundaryAge18() {
        DepokSoundAdvisor advisor =
                new DepokSoundAdvisor("Tono", 18, "Happy");


        String result = advisor.getRecommendation();


        assertTrue(result.startsWith("Playlist for you:"));
    }
}
