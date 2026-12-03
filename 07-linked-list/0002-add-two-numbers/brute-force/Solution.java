class Solution {
    public ListNode addTwoNumbers(ListNode first, ListNode second) {
        // Convert both inputs back into the order used in written arithmetic.
        String left = toWrittenOrder(first);
        String right = toWrittenOrder(second);
        int i = left.length() - 1;
        int j = right.length() - 1;
        int carry = 0;
        ListNode dummy = new ListNode(0, null);
        ListNode tail = dummy;

        // Work right to left so the output digits arrive in list order.
        while (i >= 0 || j >= 0 || carry > 0) {
            int a = i >= 0 ? left.charAt(i--) - '0' : 0;
            int b = j >= 0 ? right.charAt(j--) - '0' : 0;
            int sum = a + b + carry;
            tail.next = new ListNode(sum % 10, null);
            tail = tail.next;
            carry = sum / 10;
        }
        return dummy.next;
    }

    private String toWrittenOrder(ListNode node) {
        String written = "";
        while (node != null) {
            // Each newly read digit is one place farther left.
            // Java must copy the growing text on each prepend.
            written = node.val + written;
            node = node.next;
        }
        return written;
    }
}
