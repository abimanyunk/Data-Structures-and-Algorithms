import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,1,1,1,1}, 3, 5);
        check(new int[]{1}, 1, 1);
        check(new int[]{0,0,1}, 1, 4);
        check(new int[]{1,2,3}, -2, 1);
        check(new int[]{1,2}, 0, 0);
        check(new int[]{2}, -5, 0);
        System.out.println("6 fixed cases passed");
    }

    private static void check(int[] nums, int target, int expected) {
        Object actual = new Solution().findTargetSumWays(nums, target);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
