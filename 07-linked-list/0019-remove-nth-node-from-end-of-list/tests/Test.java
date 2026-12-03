class Test {
    public static void main(String[] args) {
        check(new int[]{1,2,3,4,5}, 2, new int[]{1,2,3,5});
        check(new int[]{1}, 1, new int[]{});
        check(new int[]{1,2}, 1, new int[]{1});
        check(new int[]{1,2}, 2, new int[]{2});
        check(new int[]{7,7,9}, 2, new int[]{7,9});
        int count = 5;
        for (int length = 1; length <= 30; length++) {
            int[] values = new int[length];
            for (int i = 0; i < length; i++) {
                values[i] = i % 4;
            }
            for (int n = 1; n <= length; n++) {
                int removed = length - n;
                int[] expected = new int[length - 1];
                System.arraycopy(values, 0, expected, 0, removed);
                System.arraycopy(values, removed + 1, expected, removed, length - removed - 1);
                check(values, n, expected);
                count++;
            }
        }
        System.out.println(count + " tests passed");
    }

    private static void check(int[] values, int n, int[] expected) {
        ListNode[] nodes = new ListNode[values.length];
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            head = new ListNode(values[i], head);
            nodes[i] = head;
        }
        ListNode actual = new Solution().removeNthFromEnd(head, n);
        int removed = values.length - n;
        for (int i = 0; i < expected.length; i++) {
            int originalIndex = i < removed ? i : i + 1;
            if (actual != nodes[originalIndex] || actual.val != expected[i]) {
                throw new AssertionError("Wrong node at index " + i + " removing " + n + " from end");
            }
            actual = actual.next;
        }
        if (actual != null) {
            throw new AssertionError("List continued beyond its expected end");
        }
    }
}
