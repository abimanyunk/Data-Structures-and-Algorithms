import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> fronts = new PriorityQueue<>(Comparator.comparingInt(node -> node.val));
        for (ListNode head : lists) {
            if (head != null) {
                fronts.add(head);
            }
        }
        ListNode dummy = new ListNode(0, null);
        ListNode tail = dummy;
        while (!fronts.isEmpty()) {
            // Replace the minimum front with its successor, if any.
            ListNode smallest = fronts.remove();
            if (smallest.next != null) {
                fronts.add(smallest.next);
            }
            // Make a new output node; the input lists remain intact.
            tail.next = new ListNode(smallest.val, null);
            tail = tail.next;
        }
        return dummy.next;
    }
}
