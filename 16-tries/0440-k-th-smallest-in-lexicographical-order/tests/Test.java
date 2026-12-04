import java.util.*;

class Test {
    public static void main(String[] args) {
        check(13, 2, 10);
        check(1, 1, 1);
        check(13, 6, 2);
        check(100, 10, 17);
        check(1000, 1000, 999);
        if (!args[0].equals("brute-force")) {
            check(1_000_000_000, 1_000_000_000, 999_999_999);
        }
        System.out.println(args[0].equals("brute-force")
                ? "5 small cases passed"
                : "5 small cases and the billion-entry boundary passed");
    }

    private static void check(int n, int k, int expected) {
        Object actual = new Solution().findKthNumber(n, k);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
