import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{2,0,2,1,1,0}, new int[]{0,0,1,1,2,2});
        check(new int[]{2,0,1}, new int[]{0,1,2});
        check(new int[]{1}, new int[]{1});
        check(new int[]{2,2,2}, new int[]{2,2,2});
        check(new int[]{0,0,1,2}, new int[]{0,0,1,2});
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] nums, int[] expected) {
        new Solution().sortColors(nums);
        Object actual = nums;
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
