import java.util.Arrays;

class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        int[] gaps = new int[nums.length * (nums.length - 1) / 2];
        int write = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                // Distinct positions count even when the two values are equal.
                gaps[write++] = Math.abs(nums[i] - nums[j]);
            }
        }
        Arrays.sort(gaps);
        return gaps[k - 1];
    }
}
