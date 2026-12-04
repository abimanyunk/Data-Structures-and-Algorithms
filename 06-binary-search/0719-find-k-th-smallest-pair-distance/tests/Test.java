import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,3,1}, 1, 0);
        check(new int[]{1,1,1}, 2, 0);
        check(new int[]{1,6,1}, 3, 5);
        check(new int[]{1,3,8}, 2, 5);
        check(new int[]{1,1000000}, 1, 999999);
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] nums, int k, int expected) {
        Object actual = new Solution().smallestDistancePair(nums, k);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
