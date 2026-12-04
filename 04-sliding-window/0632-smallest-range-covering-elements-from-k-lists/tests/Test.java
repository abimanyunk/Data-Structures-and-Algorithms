import java.util.*;

class Test {
    public static void main(String[] args) {
        check(List.of(List.of(4,10,15,24,26),List.of(0,9,12,20),List.of(5,18,22,30)), new int[]{20,24});
        check(List.of(List.of(1,2,3),List.of(1,2,3),List.of(1,2,3)), new int[]{1,1});
        check(List.of(List.of(1),List.of(3)), new int[]{1,3});
        check(List.of(List.of(-5,-3),List.of(-4,-2)), new int[]{-5,-4});
        check(List.of(List.of(1,5),List.of(2,6),List.of(3,7)), new int[]{1,3});
        System.out.println("5 fixed cases passed");
    }

    private static void check(List<List<Integer>> nums, int[] expected) {
        Object actual = new Solution().smallestRange(nums);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
