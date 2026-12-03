class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int num_max = 0;
        for(int i = 0;i < nums.length;i += 1){
            if(nums[i] == 0){
                num_max=0;
            }
            else{
                num_max += 1;
            }
            max = (num_max > max)?num_max:max;
        }   
        return max;
    }
}