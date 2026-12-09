import org.junit.Test;

import java.time.LocalTime;

import static org.junit.Assert.assertEquals;

public class CafeTableTest {

    @Test
    public void reservationExpiresAfterTenMinutes() {
        CafeTable table = new CafeTable();

        table.reserve(LocalTime.of(23, 55));

        assertEquals(TableState.RESERVED, table.getStatus(LocalTime.of(0, 4, 59)));
        assertEquals(TableState.AVAILABLE, table.getStatus(LocalTime.of(0, 5)));
    }

    @Test
    public void reservedTableCanBeOccupiedAndThenExpiresAfterTwoHours() {
        CafeTable table = new CafeTable();
        table.reserve(LocalTime.of(10, 0));
        table.occupy(LocalTime.of(10, 9));

        assertEquals(TableState.OCCUPIED, table.getStatus(LocalTime.of(12, 8, 59)));
        assertEquals(TableState.AVAILABLE, table.getStatus(LocalTime.of(12, 9)));
    }

    @Test
    public void availableTableCanBeOccupiedDirectly() {
        CafeTable table = new CafeTable();
        table.occupy(LocalTime.of(14, 0));

        assertEquals(TableState.OCCUPIED, table.getStatus(LocalTime.of(15, 59, 59)));
        assertEquals(TableState.AVAILABLE, table.getStatus(LocalTime.of(16, 0)));
    }

    @Test
    public void releaseCancelsReservation() {
        CafeTable table = new CafeTable();
        table.reserve(LocalTime.of(10, 0));

        table.release();

        assertEquals(TableState.AVAILABLE, table.getStatus(LocalTime.of(10, 1)));
    }
}
