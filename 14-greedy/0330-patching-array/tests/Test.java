import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,3}, 6, 1);
        check(new int[]{1,5,10}, 20, 2);
        check(new int[]{1,2,2}, 5, 0);
        check(new int[]{2}, 1, 1);
        check(new int[]{1,2,31,33}, 50, 3);
        if (!args[0].equals("brute-force")) {
            check(new int[]{1,2,31,33}, Integer.MAX_VALUE, 28);
        }
        System.out.println(args[0].equals("brute-force")
                ? "5 small cases passed"
                : "5 small cases and the signed-int boundary passed");
    }

    private static void check(int[] nums, int n, int expected) {
        Object actual = new Solution().minPatches(nums, n);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
