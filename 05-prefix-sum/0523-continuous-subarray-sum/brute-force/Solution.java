class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        for (int start = 0; start + 1 < nums.length; start++) {
            long sum = nums[start];
            for (int end = start + 1; end < nums.length; end++) {
                // Extend rather than resumming the earlier values.
                sum += nums[end];
                if (sum % k == 0) return true;
            }
        }
        return false;
    }
}
