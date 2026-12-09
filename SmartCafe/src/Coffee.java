public class Coffee extends DrinkTemplate implements Drink {
    public Coffee() {
        super("Coffee");
    }

    @Override
    public String serve() {
        return "Ordered Coffee";
    }

    @Override
    protected void brew() {
        System.out.println("Brewing coffee.");
    }
}
