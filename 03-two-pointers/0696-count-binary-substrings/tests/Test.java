import java.util.*;

class Test {
    public static void main(String[] args) {
        check("00110011", 6);
        check("10101", 4);
        check("000", 0);
        check("00011", 2);
        check("0", 0);
        System.out.println("5 fixed cases passed");
    }

    private static void check(String s, int expected) {
        Object actual = new Solution().countBinarySubstrings(s);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
