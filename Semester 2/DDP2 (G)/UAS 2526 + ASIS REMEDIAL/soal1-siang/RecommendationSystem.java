abstract class RecommendationSystem {
    String username;
    int age;
    String favoriteGenre;


    RecommendationSystem(String username, int age, String favoriteGenre) {
        this.username = username;
        this.age = age;
        this.favoriteGenre = favoriteGenre;
    }

    public boolean isKid() {
        return age <= 12;
    }

    public boolean isTeen() {
        return age >= 13 && age <= 17;
    }

    public boolean isHorror() {
        return favoriteGenre.equals("Horror");
    }

    public boolean isThriller() {
        return favoriteGenre.equals("Thriller");
    }

    public String[] recommendationChoices() {
        String[] choices;

        switch (favoriteGenre) {
            case "Action":
                choices = new String[]{"Terminator", "Top Gun", "The Raid"};
                break;
            case "Anime":
                choices = new String[]{"Naruto", "One Piece", "Bleach"};
                break;
            case "Comedy":
                choices = new String[]{"Borat", "Monty Python", "Superbad"};
                break;
            case "Thriller":
                choices = new String[]{"The Call", "Scream", "Memento"};
                break;
            case "Horror":
                choices = new String[]{"The Ring", "Insidious", "Martyrs"};
                break;
            default:
                choices = new String[]{};
        }

        return choices;
    }

    abstract String getRecommendation();
}