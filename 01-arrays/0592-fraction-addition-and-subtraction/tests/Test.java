import java.util.*;

class Test {
    public static void main(String[] args) {
        check("-1/2+1/2", "0/1");
        check("-1/2+1/2+1/3", "1/3");
        check("1/3-1/2", "-1/6");
        check("5/3+1/3", "2/1");
        check("10/7-1/7", "9/7");
        check("1/10+1/6+1/5", "7/15");
        System.out.println("6 fixed cases passed");
    }

    private static void check(String expression, String expected) {
        Object actual = new Solution().fractionAddition(expression);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
