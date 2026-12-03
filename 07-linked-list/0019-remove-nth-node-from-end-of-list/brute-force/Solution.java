class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // Count nodes first so we can translate the backwards position.
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) {
            length++;
        }
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;
        // The target has zero-based index length - n from the front.
        // Starting at the dummy, take that many steps to reach its predecessor.
        for (int step = 0; step < length - n; step++) {
            before = before.next;
        }
        before.next = before.next.next;
        return dummy.next;
    }
}
