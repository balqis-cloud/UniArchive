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
        return age >= 13 && age <= 17;
    }

    public boolean isAdult() {
        return age >= 18;
    }

    public boolean isSad() {
        return favoriteMood.equals("Sad");
    }

    public boolean isParty() {
        return favoriteMood.equals("Party");
    }

    public String[] getRecommendationChoices() {
        String[] choices;

        switch (favoriteMood) {
            case "Happy":
                choices = new String[]{"Good Vibes", "Summer Hits", "Happy Beats"};
                break;
            case "Chill":
                choices = new String[]{"LoFi Relax", "Late Night Coffee", "Calm Evening"};
                break;
            case "Workout":
                choices = new String[]{"Run Faster, Beast Mode, Energy Boos"};
                break;
            case "Sad":
                choices = new String[]{"Lonely Nights", "Broken Hearts", "Rainy Days"};
                break;
            case "Party":
                choices = new String[]{"Dance Floor", "Weekend Party", "Ampun D"};
                break;
            default:
                choices = new String[]{};
        }

        return choices;
    }

    abstract String getRecommendation();
}

