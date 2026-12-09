abstract class RecommendationSystem {
    String username;
    int age;
    String favoriteMood;

    RecommendationSystem(String username, int age, String favoriteMood) {
        this.username = username;
        this.age = age;
        this.favoriteMood = favoriteMood;
    }

    public boolean isKid() {
        return age <= 12;
    }

    public boolean isTeen() {
        return 13 <= age && age <= 17;
    }

    public boolean isAdult() {
        return age >= 18;
    }

    public boolean favSad() {
        return favoriteMood.equals("Sad");
    }

    public boolean favParty() {
        return favoriteMood.equals("Party");
    }

    public String[] getPilihanRekomendasi() {
        String[] pilihanRekomendasi;
        
        switch (favoriteMood) {
            case "Happy":
                pilihanRekomendasi = new String[]{"Good Vibes", "Summer Hits", "Happy Beats"};
                break;
            case "Chill":
                pilihanRekomendasi = new String[]{"LoFi Relax", "Late Night Coffee", "Calm Evening"};
                break;
            case "Workout":
                pilihanRekomendasi = new String[]{"Run Faster", "Beast Mode", "Energy Boost"};
                break;
            case "Sad":
                pilihanRekomendasi = new String[]{"Lonely Nights", "Broken Hearts", "Rainy Days"};
                break;
            case "Party":
                pilihanRekomendasi = new String[]{"Dance Floor", "Weekend Party", "Ampun DJ"};
                break;
            default:
                pilihanRekomendasi = new String[]{};
        }

        return pilihanRekomendasi;
    }

    abstract String getRecommendation();
}

