import java.util.*;

class Test {
    public static void main(String[] args) {
        check("cfj".toCharArray(), "a".charAt(0), "c".charAt(0));
        check("cfj".toCharArray(), "c".charAt(0), "f".charAt(0));
        check("cfj".toCharArray(), "j".charAt(0), "c".charAt(0));
        check("cccfjj".toCharArray(), "f".charAt(0), "j".charAt(0));
        check("aacc".toCharArray(), "z".charAt(0), "a".charAt(0));
        System.out.println("5 fixed cases passed");
    }

    private static void check(char[] letters, char target, char expected) {
        Object actual = new Solution().nextGreatestLetter(letters, target);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
