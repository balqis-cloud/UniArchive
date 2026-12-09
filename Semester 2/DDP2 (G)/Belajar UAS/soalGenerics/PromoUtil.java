import java.util.List;

// Utility class for PromoSystem-related operations
public class PromoUtil {
    // Upper-bounded wildcard allows any List of PromoSystem or its subclasses
    public static int countPromosByUsername(List<? extends PromoSystem> promos, String username) {
        int count = 0;
        for (PromoSystem ps : promos) {
            if (ps.username.equals(username)) {
                count++;
            }
        }
        return count;
    }
}