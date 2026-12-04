import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[][]{{1,2},{1,3},{2,3}}, new int[]{2,3});
        check(new int[][]{{1,2},{2,3},{3,4},{1,4},{1,5}}, new int[]{1,4});
        check(new int[][]{{2,3},{1,3},{1,2}}, new int[]{1,2});
        check(new int[][]{{1,4},{3,4},{1,3},{1,2}}, new int[]{1,3});
        System.out.println("4 fixed cases passed");
    }

    private static void check(int[][] edges, int[] expected) {
        Object actual = new Solution().findRedundantConnection(edges);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
