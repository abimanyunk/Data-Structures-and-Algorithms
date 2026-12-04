import java.util.*;

class Test {
    public static void main(String[] args) {
        check(1, List.of(List.of(1)));
        check(2, List.of(List.of(1),List.of(1,1)));
        check(3, List.of(List.of(1),List.of(1,1),List.of(1,2,1)));
        check(5, List.of(List.of(1),List.of(1,1),List.of(1,2,1),List.of(1,3,3,1),List.of(1,4,6,4,1)));
        System.out.println("4 fixed cases passed");
    }

    private static void check(int numRows, List<List<Integer>> expected) {
        Object actual = new Solution().generate(numRows);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
