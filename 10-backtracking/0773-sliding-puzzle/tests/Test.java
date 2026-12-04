import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[][]{{1,2,3},{4,0,5}}, 1);
        check(new int[][]{{1,2,3},{5,4,0}}, -1);
        check(new int[][]{{4,1,2},{5,0,3}}, 5);
        check(new int[][]{{1,2,3},{4,5,0}}, 0);
        check(new int[][]{{3,2,4},{1,5,0}}, 14);
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[][] board, int expected) {
        Object actual = new Solution().slidingPuzzle(board);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
