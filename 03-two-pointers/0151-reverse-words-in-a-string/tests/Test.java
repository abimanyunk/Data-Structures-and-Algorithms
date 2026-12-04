import java.util.*;

class Test {
    public static void main(String[] args) {
        check("the sky is blue", "blue is sky the");
        check("  hello world  ", "world hello");
        check("a good   example", "example good a");
        check("  single  ", "single");
        check("x  y    z ", "z y x");
        System.out.println("5 fixed cases passed");
    }

    private static void check(String s, String expected) {
        Object actual = new Solution().reverseWords(s);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
