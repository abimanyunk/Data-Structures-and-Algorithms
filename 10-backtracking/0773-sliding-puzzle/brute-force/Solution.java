import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;

class Solution {
    private static final int[][] NEIGHBORS = {{1,3},{0,2,4},{1,5},{0,4},{1,3,5},{2,4}};
    public int slidingPuzzle(int[][] board) {
        StringBuilder text = new StringBuilder();
        for (int[] row : board) for (int value : row) text.append(value);
        String start = text.toString();
        ArrayDeque<String> queue = new ArrayDeque<>();
        Map<String, Integer> distance = new HashMap<>();
        queue.add(start);
        distance.put(start, 0);
        while (!queue.isEmpty()) {
            String state = queue.remove();
            int steps = distance.get(state);
            if (state.equals("123450")) return steps;
            int zero = state.indexOf('0');
            for (int nextZero : NEIGHBORS[zero]) {
                char[] next = state.toCharArray();
                next[zero] = next[nextZero];
                next[nextZero] = '0';
                String key = new String(next);
                // Assign the shortest distance at the moment of discovery.
                if (distance.putIfAbsent(key, steps + 1) == null) queue.add(key);
            }
        }
        return -1;
    }
}
