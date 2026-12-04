import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{1,2,3}, new int[]{1,2,4});
        check(new int[]{1,9,9}, new int[]{2,0,0});
        check(new int[]{9,9,9}, new int[]{1,0,0,0});
        check(new int[]{0}, new int[]{1});
        check(new int[]{8,9}, new int[]{9,0});
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] digits, int[] expected) {
        Object actual = new Solution().plusOne(digits);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
