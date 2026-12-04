import java.util.Arrays;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        boolean[] used = new boolean[nums2.length];
        int[] result = new int[Math.min(nums1.length, nums2.length)];
        int length = 0;
        for (int value : nums1) {
            for (int i = 0; i < nums2.length; i++) {
                if (!used[i] && nums2[i] == value) {
                    // This array slot cannot be paired with another value later.
                    used[i] = true;
                    result[length++] = value;
                    break;
                }
            }
        }
        return Arrays.copyOf(result, length);
    }
}
