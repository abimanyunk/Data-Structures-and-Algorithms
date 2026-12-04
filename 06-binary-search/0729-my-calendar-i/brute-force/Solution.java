import java.util.ArrayList;
import java.util.List;

class MyCalendar {
    private final List<int[]> events = new ArrayList<>();
    public boolean book(int start, int end) {
        for (int[] event : events) {
            // A shared endpoint does not count as a shared interval.
            if (Math.max(event[0], start) < Math.min(event[1], end)) return false;
        }
        events.add(new int[]{start, end});
        return true;
    }
}
