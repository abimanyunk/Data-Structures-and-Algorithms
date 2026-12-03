class Solution {
    public int[] shuffle(int[] nums, int n) {
        int point1 = 0;
        int point2 = n;

        int[] output = new int[nums.length];
        for(int i = 0 ; i < 2*n - 1 ; i += 2){
            output[i] = nums[point1];
            output[i+1] = nums[point2];
            point1++;
            point2++;
        }
        return output;
    }
}