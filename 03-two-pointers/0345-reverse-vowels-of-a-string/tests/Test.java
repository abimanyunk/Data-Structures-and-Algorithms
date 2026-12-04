import java.util.*;

class Test {
    public static void main(String[] args) {
        check("hello", "holle");
        check("IceCreAm", "AceCreIm");
        check("rhythm", "rhythm");
        check("a", "a");
        check("aE!o", "oE!a");
        System.out.println("5 fixed cases passed");
    }

    private static void check(String s, String expected) {
        Object actual = new Solution().reverseVowels(s);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
