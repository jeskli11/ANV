import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PaymentStrategyTest {

    @Test
    public void testCashPayment() {
        PaymentStrategy strategy = new CashPayment();

        assertEquals("Customer want to pay 100 with Cash (table 2)",
                strategy.pay(100, 2));
    }

    @Test
    public void testCreditCardPayment() {
        PaymentStrategy strategy = new CreditCardPayment();

        assertEquals("Customer want to pay 150 using Credit Card (table 4)",
                strategy.pay(150, 4));
    }

    @Test
    public void testQRCodePayment() {
        PaymentStrategy strategy = new QRCodePayment();

        assertEquals("Customer want to pay 75 using QR Code (table 3)",
                strategy.pay(75, 3));
    }

    @Test
    public void testCheckoutUsesInitialStrategy() {
        Checkout checkout = new Checkout(new CreditCardPayment());

        assertEquals("Customer want to pay 150 using Credit Card (table 4)",
                checkout.processPayment(150, 4));
    }

    @Test
    public void testCheckoutUsesUpdatedStrategy() {
        Checkout checkout = new Checkout(new CreditCardPayment());
        checkout.setStrategy(new CashPayment());

        assertEquals("Customer want to pay 100 with Cash (table 2)",
                checkout.processPayment(100, 2));
    }

    @Test
    public void testCheckoutCanSwitchToQRCodePayment() {
        Checkout checkout = new Checkout(new CashPayment());
        checkout.setStrategy(new QRCodePayment());

        assertEquals("Customer want to pay 75 using QR Code (table 3)",
                checkout.processPayment(75, 3));
    }
}
