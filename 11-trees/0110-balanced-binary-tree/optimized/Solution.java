class Solution {
    public boolean isBalanced(TreeNode root) {
        return heightOrFailure(root) >= 0;
    }
    private int heightOrFailure(TreeNode node) {
        if (node == null) return 0;
        int left = heightOrFailure(node.left);
        if (left < 0) return -1;
        int right = heightOrFailure(node.right);
        // A failure below or at this node invalidates this entire subtree.
        if (right < 0 || Math.abs(left - right) > 1) return -1;
        return 1 + Math.max(left, right);
    }
}
