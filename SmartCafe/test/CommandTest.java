import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class CommandTest {

    @Test
    public void testOrderCommandNotifiesObserversWithOrder() {
        OrderSubject subject = new OrderSubject();
        List<String> receivedStatuses = new ArrayList<>();
        subject.addObserver(receivedStatuses::add);

        Command command = new OrderCommand(subject, "Coffee in Smart Café");
        command.execute();

        assertEquals(List.of("Coffee in Smart Café"), receivedStatuses);
    }

    @Test
    public void testOrderCommandNotifyCanBeExecutedRepeatedly() {
        OrderSubject subject = new OrderSubject();
        List<String> receivedStatuses = new ArrayList<>();
        subject.addObserver(receivedStatuses::add);

        Command command = new OrderCommand(subject, "Tea");
        command.execute();
        command.execute();

        assertEquals(List.of("Tea", "Tea"), receivedStatuses);
    }

    @Test
    public void testPaymentIsDeferredUntilExecute() {
        RecordingPaymentStrategy strategy = new RecordingPaymentStrategy("Payment complete");
        Checkout checkout = new Checkout(strategy);
        OrderSubject subject = new OrderSubject();

        Command command = new PaymentCommand(subject, checkout, 150, 4);

        assertEquals(0, strategy.callCount);
        command.execute();
        assertEquals(1, strategy.callCount);
        assertEquals(150, strategy.amount);
        assertEquals(4, strategy.table);
    }

    @Test
    public void testPaymentCommandNotifiesObserversWithPaymentResult() {
        OrderSubject subject = new OrderSubject();
        List<String> receivedStatuses = new ArrayList<>();
        subject.addObserver(receivedStatuses::add);
        Checkout checkout = new Checkout(new CashPayment());

        Command command = new PaymentCommand(subject, checkout, 100, 2);
        command.execute();

        assertEquals(List.of("Customer want to pay 100 with Cash (table 2)"),
                receivedStatuses);
    }

    @Test
    public void testPaymentCommandUsesChangedCheckoutStrategy() {
        OrderSubject subject = new OrderSubject();
        List<String> receivedStatuses = new ArrayList<>();
        subject.addObserver(receivedStatuses::add);
        Checkout checkout = new Checkout(new CreditCardPayment());
        checkout.setStrategy(new QRCodePayment());

        Command command = new PaymentCommand(subject, checkout, 75, 3);
        command.execute();

        assertEquals(List.of("Customer want to pay 75 using QR Code (table 3)"),
                receivedStatuses);
    }

    private static class RecordingPaymentStrategy implements PaymentStrategy {
        private final String result;
        private int callCount;
        private int amount;
        private int table;

        RecordingPaymentStrategy(String result) {
            this.result = result;
        }

        @Override
        public String pay(int amount, int table) {
            callCount++;
            this.amount = amount;
            this.table = table;
            return result;
        }
    }
}
