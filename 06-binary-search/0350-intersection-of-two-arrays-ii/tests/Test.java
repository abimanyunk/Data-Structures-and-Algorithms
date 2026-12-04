import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,2,2,1}, new int[]{2,2}, new int[]{2,2});
        check(new int[]{4,9,5}, new int[]{9,4,9,8,4}, new int[]{4,9});
        check(new int[]{1}, new int[]{2}, new int[]{});
        check(new int[]{7,7,7}, new int[]{7}, new int[]{7});
        check(new int[]{0,1,0,2}, new int[]{0,0,0,2}, new int[]{0,0,2});
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] nums1, int[] nums2, int[] expected) {
        Object actual = new Solution().intersect(nums1, nums2);
        Arrays.sort((int[]) actual);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
