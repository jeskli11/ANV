import java.util.Objects;

public abstract class DrinkTemplate implements PreparableDrink {
    private final String drinkName;

    public DrinkTemplate(String drinkName) {
        this.drinkName = Objects.requireNonNull(drinkName, "drinkName");
    }

    @Override
    public final void prepare() {
        System.out.println("[APP] Starting preparation: " + drinkName);
        boilWater();
        brew();
        pour();
        System.out.println("[APP] Done: " + drinkName);
    }

    protected void boilWater() {
        System.out.println("Boiling water.");
    }

    protected abstract void brew();

    protected void pour() {
        System.out.println("Pouring drink.");
    }
}
