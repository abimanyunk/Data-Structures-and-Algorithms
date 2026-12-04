class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return count(nums, target, 0, 0);
    }
    private int count(int[] nums, int target, int i, int sum) {
        if (i == nums.length) return sum == target ? 1 : 0;
        // The two choices are distinct even when nums[i] is zero.
        return count(nums, target, i + 1, sum + nums[i])
                + count(nums, target, i + 1, sum - nums[i]);
    }
}
