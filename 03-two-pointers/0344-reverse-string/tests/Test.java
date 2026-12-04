import java.util.*;

class Test {
    public static void main(String[] args) {
        check("hello".toCharArray(), "olleh".toCharArray());
        check("Hannah".toCharArray(), "hannaH".toCharArray());
        check("a".toCharArray(), "a".toCharArray());
        check("ab".toCharArray(), "ba".toCharArray());
        check("abba".toCharArray(), "abba".toCharArray());
        System.out.println("5 fixed cases passed");
    }

    private static void check(char[] s, char[] expected) {
        new Solution().reverseString(s);
        Object actual = s;
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
