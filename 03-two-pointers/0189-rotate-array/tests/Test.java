import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,2,3,4,5,6,7}, 3, new int[]{5,6,7,1,2,3,4});
        check(new int[]{-1,-100,3,99}, 2, new int[]{3,99,-1,-100});
        check(new int[]{1,2,3}, 4, new int[]{3,1,2});
        check(new int[]{1,2,3}, 6, new int[]{1,2,3});
        check(new int[]{7}, 100, new int[]{7});
        check(new int[]{1,2}, 0, new int[]{1,2});
        System.out.println("6 fixed cases passed");
    }

    private static void check(int[] nums, int k, int[] expected) {
        new Solution().rotate(nums, k);
        Object actual = nums;
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
