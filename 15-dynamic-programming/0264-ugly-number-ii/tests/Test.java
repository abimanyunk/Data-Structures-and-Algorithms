import java.util.*;

class Test {
    public static void main(String[] args) {
        check(1, 1);
        check(7, 8);
        check(10, 12);
        check(15, 24);
        check(1690, 2123366400);
        System.out.println("5 fixed cases passed");
    }

    private static void check(int n, int expected) {
        Object actual = new Solution().nthUglyNumber(n);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
