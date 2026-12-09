abstract class PromoSystem {
    String username;
    String membershipCategory;
    String favoriteCategory;

    PromoSystem(String username, String membershipCategory, String favoriteCategory) {
        this.username = username;
        this.membershipCategory = membershipCategory;
        this.favoriteCategory = favoriteCategory;
    }

    abstract String getPromo();
}