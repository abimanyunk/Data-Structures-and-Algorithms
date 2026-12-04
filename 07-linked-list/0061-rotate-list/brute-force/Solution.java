class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) return head;
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) length++;
        for (int moves = k % length; moves > 0; moves--) {
            ListNode beforeTail = head;
            while (beforeTail.next.next != null) beforeTail = beforeTail.next;
            // Detach the last node and prepend it.
            ListNode tail = beforeTail.next;
            beforeTail.next = null;
            tail.next = head;
            head = tail;
        }
        return head;
    }
}
