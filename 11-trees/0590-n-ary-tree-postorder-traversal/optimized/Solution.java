import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

class Solution {
    private static class Frame {
        final Node node;
        int nextChild;
        Frame(Node node) { this.node = node; }
    }
    public List<Integer> postorder(Node root) {
        List<Integer> output = new ArrayList<>();
        if (root == null) return output;
        Deque<Frame> stack = new ArrayDeque<>();
        stack.push(new Frame(root));
        while (!stack.isEmpty()) {
            Frame current = stack.peek();
            if (current.nextChild < current.node.children.size()) {
                stack.push(new Frame(current.node.children.get(current.nextChild++)));
            } else {
                // The node is emitted only after all child frames are done.
                output.add(stack.pop().node.val);
            }
        }
        return output;
    }
}
