class Solution {
    public int findMin(int n[])
    {
        int min = 100000,index = 0;
        for(int i = 0 ; i < n.length ; i++)
        {
            if(min > n[i])
            {
                min = n[i];
                index = i;
            }
        }
        return index;
    }
    public int[] getFinalState(int[] nums, int k, int multiplier) {

        for(int i = 0 ; i < k ; i++)
        {
            int n = findMin(nums);
            nums[n] *= multiplier;
        }
        return nums;
    }
}