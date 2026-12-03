class Solution {
    public int[] getConcatenation(int[] nums) {
        int size = nums.length;
        int[] output = new int[size*2];
        for(int i = 0 ; i < size ; i += 1){
            output[i] = nums[i];
        }
        for(int i = 0 ; i < size;i += 1){
            output[size+i] = nums[i];
        }
        return output;
    }
}