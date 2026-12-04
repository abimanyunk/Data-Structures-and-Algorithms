import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[][]{{1,2,3},{4,5,6},{7,8,9}}, new int[][]{{7,4,1},{8,5,2},{9,6,3}});
        check(new int[][]{{1,2},{3,4}}, new int[][]{{3,1},{4,2}});
        check(new int[][]{{7}}, new int[][]{{7}});
        check(new int[][]{{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}}, new int[][]{{13,9,5,1},{14,10,6,2},{15,11,7,3},{16,12,8,4}});
        System.out.println("4 fixed cases passed");
    }

    private static void check(int[][] matrix, int[][] expected) {
        new Solution().rotate(matrix);
        Object actual = matrix;
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
