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
    public boolean findTarget(TreeNode root, int k) {
        HashSet<Integer> h=new HashSet<>();
        return dfs(root,k,h);
    }
    private boolean dfs(TreeNode root,int k,HashSet<Integer> h){
        if(root==null){
            return false;
        }
        int c=k-root.val;
        if(h.contains(c)){
            return true;
        }
        h.add(root.val);
        return dfs(root.left,k,h)||dfs(root.right,k,h);
    }
}