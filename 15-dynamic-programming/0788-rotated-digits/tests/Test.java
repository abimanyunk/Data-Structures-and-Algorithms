import java.util.*;

class Test {
    public static void main(String[] args) {
        check(1, 0);
        check(2, 1);
        check(10, 4);
        check(20, 9);
        check(100, 40);
        System.out.println("5 fixed cases passed");
    }

    private static void check(int n, int expected) {
        Object actual = new Solution().rotatedDigits(n);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
