import java.util.*;

class Test {
    public static void main(String[] args) {
        check("11", "1", "100");
        check("1010", "1011", "10101");
        check("0", "0", "0");
        check("0", "101", "101");
        check("1111111111111111111111111111111111111111111111111111111111111111", "1", "10000000000000000000000000000000000000000000000000000000000000000");
        System.out.println("5 fixed cases passed");
    }

    private static void check(String a, String b, String expected) {
        Object actual = new Solution().addBinary(a, b);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
