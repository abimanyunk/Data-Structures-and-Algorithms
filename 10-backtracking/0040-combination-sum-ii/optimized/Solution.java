import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int[] sorted = candidates.clone();
        Arrays.sort(sorted);
        List<List<Integer>> answer = new ArrayList<>();
        search(sorted, 0, target, new ArrayList<>(), answer);
        return answer;
    }

    private void search(int[] sorted, int start, int remaining, List<Integer> path,
                        List<List<Integer>> answer) {
        if (remaining == 0) {
            answer.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < sorted.length; i++) {
            // Skip a repeated choice only when choosing at this same depth.
            if (i > start && sorted[i] == sorted[i - 1]) {
                continue;
            }
            if (sorted[i] > remaining) {
                break;
            }
            path.add(sorted[i]);
            search(sorted, i + 1, remaining - sorted[i], path, answer);
            // Undo the move before trying the next candidate.
            path.remove(path.size() - 1);
        }
    }
}
