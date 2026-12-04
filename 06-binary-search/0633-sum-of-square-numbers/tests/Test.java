import java.util.*;

class Test {
    public static void main(String[] args) {
        check(5, true);
        check(3, false);
        check(0, true);
        check(2, true);
        check(2147395600, true);
        check(2147483647, false);
        System.out.println("6 fixed cases passed");
    }

    private static void check(int c, boolean expected) {
        Object actual = new Solution().judgeSquareSum(c);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
