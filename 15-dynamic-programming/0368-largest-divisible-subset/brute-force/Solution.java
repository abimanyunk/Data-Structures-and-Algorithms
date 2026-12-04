import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        List<Integer> best = new ArrayList<>();
        search(sorted, 0, new ArrayList<>(), best);
        return best;
    }
    private void search(int[] nums, int index, List<Integer> path, List<Integer> best) {
        if (path.size() + nums.length - index <= best.size()) return;
        if (index == nums.length) {
            best.clear();
            best.addAll(path);
            return;
        }
        // Transitivity makes the last chosen value enough to check.
        if (path.isEmpty() || nums[index] % path.get(path.size() - 1) == 0) {
            path.add(nums[index]);
            search(nums, index + 1, path, best);
            path.remove(path.size() - 1);
        }
        search(nums, index + 1, path, best);
    }
}
