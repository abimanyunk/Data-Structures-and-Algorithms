class Solution {
    public boolean divideArray(int[] nums) {
        int freq[] = new int[502];
        if(nums.length % 2 != 0)
            return false;
        for(int i = 0 ; i < nums.length; i++){
            freq[nums[i]] += 1;
        }
        for(int i = 0 ; i < freq.length ; i += 1){
            if(freq[i] % 2 != 0)
                return false;
        }
        return true;
    }
}