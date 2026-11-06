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
    TreeNode p;
        int c;
        int mc;
        List<Integer> r;
    public int[] findMode(TreeNode root) {
        p=null;
        c=0;
        mc=0;
        r=new ArrayList<>();
        r.clear();
        inorder(root);
        return r.stream().mapToInt(Integer::intValue).toArray();
    }
    public void inorder(TreeNode root){
        if(root==null){
            return;
        }
        inorder(root.left);
        if(p!=null&&p.val==root.val){
            c++;
        }
        else{
            c=1;
        }
        if(c>mc){
            mc=c;
            r.clear();
            r.add(root.val);
        }
        else if(c==mc){
            r.add(root.val);
        }
        p=root;
        inorder(root.right);
    }
}