import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] shorter = nums1.length <= nums2.length ? nums1 : nums2;
        int[] longer = shorter == nums1 ? nums2 : nums1;
        Map<Integer, Integer> remaining = new HashMap<>();
        for (int value : shorter) remaining.merge(value, 1, Integer::sum);
        int[] result = new int[shorter.length];
        int length = 0;
        for (int value : longer) {
            int count = remaining.getOrDefault(value, 0);
            if (count == 0) continue;
            result[length++] = value;
            // One occurrence on each side is now used.
            if (count == 1) remaining.remove(value);
            else remaining.put(value, count - 1);
        }
        return Arrays.copyOf(result, length);
    }
}
