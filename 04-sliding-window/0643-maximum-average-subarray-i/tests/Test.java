import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,12,-5,-6,50,3}, 4, 12.75);
        check(new int[]{5}, 1, 5);
        check(new int[]{-5,-2,-3}, 2, -2.5);
        check(new int[]{1,2,3}, 3, 2);
        check(new int[]{9,1,8}, 1, 9);
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] nums, int k, double expected) {
        Object actual = new Solution().findMaxAverage(nums, k);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
