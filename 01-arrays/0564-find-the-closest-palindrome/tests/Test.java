import java.util.*;

class Test {
    public static void main(String[] args) {
        check("123", "121");
        check("1", "0");
        check("100", "99");
        check("99", "101");
        check("1283", "1331");
        check("111", "101");
        if (!args[0].equals("brute-force")) {
            check("999999999999999999", "1000000000000000001");
            check("100000000000000000", "99999999999999999");
            check("123456789012345678", "123456788887654321");
        }
        for (int n = 1; n <= 2000; n++) {
            int best = 0;
            for (int candidate = 1; candidate <= 4000; candidate++) {
                if (candidate == n || Math.abs(candidate - n) >= Math.abs(best - n)) continue;
                String value = Integer.toString(candidate);
                if (value.contentEquals(new StringBuilder(value).reverse())) best = candidate;
            }
            check(Integer.toString(n), Integer.toString(best));
        }
        System.out.println(args[0].equals("brute-force")
                ? "6 fixed and 2000 exhaustive small-number cases passed"
                : "6 fixed, 2000 exhaustive small-number, and 3 large cases passed");
    }

    private static void check(String n, String expected) {
        Object actual = new Solution().nearestPalindromic(n);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
