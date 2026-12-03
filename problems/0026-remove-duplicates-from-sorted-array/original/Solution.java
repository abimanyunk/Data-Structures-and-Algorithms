class Solution {
    public int removeDuplicates(int[] nums) {
        int count = 0;
        int duplicateFinder[] = new int[201];
        for(int i = 0; i < nums.length;i += 1){
            duplicateFinder[nums[i] + 100]++;
        }
        for(int i = 0,j = 0;i < duplicateFinder.length;i++){
            if(duplicateFinder[i] != 0){
                nums[j++] = i-100;
                count++;
            }
        }
        return count;
    }
}