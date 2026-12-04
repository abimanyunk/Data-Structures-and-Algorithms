import java.util.*;

class Test {
    public static void main(String[] args) {
        check("aacecaaa", "aaacecaaa");
        check("abcd", "dcbabcd");
        check("", "");
        check("abba", "abba");
        check("aabba", "abbaabba");
        check("abb", "bbabb");
        for (int length = 0; length <= 10; length++) {
            for (int mask = 0; mask < (1 << length); mask++) {
                StringBuilder input = new StringBuilder();
                for (int i = 0; i < length; i++) input.append((mask & (1 << i)) == 0 ? 'a' : 'b');
                check(input.toString(), shortestByConstruction(input.toString()));
            }
        }
        System.out.println("6 fixed cases and all 2047 strings over {a,b} of length up to 10 passed");
    }

    private static String shortestByConstruction(String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        for (int extra = 0; extra <= s.length(); extra++) {
            String candidate = reversed.substring(0, extra) + s;
            if (candidate.contentEquals(new StringBuilder(candidate).reverse())) return candidate;
        }
        throw new AssertionError("A full mirrored copy always works");
    }

    private static void check(String s, String expected) {
        Object actual = new Solution().shortestPalindrome(s);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
