import java.util.Arrays;

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // The spare slots hold all entries from the second source.
        for (int j = 0; j < n; j++) nums1[m + j] = nums2[j];
        Arrays.sort(nums1);
    }
}
