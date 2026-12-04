import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[][]{{1,1,1},{1,0,1},{1,1,1}}, new int[][]{{1,0,1},{0,0,0},{1,0,1}});
        check(new int[][]{{0,1,2,0},{3,4,5,2},{1,3,1,5}}, new int[][]{{0,0,0,0},{0,4,5,0},{0,3,1,0}});
        check(new int[][]{{1},{0},{3}}, new int[][]{{0},{0},{0}});
        check(new int[][]{{1,0,3}}, new int[][]{{0,0,0}});
        check(new int[][]{{1,2},{3,4}}, new int[][]{{1,2},{3,4}});
        System.out.println("5 fixed cases passed");
    }

    private static void check(int[][] matrix, int[][] expected) {
        new Solution().setZeroes(matrix);
        Object actual = matrix;
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
