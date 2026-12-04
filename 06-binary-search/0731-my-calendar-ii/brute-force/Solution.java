import java.util.TreeMap;

class MyCalendarTwo {
    private final TreeMap<Integer, Integer> delta = new TreeMap<>();
    public boolean book(int start, int end) {
        change(start, 1);
        change(end, -1);
        int active = 0;
        for (int adjustment : delta.values()) {
            active += adjustment;
            if (active > 2) {
                // Undo both endpoint changes before returning failure.
                change(start, -1);
                change(end, 1);
                return false;
            }
        }
        return true;
    }
    private void change(int time, int amount) {
        int next = delta.getOrDefault(time, 0) + amount;
        if (next == 0) delta.remove(time);
        else delta.put(time, next);
    }
}
