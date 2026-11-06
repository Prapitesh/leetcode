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
    private TreeNode p;
    public TreeNode increasingBST(TreeNode root) {
        TreeNode d=new TreeNode(0);
        p=d;
        inorder(root);
    return d.right;
    }
    public void inorder(TreeNode root){
        if(root==null){
            return;
        }
        inorder(root.left);
        p.right=root;
        root.left=null;
        p=root;
        inorder(root.right);
    }
}