import java.util.*;

class Test {
    public static void main(String[] args) {
        check("ab", "eidbaooo", true);
        check("ab", "eidboaoo", false);
        check("aab", "xxaba", true);
        check("abc", "ab", false);
        check("xyz", "axyz", true);
        check("a", "aaa", true);
        System.out.println("6 fixed cases passed");
    }

    private static void check(String s1, String s2, boolean expected) {
        Object actual = new Solution().checkInclusion(s1, s2);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
