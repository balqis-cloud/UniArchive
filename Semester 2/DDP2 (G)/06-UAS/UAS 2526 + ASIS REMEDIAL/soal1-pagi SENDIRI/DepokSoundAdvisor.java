import java.util.Random;

public class DepokSoundAdvisor extends RecommendationSystem {

    public DepokSoundAdvisor(String username, int age, String favoriteMood) {
        super(username, age, favoriteMood);
    }

    @Override
    public String getRecommendation() {

        if (getRecommendationChoices().length < 3) {
            return "Mood not available.";
        }

        if (isKid() && (isSad() || isParty())) {
            return "Sad and party playlists are not suitable for kids.";
        } else if (isTeen() && isParty()) {
            return "Party playlists are not suitable for teens.";
        }

        Random random = new Random();

        int index = random.nextInt(3);
        
        String recommended = getRecommendationChoices()[index];

        return "Playlist for you: " + recommended;

    }
}