import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{4,3,2,6}, 26);
        check(new int[]{100}, 0);
        check(new int[]{-1,-2,-3}, -5);
        check(new int[]{1,2}, 2);
        check(new int[]{0,0,0}, 0);
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] nums, int expected) {
        Object actual = new Solution().maxRotateFunction(nums);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
