import java.util.*;

class Test {
    public static void main(String[] args) {
        check(1, List.of(1));
        check(2, List.of(1,2));
        check(10, List.of(1,10,2,3,4,5,6,7,8,9));
        check(13, List.of(1,10,11,12,13,2,3,4,5,6,7,8,9));
        check(21, List.of(1,10,11,12,13,14,15,16,17,18,19,2,20,21,3,4,5,6,7,8,9));
        System.out.println("5 fixed cases passed");
    }

    private static void check(int n, List<Integer> expected) {
        Object actual = new Solution().lexicalOrder(n);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
