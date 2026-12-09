public class Tea extends DrinkTemplate implements Drink {
    public Tea() {
        super("Tea");
    }

    @Override
    public String serve() {
        return "Ordered Tea";
    }

    @Override
    protected void brew() {
        System.out.println("Brewing tea.");
    }
}
