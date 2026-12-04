import java.util.*;

class Test {
    public static void main(String[] args) {
        check(6, 10, 4);
        check(10, 15, 5);
        check(1, 1, 0);
        check(7, 7, 1);
        check(15, 15, 0);
        System.out.println("5 fixed cases passed");
    }

    private static void check(int left, int right, int expected) {
        Object actual = new Solution().countPrimeSetBits(left, right);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
