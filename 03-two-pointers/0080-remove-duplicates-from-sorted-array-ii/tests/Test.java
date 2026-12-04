import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,1,1,2,2,3}, new int[]{1,1,2,2,3});
        check(new int[]{0,0,1,1,1,1,2,3,3}, new int[]{0,0,1,1,2,3,3});
        check(new int[]{7}, new int[]{7});
        check(new int[]{-10000,-10000,-10000}, new int[]{-10000,-10000});
        check(new int[]{1,2,3}, new int[]{1,2,3});
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] nums, int[] expected) {
        int length = new Solution().removeDuplicates(nums);
        if (length != expected.length) throw new AssertionError("Wrong kept length: " + length);
        Object actual = Arrays.copyOf(nums, length);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
