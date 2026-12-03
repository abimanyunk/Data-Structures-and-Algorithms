class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode fast = dummy;
        ListNode slow = dummy;
        // Create a gap of n links between slow and fast.
        for (int step = 0; step < n; step++) {
            fast = fast.next;
        }
        // Preserve the gap until fast reaches the final node.
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        // The target is immediately after slow, even when it is the head.
        slow.next = slow.next.next;
        return dummy.next;
    }
}
