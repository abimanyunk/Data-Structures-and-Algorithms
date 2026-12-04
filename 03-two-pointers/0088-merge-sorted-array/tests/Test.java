import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,2,3,0,0,0}, 3, new int[]{2,5,6}, 3, new int[]{1,2,2,3,5,6});
        check(new int[]{1}, 1, new int[]{}, 0, new int[]{1});
        check(new int[]{0}, 0, new int[]{1}, 1, new int[]{1});
        check(new int[]{4,5,6,0,0,0}, 3, new int[]{1,2,3}, 3, new int[]{1,2,3,4,5,6});
        check(new int[]{-1,0,0}, 2, new int[]{-1}, 1, new int[]{-1,-1,0});
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] nums1, int m, int[] nums2, int n, int[] expected) {
        new Solution().merge(nums1, m, nums2, n);
        Object actual = nums1;
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
