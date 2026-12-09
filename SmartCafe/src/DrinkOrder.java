import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DrinkOrder implements PreparableDrink {
    private final List<PreparableDrink> preparableDrinks = new ArrayList<>();

    public void add(PreparableDrink preparableDrink) {
        preparableDrinks.add(Objects.requireNonNull(preparableDrink, "preparableDrink"));
    }

    public void remove(PreparableDrink preparableDrink) {
        preparableDrinks.remove(preparableDrink);
    }

    public int getCount() {
        return preparableDrinks.size();
    }

    @Override
    public void prepare() {
        System.out.println("Total drinks: " + getCount());
        for (PreparableDrink drink : preparableDrinks) {
            drink.prepare();
        }
        System.out.println("Order ready.");
    }
}
