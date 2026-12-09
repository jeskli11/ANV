import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        EmployeeObserver waiter = new EmployeeObserver("Waiter");
        EmployeeObserver barista = new EmployeeObserver("Barista");

        OrderSubject order = new OrderSubject();
        order.addObserver(barista);

        OrderSubject payment = new OrderSubject();
        payment.addObserver(waiter);

        CafeTable table1 = new CafeTable();

        // Rezervace stolu v 10:00
        table1.reserve(LocalTime.of(10, 0));

        // Po pěti minutách je stůl stále rezervovaný
        System.out.println(table1.getStatus(LocalTime.of(10, 5)));
        // RESERVED

        // Po deseti minutách rezervace vyprší
        System.out.println(table1.getStatus(LocalTime.of(10, 10)));
        // AVAILABLE

        // Obsazení stolu ve 12:00
        table1.occupy(LocalTime.of(12, 0));

        // Po hodině a půl je stůl stále obsazený
        System.out.println(table1.getStatus(LocalTime.of(13, 30)));
        // OCCUPIED

        // Po dvou hodinách se stůl automaticky uvolní
        System.out.println(table1.getStatus(LocalTime.of(14, 0)));
        // AVAILABLE

        // Obsazení s využitím aktuálního systémového času
        table1.occupy();
        System.out.println(table1.getStatus());
        // OCCUPIED

        CustomDrink coffee = new CustomDrink.Builder("coffee")
                .milk()
                .caramel()
                .build();
        coffee = new OwnMugDecorator(new ToGoDecorator(coffee));

        CustomDrink tea = new CustomDrink.Builder("tea")
                .sugar()
                .build();
        tea = new OwnMugDecorator(tea);

        String cafeName = CafeConfig.getInstance().getCafeName();

        Command coffeeOrder = new OrderCommand(
                order,
                coffee + " in " + cafeName
        );

        Command teaOrder = new OrderCommand(
                order,
                tea + " in " + cafeName
        );

        coffeeOrder.execute();
        teaOrder.execute();

        DrinkOrder mobileOrder = new DrinkOrder();
        mobileOrder.add(new Coffee());
        mobileOrder.add(new Tea());
        Command mobileOrderCommand = new OrderCommand(
                order,
                "New mobile app order created"
        );
        mobileOrderCommand.execute();
        mobileOrder.prepare();

        Checkout checkout = new Checkout(new CreditCardPayment());
        Command payByCard = new PaymentCommand(
                payment,
                checkout,
                150,
                4
        );
        payByCard.execute();

        checkout.setStrategy(new CashPayment());
        Command payByCash = new PaymentCommand(
                payment,
                checkout,
                100,
                2
        );
        payByCash.execute();
    }
}