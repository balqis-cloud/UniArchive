import java.util.Random;

public class MakaraPromo extends PromoSystem {

    private static final String[] KOPI_PROMOS = {
        "Diskon 10% Kopi Susu", 
        "Gratis Espresso Shot", 
        "Kopi Beli 1 Gratis 1"
    };
    private static final String[] CAMILAN_PROMOS = {
        "Diskon Kentang Goreng", 
        "Gratis Mendoan", 
        "Ekstra Saus Keju"
    };
    private static final String[] MAKANAN_PROMOS = {
        "Diskon Nasi Goreng", 
        "Gratis Telur Ceplok", 
        "Potongan Harga Ayam Penyet"
    };
    private static final String[] DESSERT_PROMOS = {
        "Diskon Brownies", 
        "Gratis Waffle", 
        "Ekstra Scoop Es Krim"
    };

    private final Random random;

    public MakaraPromo(String username, String membershipCategory, String favoriteCategory) {
        super(username, membershipCategory, favoriteCategory);
        this.random = new Random();
    }

    @Override
    public String getPromo() {
        if (!isValidCategory(favoriteCategory)) {
            return "Kategori menu tidak dikenali.";
        }
        if (membershipCategory.equals("Newbie") &&
            (favoriteCategory.equals("Makanan") || favoriteCategory.equals("Dessert"))) {
            return "Promo Makanan dan Dessert belum tersedia untuk tingkat Newbie.";
        }
        if (membershipCategory.equals("Member") && favoriteCategory.equals("Dessert")) {
            return "Promo Dessert khusus untuk pelanggan VIP.";
        }
        String[] promos = getPromoArray(favoriteCategory);
        return "Today's Promo: " + promos[random.nextInt(promos.length)];
    }

    // NEW method – not overriding anything from PromoSystem
    public String getPromoStrict() throws InvalidMenuCategoryException {
        if (!isValidCategory(favoriteCategory)) {
            throw new InvalidMenuCategoryException(
                "Kategori menu " + favoriteCategory + " tidak valid!"
            );
        }
        if (membershipCategory.equals("Newbie") &&
            (favoriteCategory.equals("Makanan") || favoriteCategory.equals("Dessert"))) {
            return "Promo Makanan dan Dessert belum tersedia untuk tingkat Newbie.";
        }
        if (membershipCategory.equals("Member") && favoriteCategory.equals("Dessert")) {
            return "Promo Dessert khusus untuk pelanggan VIP.";
        }
        String[] promos = getPromoArray(favoriteCategory);
        return "Today's Promo: " + promos[random.nextInt(promos.length)];
    }

    private boolean isValidCategory(String category) {
        return category.equals("Kopi") || category.equals("Camilan") ||
               category.equals("Makanan") || category.equals("Dessert");
    }

    private String[] getPromoArray(String category) {
        switch (category) {
            case "Kopi":     return KOPI_PROMOS;
            case "Camilan":  return CAMILAN_PROMOS;
            case "Makanan":  return MAKANAN_PROMOS;
            case "Dessert":  return DESSERT_PROMOS;
            default:         return new String[0];
        }
    }
}