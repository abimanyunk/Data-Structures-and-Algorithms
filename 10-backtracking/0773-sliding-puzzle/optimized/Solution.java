import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;

class Solution {
    private static final int[][] NEIGHBORS = {{1,3},{0,2,4},{1,5},{0,4},{1,3,5},{2,4}};
    private static final Map<String, Integer> DISTANCE = buildDistances();

    public int slidingPuzzle(int[][] board) {
        StringBuilder text = new StringBuilder(6);
        for (int[] row : board) for (int value : row) text.append(value);
        return DISTANCE.getOrDefault(text.toString(), -1);
    }
    private static Map<String, Integer> buildDistances() {
        Map<String, Integer> distance = new HashMap<>();
        ArrayDeque<String> queue = new ArrayDeque<>();
        distance.put("123450", 0);
        queue.add("123450");
        while (!queue.isEmpty()) {
            String state = queue.remove();
            int zero = state.indexOf('0');
            int nextDistance = distance.get(state) + 1;
            // Reverse search shares the complete table across multiple calls.
            for (int neighbor : NEIGHBORS[zero]) {
                char[] swap = state.toCharArray();
                swap[zero] = swap[neighbor];
                swap[neighbor] = '0';
                String next = new String(swap);
                if (distance.putIfAbsent(next, nextDistance) == null) queue.add(next);
            }
        }
        return distance;
    }
}
