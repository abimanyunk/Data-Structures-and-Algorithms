import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> largestValues(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        int levels = height(root);
        for (int depth = 0; depth < levels; depth++) {
            // Revisit ancestors to collect just this depth.
            result.add(maxAt(root, depth));
        }
        return result;
    }
    private int height(TreeNode node) {
        return node == null ? 0 : 1 + Math.max(height(node.left), height(node.right));
    }
    private int maxAt(TreeNode node, int depth) {
        if (node == null) return Integer.MIN_VALUE;
        if (depth == 0) return node.val;
        return Math.max(maxAt(node.left, depth - 1), maxAt(node.right, depth - 1));
    }
}
