import java.util.*;

class Test {
    public static void main(String[] args) {
        check(3, new int[]{4,5,8,2}, 3, 4);
        check(3, new int[]{4,5,8,2}, 10, 5);
        check(1, new int[]{}, 0, 0);
        check(2, new int[]{5}, 5, 5);
        check(2, new int[]{-4,-3}, -2, -3);
        KthLargest stream = new KthLargest(3, new int[]{4,5,8,2});
        int[] added = {3,5,10,9,4};
        int[] answer = {4,5,5,8,8};
        for (int i = 0; i < added.length; i++) {
            if (stream.add(added[i]) != answer[i]) throw new AssertionError("Bad stream rank at step " + i);
        }
        System.out.println("5 fixed cases passed along with generated checks");
    }

    private static void check(int k, int[] nums, int value, int expected) {
        Object actual = new KthLargest(k, nums).add(value);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }
}
