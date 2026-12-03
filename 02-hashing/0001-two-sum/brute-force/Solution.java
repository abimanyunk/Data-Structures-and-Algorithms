class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Choose the first index.
        for (int i = 0; i < nums.length; i++) {
            // Only consider later indices: no self-pairs or duplicate pairs.
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j}; // Return indices, not values.
                }
            }
        }
        return new int[0]; // Unreachable under the problem guarantee.
    }
}
