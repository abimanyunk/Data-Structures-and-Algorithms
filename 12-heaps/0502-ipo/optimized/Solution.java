import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    private record Project(int threshold, int profit) {}
    public int findMaximizedCapital(int k, int capital, int[] profits, int[] requirements) {
        Project[] projects = new Project[profits.length];
        for (int i = 0; i < profits.length; i++) projects[i] = new Project(requirements[i], profits[i]);
        Arrays.sort(projects, Comparator.comparingInt(Project::threshold));
        PriorityQueue<Integer> available = new PriorityQueue<>(Comparator.reverseOrder());
        int next = 0;
        for (int pick = 0; pick < k; pick++) {
            // Transfer new choices once, as soon as their threshold is met.
            while (next < projects.length && projects[next].threshold() <= capital) {
                available.add(projects[next++].profit());
            }
            if (available.isEmpty()) break;
            capital += available.remove();
        }
        return capital;
    }
}
