import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> largestValues(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int rowSize = queue.size();
            int largest = Integer.MIN_VALUE;
            // Child nodes are added after the saved rowSize current nodes.
            for (int i = 0; i < rowSize; i++) {
                TreeNode node = queue.remove();
                largest = Math.max(largest, node.val);
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
            result.add(largest);
        }
        return result;
    }
}
