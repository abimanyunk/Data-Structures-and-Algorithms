import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,5,11,5}, true);
        check(new int[]{1,2,3,5}, false);
        check(new int[]{2,2,3,5}, false);
        check(new int[]{1}, false);
        check(new int[]{100,100}, true);
        check(new int[]{3,3,3,4,5}, true);
        System.out.println("6 fixed cases passed");
    }

    private static void check(int[] nums, boolean expected) {
        Object actual = new Solution().canPartition(nums);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
