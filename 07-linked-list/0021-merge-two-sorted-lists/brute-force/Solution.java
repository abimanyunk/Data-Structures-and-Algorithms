import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Solution {
    public ListNode mergeTwoLists(ListNode first, ListNode second) {
        List<ListNode> nodes = new ArrayList<>();
        // Read both lists completely before changing any links.
        for (ListNode node = first; node != null; node = node.next) {
            nodes.add(node);
        }
        for (ListNode node = second; node != null; node = node.next) {
            nodes.add(node);
        }
        if (nodes.isEmpty()) {
            return null;
        }
        // Sort references by their node's value, keeping the original nodes.
        nodes.sort(Comparator.comparingInt(node -> node.val));
        for (int i = 0; i < nodes.size() - 1; i++) {
            nodes.get(i).next = nodes.get(i + 1);
        }
        // The new last node may have had a successor in its old list.
        nodes.get(nodes.size() - 1).next = null;
        return nodes.get(0);
    }
}
