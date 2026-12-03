/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> lst = new ArrayList<Integer>();
    public int preOrder(TreeNode root){
        if(root == null) 
            return 1;
        System.out.println(root.val);
        preOrder(root.left);
        lst.add(root.val);
        preOrder(root.right);
        return 1;
    }
    public List<Integer> inorderTraversal(TreeNode root) {
        this.preOrder(root);
        return lst;
    }
}