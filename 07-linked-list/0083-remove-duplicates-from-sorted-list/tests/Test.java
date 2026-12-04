import java.util.*;

class Test {
    public static void main(String[] args) {
        check(list(new int[]{1,1,2}), new int[]{1,2});
        check(list(new int[]{1,1,2,3,3}), new int[]{1,2,3});
        check(list(new int[]{5,5,5}), new int[]{5});
        check(null, new int[]{});
        check(list(new int[]{-3,0,1}), new int[]{-3,0,1});
        System.out.println("5 fixed cases passed");
    }

    private static void check(ListNode head, int[] expected) {
        Object actual = values(new Solution().deleteDuplicates(head), expected.length);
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
