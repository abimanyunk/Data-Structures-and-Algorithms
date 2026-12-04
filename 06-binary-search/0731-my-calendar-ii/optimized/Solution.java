class MyCalendarTwo {
    private static class Node {
        int extra;
        int max;
        Node left, right;
    }
    private final Node root = new Node();
    public boolean book(int start, int end) {
        update(root, 0, 1_000_000_000, start, end, 1);
        if (root.max <= 2) return true;
        update(root, 0, 1_000_000_000, start, end, -1);
        return false;
    }
    private void update(Node node, int low, int high, int start, int end, int delta) {
        if (start <= low && high <= end) {
            node.extra += delta;
            node.max += delta;
            return;
        }
        int middle = low + (high - low) / 2;
        if (start < middle) {
            if (node.left == null) node.left = new Node();
            update(node.left, low, middle, start, end, delta);
        }
        if (end > middle) {
            if (node.right == null) node.right = new Node();
            update(node.right, middle, high, start, end, delta);
        }
        // Children summarize only changes beyond this node's uniform offset.
        int leftMax = node.left == null ? 0 : node.left.max;
        int rightMax = node.right == null ? 0 : node.right.max;
        node.max = node.extra + Math.max(leftMax, rightMax);
    }
}
