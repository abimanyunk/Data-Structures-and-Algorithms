class Solution {
    public int[] productExceptSelf(int[] nums) {
        int size = nums.length;
        int prefixArray[] = new int[size];
        int suffixArray[] = new int[size];
        int finalArray[]  = new int[size];

        prefixArray[0] = 1;
        suffixArray[size - 1] = 1;

        for(int i = 1 ; i < size ; i += 1){
            prefixArray[i] = prefixArray[i - 1] * nums[i - 1];
        }
        for(int i = size - 2 ; i >= 0 ; i -= 1){
            suffixArray[i] = suffixArray[i + 1] * nums[i + 1];
        }
        for(int i = 0 ; i < size ; i += 1){
            finalArray[i] = prefixArray[i] * suffixArray[i];
        }

        return finalArray;
    }
}