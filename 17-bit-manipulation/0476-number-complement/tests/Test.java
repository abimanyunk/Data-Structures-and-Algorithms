import java.util.*;

class Test {
    public static void main(String[] args) {
        check(5, 2);
        check(1, 0);
        check(8, 7);
        check(10, 5);
        check(2147483647, 0);
        System.out.println("5 fixed cases passed");
    }

    private static void check(int num, int expected) {
        Object actual = new Solution().findComplement(num);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
