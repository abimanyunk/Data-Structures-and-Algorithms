class Solution {
    public int minMoves(int[] nums) {
        int max = 0;
        for (int i = 0 ; i < nums.length ; i += 1){
            if (max < nums[i]){
                max = nums[i];
            }
        }

        int count = 0;
        for (int i = 0 ; i < nums.length ; i += 1){
            count += max - nums[i];
        }
        return count;
    }
}