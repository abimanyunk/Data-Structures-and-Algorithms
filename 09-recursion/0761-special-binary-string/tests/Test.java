import java.util.*;

class Test {
    public static void main(String[] args) {
        check("11011000", "11100100");
        check("10", "10");
        check("101100", "110010");
        check("101010", "101010");
        check("111000", "111000");
        System.out.println("5 fixed cases passed");
    }

    private static void check(String s, String expected) {
        Object actual = new Solution().makeLargestSpecial(s);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
