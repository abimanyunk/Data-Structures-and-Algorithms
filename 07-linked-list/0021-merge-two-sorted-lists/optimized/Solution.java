class Solution {
    public ListNode mergeTwoLists(ListNode first, ListNode second) {
        ListNode dummy = new ListNode(0, null);
        ListNode tail = dummy;
        while (first != null && second != null) {
            // Each head is the smallest item still available from its list.
            if (first.val <= second.val) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }
            tail = tail.next;
        }
        // A remaining suffix is already sorted, so attach it in one step.
        tail.next = first != null ? first : second;
        return dummy.next;
    }
}
