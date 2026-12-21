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
    HashMap<Long,Integer> m=new HashMap<>();
    int a=0;
    public int pathSum(TreeNode root, int targetSum) {
        m.put(0L,1);
        df(root,0,targetSum);
        return a;
    }
    void df(TreeNode root,long s,int t){
        if(root==null){
            return;
        }
        s+=root.val;
        a+=m.getOrDefault(s-t,0);
        m.put(s,m.getOrDefault(s,0)+1);
        df(root.left,s,t);
        df(root.right,s,t);
        m.put(s,m.get(s)-1);
    }
}
