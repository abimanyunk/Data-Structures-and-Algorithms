import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= edges.length; i++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            boolean[] seen = new boolean[graph.size()];
            ArrayDeque<Integer> queue = new ArrayDeque<>();
            seen[edge[0]] = true;
            queue.add(edge[0]);
            while (!queue.isEmpty()) {
                int current = queue.remove();
                if (current == edge[1]) return edge.clone();
                for (int neighbor : graph.get(current)) {
                    if (seen[neighbor]) continue;
                    seen[neighbor] = true;
                    queue.add(neighbor);
                }
            }
            // Only add the edge after confirming it does not close a cycle.
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        throw new IllegalArgumentException("No redundant edge");
    }
}
