class Solution {
    public ListNode addTwoNumbers(ListNode first, ListNode second) {
        ListNode dummy = new ListNode(0, null);
        ListNode tail = dummy;
        int carry = 0;

        while (first != null || second != null || carry != 0) {
            int columnTotal = carry;
            // Take one digit from each list that still has nodes.
            if (first != null) {
                columnTotal += first.val;
                first = first.next;
            }
            if (second != null) {
                columnTotal += second.val;
                second = second.next;
            }
            // Write the ones digit and take the tens digit into the next column.
            tail.next = new ListNode(columnTotal % 10, null);
            tail = tail.next;
            carry = columnTotal / 10;
        }
        return dummy.next;
    }
}
