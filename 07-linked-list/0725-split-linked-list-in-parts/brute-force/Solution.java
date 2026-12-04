import java.util.ArrayList;
import java.util.List;

class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        List<ListNode> nodes = new ArrayList<>();
        for (ListNode node = head; node != null; node = node.next) nodes.add(node);
        ListNode[] result = new ListNode[k];
        int start = 0;
        for (int part = 0; part < k; part++) {
            int length = nodes.size() / k + (part < nodes.size() % k ? 1 : 0);
            if (length == 0) continue;
            result[part] = nodes.get(start);
            // Endpoints are already known from the stored reference list.
            nodes.get(start + length - 1).next = null;
            start += length;
        }
        return result;
    }
}
