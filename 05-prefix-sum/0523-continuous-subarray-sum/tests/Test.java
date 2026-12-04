import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{23,2,4,6,7}, 6, true);
        check(new int[]{23,2,6,4,7}, 13, false);
        check(new int[]{0,0}, 6, true);
        check(new int[]{6}, 6, false);
        check(new int[]{1,0}, 2, false);
        check(new int[]{6,0}, 6, true);
        System.out.println("6 fixed cases passed");
    }

    private static void check(int[] nums, int k, boolean expected) {
        Object actual = new Solution().checkSubarraySum(nums, k);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
