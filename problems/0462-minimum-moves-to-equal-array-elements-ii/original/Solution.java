class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int midPoint = nums[nums.length / 2];
        int moves = 0;
        for (int num : nums){
            int diff = 0;
            diff = num - midPoint;
            moves += Math.abs(diff);
        }
        return moves;
    }
}