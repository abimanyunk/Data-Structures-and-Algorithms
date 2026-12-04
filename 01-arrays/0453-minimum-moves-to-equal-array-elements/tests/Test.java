import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,2,3}, 3);
        check(new int[]{1,1,1}, 0);
        check(new int[]{0,-1,-1}, 1);
        check(new int[]{7}, 0);
        check(new int[]{1,1,5}, 4);
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] nums, int expected) {
        Object actual = new Solution().minMoves(nums);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
