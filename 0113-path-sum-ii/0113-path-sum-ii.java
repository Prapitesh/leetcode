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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> r=new ArrayList<>();
        List<Integer> p=new ArrayList<>();
        df(root,targetSum,p,r);
        return r;
    }
    public void df(TreeNode root, int targetSum,List<Integer> p,List<List<Integer>> r){
        if(root==null){
            return;
        }
        p.add(root.val);
        targetSum=targetSum-root.val;
        if(root.left==null&&root.right==null&&targetSum==0){
            r.add(new ArrayList<>(p));
        }
        df(root.left,targetSum,p,r);
        df(root.right,targetSum,p,r);
        p.remove(p.size()-1);
    }
}