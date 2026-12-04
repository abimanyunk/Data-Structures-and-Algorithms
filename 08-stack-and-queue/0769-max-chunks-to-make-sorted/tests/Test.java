import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{4,3,2,1,0}, 1);
        check(new int[]{1,0,2,3,4}, 4);
        check(new int[]{0,1,2}, 3);
        check(new int[]{0}, 1);
        check(new int[]{2,0,1,4,3}, 2);
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[] arr, int expected) {
        Object actual = new Solution().maxChunksToSorted(arr);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
