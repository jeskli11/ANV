import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class ObserverTest {

    @Test
    public void testOrderSubjectNotifiesAllObserversWithStatus() {
        OrderSubject subject = new OrderSubject();
        List<String> receivedStatuses = new ArrayList<>();
        subject.addObserver(receivedStatuses::add);
        subject.addObserver(receivedStatuses::add);

        subject.notifyAll("Order is ready");

        assertEquals(List.of("Order is ready", "Order is ready"), receivedStatuses);
    }

    @Test
    public void testEmployeeObserverPrintsNotification() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));

            new EmployeeObserver("Barista").update("Order is ready");
        } finally {
            System.setOut(originalOut);
        }

        assertEquals("Barista notified: Order is ready" + System.lineSeparator(),
                output.toString(StandardCharsets.UTF_8));
    }

    @Test
    public void testOrderSubjectNotifiesEmployeeObservers() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            OrderSubject subject = new OrderSubject();
            subject.addObserver(new EmployeeObserver("Barista"));
            subject.addObserver(new EmployeeObserver("Waiter"));

            subject.notifyAll("Coffee is ready");
        } finally {
            System.setOut(originalOut);
        }

        assertEquals("Barista notified: Coffee is ready" + System.lineSeparator()
                        + "Waiter notified: Coffee is ready" + System.lineSeparator(),
                output.toString(StandardCharsets.UTF_8));
    }
}
