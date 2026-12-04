import java.util.*;

class Test {
    public static void main(String[] args) {
        check(List.of(List.of(1,2,3),List.of(4,5),List.of(1,2,3)), 4);
        check(List.of(List.of(1),List.of(1)), 0);
        check(List.of(List.of(-10000,10000),List.of(0)), 10000);
        check(List.of(List.of(1),List.of(2),List.of(-8,9)), 10);
        check(List.of(List.of(-10,-7),List.of(-2,-1)), 9);
        System.out.println("5 fixed cases passed");
    }

    private static void check(List<List<Integer>> arrays, int expected) {
        Object actual = new Solution().maxDistance(arrays);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
