import java.util.*;

class Test {
    public static void main(String[] args) {
        check(list(new int[]{1,2,3,4,5}), 2, new int[]{4,5,1,2,3});
        check(list(new int[]{0,1,2}), 4, new int[]{2,0,1});
        check(null, 3, new int[]{});
        check(list(new int[]{7}), 2000000000, new int[]{7});
        check(list(new int[]{1,2,3}), 6, new int[]{1,2,3});
        System.out.println("5 fixed cases passed");
    }

    private static void check(ListNode head, int k, int[] expected) {
        Object actual = values(new Solution().rotateRight(head, k), expected.length);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }

    private static ListNode list(int[] values) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
        }
        return head;
    }

    private static int[] values(ListNode node, int count) {
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            if (node == null) throw new AssertionError("List ended early");
            result[i] = node.val;
            node = node.next;
        }
        if (node != null) throw new AssertionError("List has extra nodes or a cycle");
        return result;
    }
}
