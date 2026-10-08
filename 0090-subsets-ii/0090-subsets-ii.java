class Solution {
    List<List<Integer>> a=new ArrayList<>();
    List<Integer> c=new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        dfs(nums,0);
        return a;
    }
    void dfs(int[] n,int in){
    a.add(new ArrayList<>(c));
        for(int i=in;i<n.length;i++){
            if(i>in&&n[i]==n[i-1]){
                continue;
            }
        c.add(n[i]);
        dfs(n,i+1);
        c.remove(c.size()-1);
        }
    }
}