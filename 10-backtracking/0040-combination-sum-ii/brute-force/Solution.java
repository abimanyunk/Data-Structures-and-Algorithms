import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int[] sorted = candidates.clone();
        Arrays.sort(sorted);
        Set<List<Integer>> matches = new LinkedHashSet<>();
        // Sorted paths turn equal value combinations into equal Java list keys.
        choose(sorted, 0, target, new ArrayList<>(), matches);
        return new ArrayList<>(matches);
    }

    private void choose(int[] sorted, int index, int remaining, List<Integer> path,
                        Set<List<Integer>> matches) {
        if (remaining == 0) {
            matches.add(List.copyOf(path));
            return;
        }
        if (index == sorted.length || remaining < 0) {
            return;
        }
        // Enumerate by input position, even when two positions have equal values.
        path.add(sorted[index]);
        choose(sorted, index + 1, remaining - sorted[index], path, matches);
        path.remove(path.size() - 1);
        choose(sorted, index + 1, remaining, path, matches);
    }
}
