class Solution {
    public int xorAllNums(int[] nums1, int[] nums2) {
      
      int num1 = 0,num2 = 0;
      if(nums2.length %2 == 1)
            for(int i : nums1)
            {
                num1 ^= i;
            }
      if(nums1.length % 2 == 1)
            for(int i : nums2)
            {
                num2 ^= i;
            }
      return num1 ^ num2;
    }
}