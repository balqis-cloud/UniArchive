import java.util.Random;

public class DepokFlixAdvisor extends RecommendationSystem {
    public DepokFlixAdvisor(String username, int age, String favoriteGenre) {
        super(username, age, favoriteGenre);
    }

    @Override
    public String getRecommendation() {
        if (recommendationChoices().length < 3) {
            return "Genre not available.";
        }

        if (isKid() && (isHorror() || isThriller())) {
            return "Horror and thriller content are not suitable for kids.";
        } 
        else if (isTeen() && isThriller()) {
            return "Thriller content is not suitable for teens.";
        }

        Random random = new Random();
        int index = random.nextInt(3);

        return "Recommended for you: " + recommendationChoices()[index];
    }
}
