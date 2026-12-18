import java.util.Random;

public class DepokSoundAdvisor extends RecommendationSystem {
    Random random = new Random();

    public DepokSoundAdvisor(String username, int age, String favoriteMood) {
        super(username, age, favoriteMood);
    }

    @Override
    public String getRecommendation() {

        if (getPilihanRekomendasi().length < 3) {
            return "Mood not available.";
        }

        if (isKid() && (favSad() || favParty())) {
            return "Sad and party playlists are not suitable for kids.";
        } 
        else if (isTeen() && favParty()) {
            return "Party playlists are not suitable for teens.";
        } 

        int index = random.nextInt(3);

        String rekomendasi = getPilihanRekomendasi()[index];

        return "Playlist for you: " + rekomendasi;
    }

    
}
