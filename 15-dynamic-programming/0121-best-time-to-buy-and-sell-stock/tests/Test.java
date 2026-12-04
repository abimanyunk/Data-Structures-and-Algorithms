import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{7,1,5,3,6,4}, 5);
        check(new int[]{7,6,4,3,1}, 0);
        check(new int[]{2}, 0);
        check(new int[]{3,9,1,3}, 6);
        check(new int[]{2,2,2}, 0);
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] prices, int expected) {
        Object actual = new Solution().maxProfit(prices);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
