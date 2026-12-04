import java.util.Arrays;

class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);
        int low = 0, high = nums[nums.length - 1] - nums[0];
        while (low < high) {
            int guess = low + (high - low) / 2;
            if (enough(nums, guess, k)) high = guess;
            else low = guess + 1;
        }
        return low;
    }
    private boolean enough(int[] nums, int gap, int k) {
        int left = 0, count = 0;
        for (int right = 0; right < nums.length; right++) {
            while (nums[right] - nums[left] > gap) left++;
            // All positions from left through right - 1 are eligible.
            count += right - left;
            if (count >= k) return true;
        }
        return false;
    }
}
