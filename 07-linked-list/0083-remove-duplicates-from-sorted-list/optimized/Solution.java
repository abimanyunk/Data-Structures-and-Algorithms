class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;
        while (current != null && current.next != null) {
            if (current.val == current.next.val) {
                // The new successor could be another duplicate.
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }
}
