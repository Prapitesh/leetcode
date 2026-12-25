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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> l=new ArrayList<>();
        if(root==null){
            return l;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        int le=0;
        while(!q.isEmpty()){
            int c=q.size();
            List<Integer> l1=new ArrayList<>();
            for(int i=0;i<c;i++){
                TreeNode d=q.poll();
                 l1.add(d.val);
            if(d.left!=null){
                q.add(d.left);
            }
            if(d.right!=null){
                q.add(d.right);
            }
        }
        if(le%2!=0){
            Collections.reverse(l1);
        }
         l.add(l1);
         le++;
        }
    return l;
    }
}