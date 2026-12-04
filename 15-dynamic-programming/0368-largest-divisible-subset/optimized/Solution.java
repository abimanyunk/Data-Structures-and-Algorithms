import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int[] length = new int[sorted.length], previous = new int[sorted.length];
        Arrays.fill(length, 1);
        Arrays.fill(previous, -1);
        int end = 0;
        for (int i = 0; i < sorted.length; i++) {
            for (int j = 0; j < i; j++) {
                if (sorted[i] % sorted[j] == 0 && length[j] + 1 > length[i]) {
                    length[i] = length[j] + 1;
                    previous[i] = j;
                }
            }
            if (length[i] > length[end]) end = i;
        }
        List<Integer> result = new ArrayList<>();
        // Recover values by following the saved predecessor links.
        for (int i = end; i >= 0; i = previous[i]) result.add(sorted[i]);
        Collections.reverse(result);
        return result;
    }
}
