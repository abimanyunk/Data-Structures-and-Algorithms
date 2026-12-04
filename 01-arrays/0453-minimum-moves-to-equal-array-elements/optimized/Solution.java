class Solution {
    public int minMoves(int[] nums) {
        long sum = 0;
        int min = nums[0];
        for (int value : nums) {
            sum += value;
            min = Math.min(min, value);
        }
        // Sum of all gaps: (a0-min) + (a1-min) + ...
        return (int) (sum - (long) nums.length * min);
    }
}
