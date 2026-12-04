import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> firstBoundary = new HashMap<>();
        firstBoundary.put(0, 0);
        int remainder = 0;
        for (int end = 1; end <= nums.length; end++) {
            remainder = (int) (((long) remainder + nums[end - 1]) % k);
            Integer previous = firstBoundary.putIfAbsent(remainder, end);
            // Prefix distance equals the number of values between the boundaries.
            if (previous != null && end - previous >= 2) return true;
        }
        return false;
    }
}
