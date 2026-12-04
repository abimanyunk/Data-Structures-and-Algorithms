import java.util.*;

class Test {
    public static void main(String[] args) {
        check(list(new int[]{1,2,3}), 5, new int[][]{{1},{2},{3},{},{}});
        check(list(new int[]{1,2,3,4,5,6,7,8,9,10}), 3, new int[][]{{1,2,3,4},{5,6,7},{8,9,10}});
        check(null, 3, new int[][]{{},{},{}});
        check(list(new int[]{4,5}), 1, new int[][]{{4,5}});
        check(list(new int[]{1,2,3,4}), 2, new int[][]{{1,2},{3,4}});
        System.out.println("5 fixed cases passed");
    }

    private static void check(ListNode head, int k, int[][] expected) {
        ListNode[] parts = new Solution().splitListToParts(head, k);
        if (parts.length != expected.length) throw new AssertionError("Wrong number of parts");
        int[][] groups = new int[parts.length][];
        for (int i = 0; i < parts.length; i++) groups[i] = values(parts[i], expected[i].length);
        Object actual = groups;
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
