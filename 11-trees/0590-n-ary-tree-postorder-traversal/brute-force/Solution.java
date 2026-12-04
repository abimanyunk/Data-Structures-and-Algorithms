import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> postorder(Node root) {
        List<Integer> output = new ArrayList<>();
        if (root == null) return output;
        // Copy each completed subtree result into its parent's result.
        for (Node child : root.children) output.addAll(postorder(child));
        output.add(root.val);
        return output;
    }
}
