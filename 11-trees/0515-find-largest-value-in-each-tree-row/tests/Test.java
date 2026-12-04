import java.util.*;

class Test {
    public static void main(String[] args) {
        check(tree(new Integer[]{1,3,2,5,3,null,9}), List.of(1,3,9));
        check(tree(new Integer[]{null}), List.of());
        check(tree(new Integer[]{-5,-2,-7}), List.of(-5,-2));
        check(tree(new Integer[]{-2147483648}), List.of(-2147483648));
        check(tree(new Integer[]{1,null,2,null,3}), List.of(1,2,3));
        System.out.println("5 fixed cases passed");
    }

    private static void check(TreeNode root, List<Integer> expected) {
        Object actual = new Solution().largestValues(root);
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
