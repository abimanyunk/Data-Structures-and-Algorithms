class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0, null);
        ListNode tail = dummy;
        for (ListNode node = head; node != null; node = node.next) {
            if (tail == dummy || tail.val != node.val) {
                // Build a new node only for the first value in each run.
                tail.next = new ListNode(node.val, null);
                tail = tail.next;
            }
        }
        return dummy.next;
    }
}
