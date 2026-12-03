class Solution {
    public int findMaxK(int[] nums) {
        int max = 0;

        
        for(int i = 0 ; i < nums.length ; i++)
        {
            for(int j = 0 ; j < nums.length ; j++)
            {
                if(nums[i] + nums[j] == 0)
                {
                    max = (Math.abs(nums[i]) > max)? Math.abs(nums[i]) : max;
                }
            }
        }
        if(max == 0)
            return -1;
        return max;
    }
}