class Solution {
    public boolean canPartition(int[] nums) {
        int total = 0;
        for (int value : nums) total += value;
        return total % 2 == 0 && canMake(nums, 0, total / 2);
    }
    private boolean canMake(int[] nums, int index, int remaining) {
        if (remaining == 0) return true;
        if (index == nums.length || remaining < 0) return false;
        // Advance index on both choices so a position cannot be reused.
        return canMake(nums, index + 1, remaining - nums[index])
                || canMake(nums, index + 1, remaining);
    }
}
