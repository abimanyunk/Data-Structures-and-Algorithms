class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] answer = new int[nums.length];
        for (int skip = 0; skip < nums.length; skip++) {
            int product = 1;
            for (int i = 0; i < nums.length; i++) {
                // Skip the position, not every copy of its value.
                if (i != skip) product *= nums[i];
            }
            answer[skip] = product;
        }
        return answer;
    }
}
