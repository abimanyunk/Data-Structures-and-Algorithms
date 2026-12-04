import java.util.*;

class Test {
    public static void main(String[] args) {
        check(2736, 7236);
        check(9973, 9973);
        check(98368, 98863);
        check(1993, 9913);
        check(0, 0);
        check(10909091, 90909011);
        System.out.println("6 fixed cases passed");
    }

    private static void check(int num, int expected) {
        Object actual = new Solution().maximumSwap(num);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
