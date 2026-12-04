import java.util.*;

class Test {
    public static void main(String[] args) {
        check("abccccdd", 7);
        check("a", 1);
        check("Aa", 1);
        check("aabb", 4);
        check("abcdef", 1);
        System.out.println("5 fixed cases passed");
    }

    private static void check(String s, int expected) {
        Object actual = new Solution().longestPalindrome(s);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
