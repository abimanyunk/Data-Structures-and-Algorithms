import java.util.*;

class Test {
    public static void main(String[] args) {
        check(0, "Zero");
        check(123, "One Hundred Twenty Three");
        check(1010, "One Thousand Ten");
        check(1000001, "One Million One");
        check(1000010, "One Million Ten");
        check(2147483647, "Two Billion One Hundred Forty Seven Million Four Hundred Eighty Three Thousand Six Hundred Forty Seven");
        System.out.println("6 fixed cases passed");
    }

    private static void check(int num, String expected) {
        Object actual = new Solution().numberToWords(num);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
