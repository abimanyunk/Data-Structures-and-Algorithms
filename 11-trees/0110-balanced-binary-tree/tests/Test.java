import java.util.*;

class Test {
    public static void main(String[] args) {
        check(tree(new Integer[]{3,9,20,null,null,15,7}), true);
        check(tree(new Integer[]{1,2,2,3,3,null,null,4,4}), false);
        check(tree(new Integer[]{null}), true);
        check(tree(new Integer[]{1,2,null,3}), false);
        check(tree(new Integer[]{1,2,3,4,null,null,5,6,null,null,7}), false);
        System.out.println("5 fixed cases passed");
    }

    private static void check(TreeNode root, boolean expected) {
        Object actual = new Solution().isBalanced(root);
        if (!Objects.deepEquals(actual, expected)) {
            throw new AssertionError(Arrays.deepToString(new Object[]{actual})
                    + " != " + Arrays.deepToString(new Object[]{expected}));
        }
    }

    private static TreeNode tree(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) return null;
        TreeNode root = new TreeNode(slots[0]);
        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int index = 1;
        while (index < slots.length) {
            TreeNode parent = queue.remove();
            if (slots[index] != null) {
                parent.left = new TreeNode(slots[index]);
                queue.add(parent.left);
            }
            index++;
            if (index < slots.length && slots[index] != null) {
                parent.right = new TreeNode(slots[index]);
                queue.add(parent.right);
            }
            index++;
        }
        return root;
    }
}
