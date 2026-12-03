import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> unique = new LinkedHashSet<>();
        // Increasing indices guarantee three different positions.
        for (int i = 0; i < nums.length - 2; i++) {
            for (int j = i + 1; j < nums.length - 1; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (nums[i] + nums[j] + nums[k] == 0) {
                        int[] values = {nums[i], nums[j], nums[k]};
                        // Put the three values into a standard order for deduplication.
                        Arrays.sort(values);
                        unique.add(List.of(values[0], values[1], values[2]));
                    }
                }
            }
        }
        return new ArrayList<>(unique);
    }
}
