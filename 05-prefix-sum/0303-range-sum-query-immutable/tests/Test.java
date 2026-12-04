import java.util.*;

class Test {
    public static void main(String[] args) {
        check(new int[]{-2,0,3,-5,2,-1}, 0, 2, 1);
        check(new int[]{-2,0,3,-5,2,-1}, 2, 5, -1);
        check(new int[]{-2,0,3,-5,2,-1}, 0, 5, -3);
        check(new int[]{4}, 0, 0, 4);
        check(new int[]{5,-5,10}, 1, 1, -5);
        int[] input = {-2,0,3,-5,2,-1};
        NumArray object = new NumArray(input);
        input[0] = 100;
        if (object.sumRange(0, 2) != 1 || object.sumRange(2, 5) != -1
                || object.sumRange(0, 5) != -3) {
            throw new AssertionError("Repeated queries must work on one immutable snapshot");
        }
        System.out.println("5 fixed cases passed along with generated checks");
    }

    private static void check(int[] nums, int left, int right, int expected) {
        Object actual = new NumArray(nums).sumRange(left, right);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
