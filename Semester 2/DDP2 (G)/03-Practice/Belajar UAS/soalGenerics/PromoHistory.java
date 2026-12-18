import java.util.ArrayList;
import java.util.List;

// Generic class to store promo history of any type
public class PromoHistory<T> {
    private List<T> history;

    public PromoHistory() {
        history = new ArrayList<>();
    }

    public void addPromo(T promo) {
        history.add(promo);
    }

    public T getLastPromo() {
        if (history.isEmpty()) {
            return null;
        }
        return history.get(history.size() - 1);
    }
}