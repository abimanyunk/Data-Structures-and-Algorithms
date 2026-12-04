import java.util.*;

class Test {
    public static void main(String[] args) {
        check("abcde", "cdeab", true);
        check("abcde", "abced", false);
        check("aaab", "abaa", true);
        check("ab", "aba", false);
        check("a", "a", true);
        check("aaab", "aabb", false);
        System.out.println("6 fixed cases passed");
    }

    private static void check(String s, String goal, boolean expected) {
        Object actual = new Solution().rotateString(s, goal);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
