import java.util.List;

class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        int best = 0;
        for (int i = 0; i < arrays.size(); i++) {
            List<Integer> first = arrays.get(i);
            for (int j = i + 1; j < arrays.size(); j++) {
                List<Integer> second = arrays.get(j);
                // Try the two directions, each using distinct lists.
                best = Math.max(best, first.get(first.size() - 1) - second.get(0));
                best = Math.max(best, second.get(second.size() - 1) - first.get(0));
            }
        }
        return best;
    }
}
