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
    static int sum;
    public static void inorderBST(TreeNode root){
        if(root == null){
            return;
        }

        inorderBST(root.right);
        sum = sum + root.val;
        root.val = sum;
        inorderBST(root.left);
    }
    public TreeNode bstToGst(TreeNode root) {
        sum = 0;
        inorderBST(root);
        return root;
    }
}