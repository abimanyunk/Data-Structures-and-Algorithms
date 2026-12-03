class Solution {
    public int removeDuplicates(int[] nums) {
        int k=1;
        int count = -10000000;
        for(int i=1; i<nums.length; i++){
            if(nums[i-1] == nums[i] && nums[i] != count){
                nums[k] = nums[i];
                k++;
                count = nums[i];
            }
            else if(nums[i-1]!=nums[i]){
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}