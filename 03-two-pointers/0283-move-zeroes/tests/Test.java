import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{0,1,0,3,12}, new int[]{1,3,12,0,0});
        check(new int[]{0}, new int[]{0});
        check(new int[]{1,2,3}, new int[]{1,2,3});
        check(new int[]{0,0,0}, new int[]{0,0,0});
        check(new int[]{-2,0,-1,0}, new int[]{-2,-1,0,0});
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] nums, int[] expected) {
        new Solution().moveZeroes(nums);
        Object actual = nums;
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
