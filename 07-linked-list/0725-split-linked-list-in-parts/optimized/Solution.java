class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) length++;
        ListNode[] result = new ListNode[k];
        ListNode current = head;
        for (int part = 0; part < k; part++) {
            int count = length / k + (part < length % k ? 1 : 0);
            if (count == 0) break;
            result[part] = current;
            for (int i = 1; i < count; i++) current = current.next;
            // Keep the next head before severing this part's tail.
            ListNode nextPart = current.next;
            current.next = null;
            current = nextPart;
        }
        return result;
    }
}
