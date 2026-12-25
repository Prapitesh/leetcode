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
    int m;
    int sm=-1;
    public int findSecondMinimumValue(TreeNode root) {
        if(root==null){
            return -1;
        }
        m=root.val;
         findSecond(root);
        return sm;
    }
    void findSecond(TreeNode node){
        if(node==null){
            return;
        }
        if(node.val>m){
            if(sm==-1||node.val<sm){
                sm=node.val;
            }
            return;
        }
            findSecond(node.left);
            findSecond(node.right);
    }
}