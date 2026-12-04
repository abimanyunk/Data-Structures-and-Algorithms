class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        // Copy the array of references so the caller keeps its original heads.
        ListNode[] heads = lists.clone();
        ListNode dummy = new ListNode(0, null);
        ListNode tail = dummy;
        while (true) {
            int smallest = -1;
            // Only the front of each sorted list is a candidate.
            for (int i = 0; i < heads.length; i++) {
                if (heads[i] != null && (smallest < 0 || heads[i].val < heads[smallest].val)) {
                    smallest = i;
                }
            }
            if (smallest < 0) {
                return dummy.next;
            }
            // Copy one value and advance only the list it came from.
            tail.next = new ListNode(heads[smallest].val, null);
            tail = tail.next;
            heads[smallest] = heads[smallest].next;
        }
    }
}
