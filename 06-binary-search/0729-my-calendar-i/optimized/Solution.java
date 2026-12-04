import java.util.Map;
import java.util.TreeMap;

class MyCalendar {
    private final TreeMap<Integer, Integer> events = new TreeMap<>();
    public boolean book(int start, int end) {
        Map.Entry<Integer, Integer> previous = events.lowerEntry(start);
        if (previous != null && previous.getValue() > start) return false;
        Map.Entry<Integer, Integer> next = events.ceilingEntry(start);
        if (next != null && end > next.getKey()) return false;
        // Mutate the calendar only after both neighbor checks succeed.
        events.put(start, end);
        return true;
    }
}
