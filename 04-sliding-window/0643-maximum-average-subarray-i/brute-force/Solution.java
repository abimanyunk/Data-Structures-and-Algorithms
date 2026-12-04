class Solution {
    public double findMaxAverage(int[] nums, int k) {
        long best = Long.MIN_VALUE;
        for (int start = 0; start <= nums.length - k; start++) {
            long sum = 0;
            // Visit every element of this window from scratch.
            for (int i = start; i < start + k; i++) sum += nums[i];
            best = Math.max(best, sum);
        }
        return (double) best / k;
    }
}
