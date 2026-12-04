class Solution {
    public int maxRotateFunction(int[] nums) {
        long sum = 0, score = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            score += (long) i * nums[i];
        }
        long best = score;
        for (int wrap = nums.length - 1; wrap > 0; wrap--) {
            // The wrapped value would have weight n, but ends at index zero.
            score += sum - (long) nums.length * nums[wrap];
            best = Math.max(best, score);
        }
        return (int) best;
    }
}
