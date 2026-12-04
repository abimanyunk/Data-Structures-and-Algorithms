class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int best = 0;
        for (int start = 0; start < nums.length; start++) {
            int end = start;
            // Stop at the first interruption or the end of the array.
            while (end < nums.length && nums[end] == 1) end++;
            best = Math.max(best, end - start);
        }
        return best;
    }
}
