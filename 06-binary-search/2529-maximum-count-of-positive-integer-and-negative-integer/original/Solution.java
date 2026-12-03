class Solution {
    public int maximumCount(int[] nums) {
        int negative = 0,positive = 0;
        for(int i = 0 ; i < nums.length ; i += 1){
            if(nums[i] < 0){
                negative++;
            }
            else if(nums[i] > 0){
                positive++;
            }
        }
        return Integer.max(negative , positive);
    }
}