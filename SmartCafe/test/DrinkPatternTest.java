import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class DrinkPatternTest {

    @Test
    public void templatePreparesCoffeeAndTeaInOrder() {
        String output = captureOutput(() -> {
            new Coffee().prepare();
            new Tea().prepare();
        });

        assertEquals(lines(
                "[APP] Starting preparation: Coffee",
                "Boiling water.",
                "Brewing coffee.",
                "Pouring drink.",
                "[APP] Done: Coffee",
                "[APP] Starting preparation: Tea",
                "Boiling water.",
                "Brewing tea.",
                "Pouring drink.",
                "[APP] Done: Tea"
        ), output);
    }

    @Test
    public void compositeOrderAddsRemovesAndPreparesNestedDrinksInOrder() {
        List<String> prepared = new ArrayList<>();
        PreparableDrink first = () -> prepared.add("first");
        PreparableDrink last = () -> prepared.add("last");
        PreparableDrink nestedDrink = () -> prepared.add("nested");
        DrinkOrder nestedOrder = new DrinkOrder();
        nestedOrder.add(nestedDrink);

        DrinkOrder order = new DrinkOrder();
        order.add(first);
        order.add(nestedOrder);
        order.add(last);
        assertEquals(3, order.getCount());

        order.remove(nestedOrder);
        assertEquals(2, order.getCount());
        order.add(nestedOrder);
        assertEquals(3, order.getCount());

        String output = captureOutput(order::prepare);

        assertEquals(Arrays.asList("first", "last", "nested"), prepared);
        assertTrue(output.contains("Total drinks: 3"));
        assertTrue(output.contains("Total drinks: 1"));
        assertTrue(output.endsWith(lines("Order ready.", "Order ready.")));
    }

    private static String captureOutput(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output));
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return output.toString();
    }

    private static String lines(String... lines) {
        return String.join(System.lineSeparator(), lines) + System.lineSeparator();
    }
}
