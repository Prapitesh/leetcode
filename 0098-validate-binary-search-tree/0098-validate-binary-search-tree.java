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
    public boolean isValidBST(TreeNode root) {
        ArrayList<Integer> a=new ArrayList<>();
        hep(root,a);
        for(int i=1;i<a.size();i++){
            if(a.get(i)<=a.get(i-1)){
                return false;
            }
        }
    return true;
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