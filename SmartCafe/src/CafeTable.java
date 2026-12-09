import java.time.Duration;
import java.time.LocalTime;

public class CafeTable {
    private static final TableBehavior AVAILABLE = new AvailableState();
    private static final TableBehavior RESERVED = new ReservedState();
    private static final TableBehavior OCCUPIED = new OccupiedState();

    private TableBehavior state = AVAILABLE;
    private LocalTime stateSince;

    public void reserve(LocalTime time) {
        updateState(time);
        state.reserve(this, time);
    }

    public void occupy(LocalTime time) {
        updateState(time);
        state.occupy(this, time);
    }

    public void occupy() {
        occupy(LocalTime.now());
    }

    public void release() {
        state.release(this);
    }

    public TableState getStatus(LocalTime time) {
        updateState(time);
        return state.getStatus();
    }

    public TableState getStatus() {
        return getStatus(LocalTime.now());
    }

    private void updateState(LocalTime time) {
        state.update(this, time);
    }

    private void transitionTo(TableBehavior newState, LocalTime time) {
        state = newState;
        stateSince = time;
    }

    private boolean hasElapsed(LocalTime time, long minutes) {
        Duration elapsed = Duration.between(stateSince, time);
        if (elapsed.isNegative()) {
            elapsed = elapsed.plusDays(1);
        }
        return elapsed.compareTo(Duration.ofMinutes(minutes)) >= 0;
    }

    private interface TableBehavior {
        default void reserve(CafeTable table, LocalTime time) {}

        default void occupy(CafeTable table, LocalTime time) {}

        default void release(CafeTable table) {}

        TableState getStatus();

        default void update(CafeTable table, LocalTime time) {}
    }

    private static class AvailableState implements TableBehavior {
        @Override
        public void reserve(CafeTable table, LocalTime time) {
            table.transitionTo(RESERVED, time);
        }

        @Override
        public void occupy(CafeTable table, LocalTime time) {
            table.transitionTo(OCCUPIED, time);
        }

        @Override
        public TableState getStatus() {
            return TableState.AVAILABLE;
        }
    }

    private static class ReservedState implements TableBehavior {
        @Override
        public void occupy(CafeTable table, LocalTime time) {
            table.transitionTo(OCCUPIED, time);
        }

        @Override
        public void release(CafeTable table) {
            table.transitionTo(AVAILABLE, null);
        }

        @Override
        public TableState getStatus() {
            return TableState.RESERVED;
        }

        @Override
        public void update(CafeTable table, LocalTime time) {
            if (table.hasElapsed(time, 10)) {
                table.transitionTo(AVAILABLE, null);
            }
        }
    }

    private static class OccupiedState implements TableBehavior {
        @Override
        public void release(CafeTable table) {
            table.transitionTo(AVAILABLE, null);
        }

        @Override
        public TableState getStatus() {
            return TableState.OCCUPIED;
        }

        @Override
        public void update(CafeTable table, LocalTime time) {
            if (table.hasElapsed(time, 2 * 60)) {
                table.transitionTo(AVAILABLE, null);
            }
        }
    }
}
