import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{3,2,3}, 3);
        check(new int[]{2,2,1,1,1,2,2}, 2);
        check(new int[]{-9}, -9);
        check(new int[]{0,0,1,0,2}, 0);
        check(new int[]{1,2,3,3,3}, 3);
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] nums, int expected) {
        Object actual = new Solution().majorityElement(nums);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
