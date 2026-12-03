import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        // Work on a copy so the caller retains the original array order.
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        List<List<Integer>> result = new ArrayList<>();
        for (int anchor = 0; anchor < sorted.length - 2; anchor++) {
            if (sorted[anchor] > 0) {
                break;
            }
            if (anchor > 0 && sorted[anchor] == sorted[anchor - 1]) {
                continue;
            }
            int left = anchor + 1;
            int right = sorted.length - 1;
            while (left < right) {
                int sum = sorted[anchor] + sorted[left] + sorted[right];
                if (sum < 0) {
                    left++;
                } else if (sum > 0) {
                    right--;
                } else {
                    result.add(List.of(sorted[anchor], sorted[left], sorted[right]));
                    int leftValue = sorted[left];
                    int rightValue = sorted[right];
                    do {
                        left++;
                    } while (left < right && sorted[left] == leftValue);
                    do {
                        right--;
                    } while (left < right && sorted[right] == rightValue);
                }
            }
        }
        return result;
    }
}
