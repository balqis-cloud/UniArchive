import java.util.Random;

public class MakaraPromo extends PromoSystem {

    // Daftar promo per kategori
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
        // 1. Kategori tidak dikenali
        if (!isValidCategory(favoriteCategory)) {
            return "Kategori menu tidak dikenali.";
        }

        // 2. Batasan khusus
        if (membershipCategory.equals("Newbie") &&
            (favoriteCategory.equals("Makanan") || favoriteCategory.equals("Dessert"))) {
            return "Promo Makanan dan Dessert belum tersedia untuk tingkat Newbie.";
        }

        if (membershipCategory.equals("Member") && favoriteCategory.equals("Dessert")) {
            return "Promo Dessert khusus untuk pelanggan VIP.";
        }

        // 3. Tidak ada batasan → promo acak
        String[] promos = getPromoArray(favoriteCategory);
        int index = random.nextInt(promos.length);
        return "Today's Promo: " + promos[index];
    }

    private boolean isValidCategory(String category) {
        return category.equals("Kopi") ||
               category.equals("Camilan") ||
               category.equals("Makanan") ||
               category.equals("Dessert");
    }

    private String[] getPromoArray(String category) {
        switch (category) {
            case "Kopi":     return KOPI_PROMOS;
            case "Camilan":  return CAMILAN_PROMOS;
            case "Makanan":  return MAKANAN_PROMOS;
            case "Dessert":  return DESSERT_PROMOS;
            default:         return new String[0];  // tidak akan terjadi karena sudah divalidasi
        }
    }
}