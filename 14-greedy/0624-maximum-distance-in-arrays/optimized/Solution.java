import java.util.List;

class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        List<Integer> first = arrays.get(0);
        int low = first.get(0), high = first.get(first.size() - 1), best = 0;
        for (int i = 1; i < arrays.size(); i++) {
            List<Integer> current = arrays.get(i);
            int firstValue = current.get(0), lastValue = current.get(current.size() - 1);
            // Both stored extrema belong to earlier lists at this point.
            best = Math.max(best, Math.max(lastValue - low, high - firstValue));
            low = Math.min(low, firstValue);
            high = Math.max(high, lastValue);
        }
        return best;
    }
}
