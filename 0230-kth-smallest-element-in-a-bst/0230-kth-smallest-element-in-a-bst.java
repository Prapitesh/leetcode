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
    public int kthSmallest(TreeNode root, int k) {
        ArrayList<Integer> a=new ArrayList<>();
        hep(root,a);
        return a.get(k-1);
    }
    void hep(TreeNode root,ArrayList<Integer> a){
        if(root==null){
            return;
        }
        hep(root.left,a);
        a.add(root.val);
        hep(root.right,a);
    }
}