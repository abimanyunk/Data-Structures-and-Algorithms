import java.util.LinkedHashMap;
import java.util.Map;

class AllOne {
    private final Map<String, Integer> counts = new LinkedHashMap<>();

    public void inc(String key) {
        counts.merge(key, 1, Integer::sum);
    }

    public void dec(String key) {
        int next = counts.get(key) - 1;
        if (next == 0) counts.remove(key);
        else counts.put(key, next);
    }

    public String getMaxKey() {
        return extreme(true);
    }

    public String getMinKey() {
        return extreme(false);
    }

    private String extreme(boolean maximum) {
        String best = "";
        int bestCount = 0;
        // Check every live key because counts are not stored in order.
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            int count = entry.getValue();
            if (best.isEmpty() || (maximum ? count > bestCount : count < bestCount)) {
                best = entry.getKey();
                bestCount = count;
            }
        }
        return best;
    }
}
