import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,2,3,4}, new int[]{24,12,8,6});
        check(new int[]{-1,1,0,-3,3}, new int[]{0,0,9,0,0});
        check(new int[]{0,2,0}, new int[]{0,0,0});
        check(new int[]{-2,4}, new int[]{4,-2});
        check(new int[]{1,1,1}, new int[]{1,1,1});
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] nums, int[] expected) {
        Object actual = new Solution().productExceptSelf(nums);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
