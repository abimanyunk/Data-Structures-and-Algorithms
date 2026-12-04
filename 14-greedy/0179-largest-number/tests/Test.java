import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{10,2}, "210");
        check(new int[]{3,30,34,5,9}, "9534330");
        check(new int[]{0,0}, "0");
        check(new int[]{12,121}, "12121");
        check(new int[]{8,88,888}, "888888");
        check(new int[]{0,0,1}, "100");
        System.out.println("6 fixed cases passed");
    }

    private static void check(int[] nums, String expected) {
        Object actual = new Solution().largestNumber(nums);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
