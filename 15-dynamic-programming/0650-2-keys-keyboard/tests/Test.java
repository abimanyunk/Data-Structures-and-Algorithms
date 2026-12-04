import java.util.*;

class Test {
    public static void main(String[] args) {
        check(1, 0);
        check(3, 3);
        check(9, 6);
        check(12, 7);
        check(13, 13);
        check(1000, 21);
        System.out.println("6 fixed cases passed");
    }

    private static void check(int n, int expected) {
        Object actual = new Solution().minSteps(n);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
