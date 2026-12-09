import static org.junit.Assert.*;
import org.junit.Test;




public class DepokFlixAdvisorTest {


    @Test
    public void testKidsHorrorRestriction() {
        DepokFlixAdvisor advisor =
                new DepokFlixAdvisor("Budi", 10, "Horror");


        assertEquals(
                "Horror and thriller content are not suitable for kids.",
                advisor.getRecommendation()
        );
    }


    @Test
    public void testKidsThrillerRestriction() {
        DepokFlixAdvisor advisor =
                new DepokFlixAdvisor("Sinta", 12, "Thriller");


        assertEquals(
                "Horror and thriller content are not suitable for kids.",
                advisor.getRecommendation()
        );
    }


    @Test
    public void testTeenThrillerRestriction() {
        DepokFlixAdvisor advisor =
                new DepokFlixAdvisor("Rina", 16, "Thriller");


        assertEquals(
                "Thriller content is not suitable for teens.",
                advisor.getRecommendation()
        );
    }


    @Test
    public void testActionRecommendation() {
        DepokFlixAdvisor advisor =
                new DepokFlixAdvisor("Andi", 20, "Action");


        String result = advisor.getRecommendation();


        assertTrue(
                result.equals("Recommended for you: Terminator") ||
                result.equals("Recommended for you: Top Gun") ||
                result.equals("Recommended for you: The Raid")
        );
    }


    @Test
    public void testAnimeRecommendation() {
        DepokFlixAdvisor advisor =
                new DepokFlixAdvisor("Dina", 18, "Anime");


        String result = advisor.getRecommendation();


        assertTrue(
                result.equals("Recommended for you: Naruto") ||
                result.equals("Recommended for you: One Piece") ||
                result.equals("Recommended for you: Bleach")
        );
    }


    @Test
    public void testComedyRecommendation() {
        DepokFlixAdvisor advisor =
                new DepokFlixAdvisor("Fajar", 25, "Comedy");


        String result = advisor.getRecommendation();


        assertTrue(
                result.equals("Recommended for you: Borat") ||
                result.equals("Recommended for you: Monty Python") ||
                result.equals("Recommended for you: Superbad")
        );
    }


    @Test
    public  void testThrillerRecommendationAdult() {
        DepokFlixAdvisor advisor =
                new DepokFlixAdvisor("Kevin", 30, "Thriller");


        String result = advisor.getRecommendation();


        assertTrue(
                result.equals("Recommended for you: The Call") ||
                result.equals("Recommended for you: Scream") ||
                result.equals("Recommended for you: Memento")
        );
    }


    @Test
    public void testHorrorRecommendationAdult() {
        DepokFlixAdvisor advisor =
                new DepokFlixAdvisor("Nina", 28, "Horror");


        String result = advisor.getRecommendation();


        assertTrue(
                result.equals("Recommended for you: The Ring") ||
                result.equals("Recommended for you: Insidious") ||
                result.equals("Recommended for you: Martyrs")
        );
    }


    @Test
    public void testInvalidGenre() {
        DepokFlixAdvisor advisor =
                new DepokFlixAdvisor("Rudi", 22, "SciFi");


        assertEquals(
                "Genre not available.",
                advisor.getRecommendation()
        );
    }


    @Test
    public void testBoundaryAge12() {
        DepokFlixAdvisor advisor =
                new DepokFlixAdvisor("Beni", 12, "Action");


        String result = advisor.getRecommendation();


        assertTrue(result.startsWith("Recommended for you:"));
    }


    @Test
    public void testBoundaryAge13() {
        DepokFlixAdvisor advisor =
                new DepokFlixAdvisor("Caca", 13, "Anime");


        String result = advisor.getRecommendation();


        assertTrue(result.startsWith("Recommended for you:"));
    }


    @Test
    public void testBoundaryAge18() {
        DepokFlixAdvisor advisor =
                new DepokFlixAdvisor("Tono", 18, "Comedy");


        String result = advisor.getRecommendation();


        assertTrue(result.startsWith("Recommended for you:"));
    }
}
