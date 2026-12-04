import java.util.List;

class Node {
    final int val;
    final List<Node> children;

    Node(int val, List<Node> children) {
        this.val = val;
        this.children = children;
    }
}
