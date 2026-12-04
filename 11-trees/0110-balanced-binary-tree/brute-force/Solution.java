class Solution {
    public boolean isBalanced(TreeNode root) {
        if (root == null) return true;
        boolean here = Math.abs(height(root.left) - height(root.right)) <= 1;
        // Check each subtree independently, even when several checks share nodes.
        boolean left = isBalanced(root.left);
        boolean right = isBalanced(root.right);
        return here && left && right;
    }
    private int height(TreeNode node) {
        return node == null ? 0 : 1 + Math.max(height(node.left), height(node.right));
    }
}
